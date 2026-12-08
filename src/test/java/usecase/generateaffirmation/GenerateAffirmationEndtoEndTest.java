package usecase.generateaffirmation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sun.net.httpserver.HttpServer;
import dataaccess.AffirmationDataAccessObject;
import interfaceadapter.generateaffirmation.AffirmationViewModel;
import interfaceadapter.generateaffirmation.GenerateAffirmationController;
import interfaceadapter.generateaffirmation.GenerateAffirmationPresenter;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextPane;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.AffirmationView;

/**
 * End-to-end test for Generate Affirmation.
 * Everything is REAL (view, view model, controller, interactor, presenter, data access object,
 * HTTP request and JSON parsing). Only the affirmations.dev website is replaced by a small
 * server on this computer, so no internet is needed.
 * The test starts at the View (clicking "Generate Affirmation") and ends at the View (the
 * affirmation text, the red status line and the button).
 */
class GenerateAffirmationEndToEndTest {

  private static final String WELCOME_TEXT = "Press the button for an affirmation!";
  private static final String BUTTON_TEXT = "Generate Affirmation";

  private FakeAffirmationServer server;
  private AffirmationView view;

  /** A tiny web server that pretends to be the affirmations API and plays back scripted replies. */
  private static final class FakeAffirmationServer {
    private final HttpServer httpServer;
    private final ConcurrentLinkedQueue<Object[]> script = new ConcurrentLinkedQueue<>();
    private final AtomicInteger requestCount = new AtomicInteger();
    private volatile CountDownLatch gate;

    FakeAffirmationServer() throws IOException {
      httpServer = HttpServer.create(
          new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
      httpServer.createContext("/", exchange -> {
        requestCount.incrementAndGet();
        CountDownLatch currentGate = gate;
        if (currentGate != null) {
          try {
            currentGate.await(10, TimeUnit.SECONDS);
          } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
          }
        }
        Object[] next = script.poll();
        int status = next == null ? 500 : (Integer) next[0];
        byte[] bytes = (next == null ? "" : (String) next[1]).getBytes(StandardCharsets.UTF_8);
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

    /** Queues the reply for the next request. */
    void enqueue(int status, String body) {
      script.add(new Object[] {status, body});
    }

    void enqueueAffirmation(String text) {
      enqueue(200, "{\"affirmation\":\"" + text + "\"}");
    }

    void stop() {
      httpServer.stop(0);
    }
  }

  @BeforeEach
  void setUp() throws IOException {
    server = new FakeAffirmationServer();

    AffirmationViewModel viewModel = new AffirmationViewModel();
    view = new AffirmationView(viewModel);
    view.setGenerateAffirmationController(new GenerateAffirmationController(
        new GenerateAffirmationInteractor(
            new AffirmationDataAccessObject(server.url()),
            new GenerateAffirmationPresenter(viewModel))));
  }

  @AfterEach
  void tearDown() {
    server.stop();
  }

  // ---- small helpers that act like a user.
  // The view's widgets are private, so we reach them by name. ----

  @SuppressWarnings("unchecked")
  private <T> T widget(AffirmationView target, String fieldName) {
    try {
      Field field = AffirmationView.class.getDeclaredField(fieldName);
      field.setAccessible(true);
      return (T) field.get(target);
    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException("AffirmationView has no field " + fieldName, ex);
    }
  }

  private void userClicksGenerate() {
    JButton button = widget(view, "generateButton");
    button.doClick();
  }

  /**
   * Waits until the request has finished and the screen has been updated. The API call runs in
   * the background, so the test waits for the button to be usable again.
   */
  private void waitForTheResponseToBeShown() throws Exception {
    JButton button = widget(view, "generateButton");
    long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10);
    while (true) {
      AtomicBoolean idle = new AtomicBoolean();
      SwingUtilities.invokeAndWait(() -> idle.set(button.isEnabled()));
      if (idle.get()) {
        break;
      }
      if (System.nanoTime() > deadline) {
        throw new AssertionError("The affirmation was not shown within 10 seconds.");
      }
      Thread.sleep(20);
    }
    SwingUtilities.invokeAndWait(() -> { });
  }

  private String affirmationShown() {
    JTextPane text = widget(view, "affirmationText");
    return text.getText();
  }

  private String statusShown() {
    JLabel status = widget(view, "statusLabel");
    return status.getText();
  }

  private String buttonText() {
    JButton button = widget(view, "generateButton");
    return button.getText();
  }

  private boolean buttonEnabled() {
    JButton button = widget(view, "generateButton");
    return button.isEnabled();
  }

  // ---- tests ----

  @Test
  void beforeAnyClick_welcomeMessageIsShownWithNoError() {
    assertEquals(WELCOME_TEXT, affirmationShown());
    assertTrue(statusShown().isBlank());
    assertEquals(BUTTON_TEXT, buttonText());
    assertTrue(buttonEnabled());
  }

  @Test
  void userClicksGenerate_affirmationIsShown() throws Exception {
    server.enqueueAffirmation("You are doing better than you think");

    userClicksGenerate();
    waitForTheResponseToBeShown();

    assertEquals("You are doing better than you think", affirmationShown());
    assertTrue(statusShown().isBlank());
    assertEquals(BUTTON_TEXT, buttonText());
    assertTrue(buttonEnabled());
  }

  @Test
  void whileTheRequestIsRunning_buttonShowsLoadingAndCannotBeClickedAgain() throws Exception {
    CountDownLatch release = new CountDownLatch(1);
    server.gate = release;
    server.enqueueAffirmation("Worth the wait");

    userClicksGenerate();

    assertEquals("Loading...", buttonText());
    assertFalse(buttonEnabled());

    release.countDown();
    waitForTheResponseToBeShown();

    assertEquals("Worth the wait", affirmationShown());
    assertEquals(BUTTON_TEXT, buttonText());
    assertTrue(buttonEnabled());
    assertEquals(1, server.requestCount.get());
  }

  @Test
  void userClicksTwice_secondAffirmationReplacesTheFirst() throws Exception {
    server.enqueueAffirmation("First affirmation");
    server.enqueueAffirmation("Second affirmation");

    userClicksGenerate();
    waitForTheResponseToBeShown();
    assertEquals("First affirmation", affirmationShown());

    userClicksGenerate();
    waitForTheResponseToBeShown();

    assertEquals("Second affirmation", affirmationShown());
    assertEquals(2, server.requestCount.get());
  }

  @Test
  void apiReturnsAnError_userSeesTheFailureMessageAndTheWelcomeTextStays() throws Exception {
    server.enqueue(500, "Internal Server Error");

    userClicksGenerate();
    waitForTheResponseToBeShown();

    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, statusShown());
    assertEquals(WELCOME_TEXT, affirmationShown());
    assertEquals(BUTTON_TEXT, buttonText());
    assertTrue(buttonEnabled());
  }

