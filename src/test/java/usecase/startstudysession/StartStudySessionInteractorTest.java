package usecase.startstudysession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import entity.StudySession;
import org.junit.jupiter.api.Test;

class StartStudySessionInteractorTest {

  private static final class RecordingPresenter implements StartStudySessionOutputBoundary {
    private StartStudySessionOutputData success;
    private String error;

    public void prepareSuccessView(StartStudySessionOutputData data) {
      success = data;
    }

    public void prepareFailView(String message) {
      error = message;
    }
  }

  private static final class FakeDao implements StartStudySessionDataAccessInterface {
    private StudySession session;
    private String username;

    public boolean hasActiveSession(String name) {
      return session != null;
    }

    public void saveSession(String name, StudySession value) {
      username = name;
      session = value;
    }
  }

  @Test
  void successTest_sessionSaved() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    StartStudySessionInteractor interactor = new StartStudySessionInteractor(dao, presenter);
    interactor.execute(new StartStudySessionInputData("student", 25));
    assertNotNull(presenter.success);
    assertNull(presenter.error);
    assertEquals("student", dao.username);
    assertEquals("In Progress", dao.session.getStatus());
    assertEquals(25, presenter.success.getPlannedMinutes());
    assertTrue(presenter.success.getRemainingSeconds() > 0);
    assertEquals(dao.session.getStartTime().plusSeconds(1500), presenter.success.getEndTime());
  }

  @Test
  void missingUsername() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    StartStudySessionInteractor interactor = new StartStudySessionInteractor(dao, presenter);
    interactor.execute(new StartStudySessionInputData(null, 25));
    assertEquals("You must be logged in to study.", presenter.error);
    assertNull(presenter.success);
    assertNull(dao.session);
  }

  @Test
  void blankUsername() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    StartStudySessionInteractor interactor = new StartStudySessionInteractor(dao, presenter);
    interactor.execute(new StartStudySessionInputData(" ", 25));
    assertEquals("You must be logged in to study.", presenter.error);
    assertNull(presenter.success);
    assertNull(dao.session);
  }

  @Test
  void invalidDuration() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    StartStudySessionInteractor interactor = new StartStudySessionInteractor(dao, presenter);
    interactor.execute(new StartStudySessionInputData("student", 20));
    assertEquals("Invalid study duration.", presenter.error);
    assertNull(presenter.success);
    assertNull(dao.session);
  }

  @Test
  void duplicateSession() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    StartStudySessionInteractor interactor = new StartStudySessionInteractor(dao, presenter);
    StudySession original = new StudySession(15);
    dao.session = original;
    interactor.execute(new StartStudySessionInputData("student", 25));
    assertEquals("You already have an active study session.", presenter.error);
    assertNull(presenter.success);
    assertSame(original, dao.session);
  }
}