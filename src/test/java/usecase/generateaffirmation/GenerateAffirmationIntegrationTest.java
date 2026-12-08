package usecase.generateaffirmation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParseException;
import com.sun.net.httpserver.HttpServer;
import dataaccess.AffirmationDataAccessObject;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Integration test for the Generate Affirmation use case working with the REAL
 * AffirmationDataAccessObject (real HTTP request, real JSON parsing).
 * The affirmations.dev API is replaced by a small web server running on this computer, so the
 * test needs no internet and gets the same answers every time. Only the presenter is a
 * test stand-in.
 */
class GenerateAffirmationIntegrationTest {

  private FakeAffirmationServer server;

  /** Records what the interactor told the presenter. */
  private static final class RecordingPresenter implements GenerateAffirmationOutputBoundary {
    private final List<String> successes = new ArrayList<>();
    private final List<String> failures = new ArrayList<>();

    @Override
    public void prepareSuccessView(GenerateAffirmationOutputData outputData) {
      successes.add(outputData.getAffirmation());
    }

    @Override
    public void prepareFailView(String errorMessage) {
      failures.add(errorMessage);
    }
  }

  /** A tiny web server that pretends to be the affirmations API. */
  private static final class FakeAffirmationServer {
    private final HttpServer httpServer;
    private final AtomicInteger requestCount = new AtomicInteger();
    private volatile int status = 200;
    private volatile String body = "";
    private volatile String lastMethod;
    private volatile String lastAccept;

    FakeAffirmationServer() throws IOException {
      httpServer = HttpServer.create(
          new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
      httpServer.createContext("/", exchange -> {
        requestCount.incrementAndGet();
        lastMethod = exchange.getRequestMethod();
        lastAccept = exchange.getRequestHeaders().getFirst("Accept");
        String path = exchange.getRequestURI().getPath();

        if ("/redirect".equals(path)) {
          exchange.getResponseHeaders().add("Location", "/final");
          exchange.sendResponseHeaders(302, -1);
          exchange.close();
          return;
        }

        String reply = "/final".equals(path)
            ? "{\"affirmation\":\"Reached by redirect\"}" : body;
        byte[] bytes = reply.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
        if (bytes.length > 0) {
          try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
          }
        }
        exchange.close();
      });
      httpServer.start();
    }

    String url() {
      return "http://127.0.0.1:" + httpServer.getAddress().getPort() + "/";
    }

    void replyWith(int newStatus, String newBody) {
      this.status = newStatus;
      this.body = newBody;
    }

    void stop() {
      httpServer.stop(0);
    }
  }

  @BeforeEach
  void setUp() throws IOException {
    server = new FakeAffirmationServer();
  }

  @AfterEach
  void tearDown() {
    server.stop();
  }

  private AffirmationDataAccessObject dao() {
    return new AffirmationDataAccessObject(server.url());
  }

  // ------------------------------------------- the data access object on its own

  @Test
  void dao_success_returnsTheAffirmationFromTheApi() throws Exception {
    server.replyWith(200, "{\"affirmation\":\"You are capable of amazing things\"}");

    assertEquals("You are capable of amazing things", dao().getRandomAffirmation());
  }

  @Test
  void dao_success_trimsSpacesAroundTheAffirmation() throws Exception {
    server.replyWith(200, "{\"affirmation\":\"   Be kind to yourself.  \"}");

    assertEquals("Be kind to yourself.", dao().getRandomAffirmation());
  }

  @Test
  void dao_success_ignoresOtherFieldsInTheReply() throws Exception {
    server.replyWith(200, "{\"id\":7,\"affirmation\":\"Keep going\",\"extra\":true}");

    assertEquals("Keep going", dao().getRandomAffirmation());
  }

  @Test
  void dao_sendsAGetRequestThatAsksForJson() throws Exception {
    server.replyWith(200, "{\"affirmation\":\"Hello\"}");

    dao().getRandomAffirmation();

    assertEquals("GET", server.lastMethod);
    assertEquals("application/json", server.lastAccept);
  }

  @Test
  void dao_followsRedirects() throws Exception {
    AffirmationDataAccessObject viaRedirect =
        new AffirmationDataAccessObject(server.url() + "redirect");

    assertEquals("Reached by redirect", viaRedirect.getRandomAffirmation());
  }

