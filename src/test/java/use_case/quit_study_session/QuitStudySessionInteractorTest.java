package use_case.quit_study_session;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import entity.StudySession;
class QuitStudySessionInteractorTest {
    private static final class RecordingPresenter implements QuitStudySessionOutputBoundary {
        private QuitStudySessionOutputData success;
        private String error;
        public void prepareSuccessView(QuitStudySessionOutputData data) { success = data; }
        public void prepareFailView(String message) { error = message; }
    }
    private static final class FakeDao implements QuitStudySessionDataAccessInterface {
        private StudySession session;
        public StudySession getSession(String username) { return session; }
    }
    private static StudySession finishedSession() {
        return new StudySession(25) {
            @Override public boolean isFinished() { return true; }
        };
    }
    @Test
    void successTest() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        QuitStudySessionInteractor interactor = new QuitStudySessionInteractor(dao, presenter);
        dao.session = new StudySession(25);
        interactor.execute(new QuitStudySessionInputData("student"));
        assertNotNull(presenter.success);
        assertNull(presenter.error);
        assertEquals("Quit", dao.session.getStatus());
        assertEquals(25, presenter.success.getPlannedMinutes());
        assertEquals(0, presenter.success.getMinutesCompleted());
        assertEquals(0, dao.session.earnCoin());
    }
    @Test
    void missingSession() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        QuitStudySessionInteractor interactor = new QuitStudySessionInteractor(dao, presenter);
        interactor.execute(new QuitStudySessionInputData("student"));
        assertEquals("No active study session found.", presenter.error);
        assertNull(presenter.success);
    }
    @Test
    void inactiveSession() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        QuitStudySessionInteractor interactor = new QuitStudySessionInteractor(dao, presenter);
        dao.session = new StudySession(25);
        dao.session.quit(0);
        interactor.execute(new QuitStudySessionInputData("student"));
        assertEquals("No active study session found.", presenter.error);
        assertNull(presenter.success);
    }
    @Test
    void invalidUser() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        QuitStudySessionInteractor interactor = new QuitStudySessionInteractor(dao, presenter);
        interactor.execute(new QuitStudySessionInputData(null));
        assertEquals("You must be logged in.", presenter.error);
        assertNull(presenter.success);
    }
    @Test
    void wrongTiming() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        QuitStudySessionInteractor interactor = new QuitStudySessionInteractor(dao, presenter);
        dao.session = finishedSession();
        interactor.execute(new QuitStudySessionInputData("student"));
        assertEquals("Your study session has already finished.", presenter.error);
        assertNull(presenter.success);
        assertEquals("In Progress", dao.session.getStatus());
    }

}
