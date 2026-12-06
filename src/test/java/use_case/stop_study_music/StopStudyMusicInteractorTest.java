package use_case.stop_study_music;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.IOException;
class StopStudyMusicInteractorTest {
    private static final class RecordingPresenter implements StopStudyMusicOutputBoundary {
        private StopStudyMusicOutputData success;
        private String error;
        public void prepareSuccessView(StopStudyMusicOutputData data) { success = data; }
        public void prepareFailView(String message) { error = message; }
    }
    private static final class FakeDao implements StopStudyMusicDataAccessInterface {
        private boolean connected = true;
        private int calls;
        private String user;
        private String playlist;
        private boolean fail;
        private boolean interrupted;
        public boolean isConnected(String username) { return connected; }
        public void pausePlayback(String username) throws IOException, InterruptedException {
            calls++;
            user = username;
            
            if (fail) throw new IOException("API failure");
            if (interrupted) throw new InterruptedException();
        }
    }
    @Test
    void successTest() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        StopStudyMusicInteractor interactor = new StopStudyMusicInteractor(dao, presenter);
        interactor.execute(new StopStudyMusicInputData("student"));
        assertNotNull(presenter.success);
        assertNull(presenter.error);
        assertEquals(false, presenter.success.isMusicPlaying());
        assertEquals(1, dao.calls);
        assertEquals("student", dao.user);
    }
    @Test
    void disconnected() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        StopStudyMusicInteractor interactor = new StopStudyMusicInteractor(dao, presenter);
        dao.connected = false;
        interactor.execute(new StopStudyMusicInputData("student"));
        assertEquals("Please connect Spotify through your profile.", presenter.error);
        assertNull(presenter.success);
        assertEquals(0, dao.calls);
    }
    @Test
    void invalidUser() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        StopStudyMusicInteractor interactor = new StopStudyMusicInteractor(dao, presenter);
        interactor.execute(new StopStudyMusicInputData(null));
        assertEquals("Invalid user.", presenter.error);
        assertNull(presenter.success);
        assertEquals(0, dao.calls);
    }
    @Test
    void apiFailure() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        StopStudyMusicInteractor interactor = new StopStudyMusicInteractor(dao, presenter);
        dao.fail = true;
        interactor.execute(new StopStudyMusicInputData("student"));
        assertEquals("API failure", presenter.error);
        assertNull(presenter.success);
    }
    @Test
    void interruptedRequest() {
        RecordingPresenter presenter = new RecordingPresenter();
        FakeDao dao = new FakeDao();
        StopStudyMusicInteractor interactor = new StopStudyMusicInteractor(dao, presenter);
        dao.interrupted = true;
        try {
            interactor.execute(new StopStudyMusicInputData("student"));
            assertEquals("Spotify pause request was interrupted.", presenter.error);
            assertNull(presenter.success);
            assertTrue(Thread.currentThread().isInterrupted());
        } finally {
            Thread.interrupted();
        }
    }

}