  @Test
  void dao_calledTwice_asksTheApiTwiceAndReturnsTheLatestAnswer() throws Exception {
    AffirmationDataAccessObject dao = dao();
    server.replyWith(200, "{\"affirmation\":\"First\"}");
    assertEquals("First", dao.getRandomAffirmation());

    server.replyWith(200, "{\"affirmation\":\"Second\"}");
    assertEquals("Second", dao.getRandomAffirmation());

    assertEquals(2, server.requestCount.get());
  }

  @Test
  void dao_serverError_throwsIoExceptionWithTheStatusCode() {
    server.replyWith(500, "{\"affirmation\":\"ignored\"}");

    IOException error = assertThrows(IOException.class, () -> dao().getRandomAffirmation());

    assertEquals("Affirmation request failed. Status: 500", error.getMessage());
  }

  @Test
  void dao_notFound_throwsIoExceptionWithTheStatusCode() {
    server.replyWith(404, "");

    IOException error = assertThrows(IOException.class, () -> dao().getRandomAffirmation());

    assertEquals("Affirmation request failed. Status: 404", error.getMessage());
  }

  @Test
  void dao_unreadableJson_throwsIoExceptionCausedByTheParser() {
    server.replyWith(200, "{\"affirmation\": ");

    IOException error = assertThrows(IOException.class, () -> dao().getRandomAffirmation());

    assertEquals("The affirmation service sent an unreadable reply.", error.getMessage());
    assertInstanceOf(JsonParseException.class, error.getCause());
  }

  @Test
  void dao_replyWithoutAnAffirmationField_throwsIoException() {
    server.replyWith(200, "{\"quote\":\"not what we asked for\"}");

    IOException error = assertThrows(IOException.class, () -> dao().getRandomAffirmation());

    assertEquals("The affirmation service sent no affirmation.", error.getMessage());
  }

  @Test
  void dao_blankAffirmation_throwsIoException() {
    server.replyWith(200, "{\"affirmation\":\"   \"}");

    IOException error = assertThrows(IOException.class, () -> dao().getRandomAffirmation());

    assertEquals("The affirmation service sent no affirmation.", error.getMessage());
  }

  @Test
  void dao_replyThatIsNotAnObject_throwsIoException() {
    server.replyWith(200, "[\"Just a list\"]");

    IOException error = assertThrows(IOException.class, () -> dao().getRandomAffirmation());

    assertEquals("The affirmation service sent no affirmation.", error.getMessage());
  }

  @Test
  void dao_emptyReply_throwsIoException() {
    server.replyWith(200, "");

    assertThrows(IOException.class, () -> dao().getRandomAffirmation());
  }

  @Test
  void dao_serverNotReachable_throwsIoException() {
    AffirmationDataAccessObject dao = dao();
    server.stop();

    assertThrows(IOException.class, dao::getRandomAffirmation);
  }

  // ------------------------------ the interactor working with the real data access

  @Test
  void interactorWithDao_success_presenterGetsTheApiAffirmation() {
    server.replyWith(200, "{\"affirmation\":\"Today is yours\"}");
    RecordingPresenter presenter = new RecordingPresenter();

    new GenerateAffirmationInteractor(dao(), presenter).execute();

    assertEquals(List.of("Today is yours"), presenter.successes);
    assertTrue(presenter.failures.isEmpty());
  }

  @Test
  void interactorWithDao_serverError_presenterGetsTheFailureMessage() {
    server.replyWith(500, "oops");
    RecordingPresenter presenter = new RecordingPresenter();

    new GenerateAffirmationInteractor(dao(), presenter).execute();

    assertEquals(List.of(GenerateAffirmationInteractor.FAILURE_MESSAGE), presenter.failures);
    assertTrue(presenter.successes.isEmpty());
  }

  @Test
  void interactorWithDao_garbledReply_presenterGetsTheFailureMessage() {
    server.replyWith(200, "{\"affirmation\": ");
    RecordingPresenter presenter = new RecordingPresenter();

    new GenerateAffirmationInteractor(dao(), presenter).execute();

    assertEquals(List.of(GenerateAffirmationInteractor.FAILURE_MESSAGE), presenter.failures);
    assertTrue(presenter.successes.isEmpty());
  }

  @Test
  void interactorWithDao_serverNotReachable_presenterGetsTheFailureMessage() {
    AffirmationDataAccessObject dao = dao();
    server.stop();
    RecordingPresenter presenter = new RecordingPresenter();

    new GenerateAffirmationInteractor(dao, presenter).execute();

    assertEquals(List.of(GenerateAffirmationInteractor.FAILURE_MESSAGE), presenter.failures);
    assertTrue(presenter.successes.isEmpty());
  }
}