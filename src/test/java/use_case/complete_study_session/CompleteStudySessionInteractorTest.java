package use_case.complete_study_session;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import entity.StudySession;
import entity.User;
import entity.StudyCharacter;
import entity.Wardrobe;
import java.util.ArrayList;
class CompleteStudySessionInteractorTest {
    private static final class RecordingPresenter implements CompleteStudySessionOutputBoundary {
        private CompleteStudySessionOutputData success;
        private String error;
        public void prepareSuccessView(CompleteStudySessionOutputData data) { success = data; }
        public void prepareFailView(String message) { error = message; }
    }
    private static final class FakeDao implements CompleteStudySessionDataAccessInterface {
        private StudySession session;
        public StudySession getSession(String username) { return session; }
    }
    private static StudySession finishedSession() {
        return new StudySession(25) {
            @Override public boolean isFinished() { return true; }
        };
    }
    private static final class FakeUserDao implements CompleteStudySessionUserDataAccessInterface {
        private User user = new User("student", "password", new StudyCharacter(100, new Wardrobe()), new ArrayList<>());
        private int saves;
        public User getCurrentUser() { return user; }
        public void saveCurrentUser() { saves++; }
    }
    @Test
    void successTest() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        FakeUserDao users = new FakeUserDao();
        CompleteStudySessionInteractor interactor = new CompleteStudySessionInteractor(dao, users, presenter);
        dao.session = finishedSession();
        interactor.execute(new CompleteStudySessionInputData("student"));
        assertNotNull(presenter.success);
        assertNull(presenter.error);
        assertEquals("Completed", dao.session.getStatus());
        assertEquals(25, presenter.success.getMinutesCompleted());
        assertEquals(5, presenter.success.getCoinsEarned());
        assertEquals(105, presenter.success.getTotalCoins());
        assertEquals(105, users.user.getCharacter().getCoins());
        assertEquals(1, users.saves);
    }
    @Test
    void missingSession() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        FakeUserDao users = new FakeUserDao();
        CompleteStudySessionInteractor interactor = new CompleteStudySessionInteractor(dao, users, presenter);
        interactor.execute(new CompleteStudySessionInputData("student"));
        assertEquals("No active study session found.", presenter.error);
        assertNull(presenter.success);
    }
    @Test
    void inactiveSession() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        FakeUserDao users = new FakeUserDao();
        CompleteStudySessionInteractor interactor = new CompleteStudySessionInteractor(dao, users, presenter);
        dao.session = new StudySession(25);
        dao.session.quit(0);
        interactor.execute(new CompleteStudySessionInputData("student"));
        assertEquals("No active study session found.", presenter.error);
        assertNull(presenter.success);
    }
    @Test
    void invalidUser() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        FakeUserDao users = new FakeUserDao();
        CompleteStudySessionInteractor interactor = new CompleteStudySessionInteractor(dao, users, presenter);
        interactor.execute(new CompleteStudySessionInputData(null));
        assertEquals("You must be logged in.", presenter.error);
        assertNull(presenter.success);
    }
    @Test
    void wrongTiming() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        FakeUserDao users = new FakeUserDao();
        CompleteStudySessionInteractor interactor = new CompleteStudySessionInteractor(dao, users, presenter);
        dao.session = new StudySession(25);
        interactor.execute(new CompleteStudySessionInputData("student"));
        assertEquals("Your study session has not finished yet.", presenter.error);
        assertNull(presenter.success);
        assertEquals("In Progress", dao.session.getStatus());
        assertEquals(100, users.user.getCharacter().getCoins());
        assertEquals(0, users.saves);
    }
    @Test
    void duplicateCompletionDoesNotAwardAgain() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        FakeUserDao users = new FakeUserDao();
        CompleteStudySessionInteractor interactor = new CompleteStudySessionInteractor(dao, users, presenter);
        dao.session = finishedSession();
        interactor.execute(new CompleteStudySessionInputData("student"));
        assertNotNull(presenter.success);
        RecordingPresenter second = new RecordingPresenter();
        new CompleteStudySessionInteractor(dao, users, second).execute(new CompleteStudySessionInputData("student"));
        assertEquals("No active study session found.", second.error);
        assertNull(second.success);
        assertEquals(105, users.user.getCharacter().getCoins());
        assertEquals(1, users.saves);
    }

}