  @Test
  void apiSendsAnUnreadableReply_userSeesTheFailureMessage() throws Exception {
    server.enqueue(200, "{\"affirmation\": ");

    userClicksGenerate();
    waitForTheResponseToBeShown();

    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, statusShown());
    assertEquals(WELCOME_TEXT, affirmationShown());
  }

  @Test
  void apiIsNotReachable_userSeesTheFailureMessage() throws Exception {
    server.stop();

    userClicksGenerate();
    waitForTheResponseToBeShown();

    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, statusShown());
    assertTrue(buttonEnabled());
  }

  @Test
  void failureAfterASuccess_lastAffirmationStaysOnScreenNextToTheError() throws Exception {
    server.enqueueAffirmation("Keep this one");
    server.enqueue(503, "Service Unavailable");

    userClicksGenerate();
    waitForTheResponseToBeShown();
    userClicksGenerate();
    waitForTheResponseToBeShown();

    assertEquals("Keep this one", affirmationShown());
    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, statusShown());
  }

  @Test
  void successAfterAFailure_errorMessageDisappears() throws Exception {
    server.enqueue(500, "Internal Server Error");
    server.enqueueAffirmation("Third time lucky");

    userClicksGenerate();
    waitForTheResponseToBeShown();
    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, statusShown());

    userClicksGenerate();
    waitForTheResponseToBeShown();

    assertEquals("Third time lucky", affirmationShown());
    assertTrue(statusShown().isBlank());
  }

  @Test
  void clickingGenerateWhileAnErrorIsShown_errorClearsWhileLoading() throws Exception {
    server.enqueue(500, "Internal Server Error");
    userClicksGenerate();
    waitForTheResponseToBeShown();
    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, statusShown());

    CountDownLatch release = new CountDownLatch(1);
    server.gate = release;
    server.enqueueAffirmation("Better now");
    userClicksGenerate();

    assertTrue(statusShown().isBlank());

    release.countDown();
    waitForTheResponseToBeShown();
    assertEquals("Better now", affirmationShown());
  }

  @Test
  void userClicksHome_homeActionRuns() {
    AtomicBoolean wentHome = new AtomicBoolean();
    view.setHomeAction(() -> wentHome.set(true));
    JButton homeButton = widget(view, "homeButton");

    homeButton.doClick();

    assertTrue(wentHome.get());
  }

  @Test
  void viewWithoutAController_clickingGenerateDoesNothing() {
    AffirmationView lonelyView = new AffirmationView(new AffirmationViewModel());
    JButton button = widget(lonelyView, "generateButton");

    button.doClick();

    assertTrue(button.isEnabled());
    assertEquals(BUTTON_TEXT, button.getText());
    assertEquals(0, server.requestCount.get());
  }
}