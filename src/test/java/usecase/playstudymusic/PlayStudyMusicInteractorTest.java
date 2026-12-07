package usecase.playstudymusic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import org.junit.jupiter.api.Test;

class PlayStudyMusicInteractorTest {

  private static final class RecordingPresenter implements PlayStudyMusicOutputBoundary {
    private PlayStudyMusicOutputData success;
    private String error;

    public void prepareSuccessView(PlayStudyMusicOutputData data) {
      success = data;
    }

    public void prepareFailView(String message) {
      error = message;
    }
  }

  private static final class FakeDao implements PlayStudyMusicDataAccessInterface {
    private boolean connected = true;
    private int calls;
    private String user;
    private String playlist;
    private boolean fail;
    private boolean interrupted;

    public boolean isConnected(String username) {
      return connected;
    }

    public void playPlaylist(String username, String uri)
        throws IOException, InterruptedException {
      calls++;
      user = username;
      playlist = uri;
      if (fail) {
        throw new IOException("API failure");
      }
      if (interrupted) {
        throw new InterruptedException();
      }
    }
  }

  @Test
  void successTest() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    PlayStudyMusicInteractor interactor =
        new PlayStudyMusicInteractor(dao, presenter, "spotify:playlist:test");
    interactor.execute(new PlayStudyMusicInputData("student"));
    assertNotNull(presenter.success);
    assertNull(presenter.error);
    assertEquals(true, presenter.success.isMusicPlaying());
    assertEquals(1, dao.calls);
    assertEquals("student", dao.user);
    assertEquals("spotify:playlist:test", dao.playlist);
  }

  @Test
  void disconnected() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    PlayStudyMusicInteractor interactor =
        new PlayStudyMusicInteractor(dao, presenter, "spotify:playlist:test");
    dao.connected = false;
    interactor.execute(new PlayStudyMusicInputData("student"));
    assertEquals("Please connect Spotify through your profile.", presenter.error);
    assertNull(presenter.success);
    assertEquals(0, dao.calls);
  }

  @Test
  void invalidUser() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    PlayStudyMusicInteractor interactor =
        new PlayStudyMusicInteractor(dao, presenter, "spotify:playlist:test");
    interactor.execute(new PlayStudyMusicInputData(null));
    assertEquals("Invalid user.", presenter.error);
    assertNull(presenter.success);
    assertEquals(0, dao.calls);
  }

  @Test
  void apiFailure() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    PlayStudyMusicInteractor interactor =
        new PlayStudyMusicInteractor(dao, presenter, "spotify:playlist:test");
    dao.fail = true;
    interactor.execute(new PlayStudyMusicInputData("student"));
    assertEquals("API failure", presenter.error);
    assertNull(presenter.success);
  }

  @Test
  void interruptedRequest() {
    RecordingPresenter presenter = new RecordingPresenter();
    FakeDao dao = new FakeDao();
    PlayStudyMusicInteractor interactor =
        new PlayStudyMusicInteractor(dao, presenter, "spotify:playlist:test");
    dao.interrupted = true;
    try {
      interactor.execute(new PlayStudyMusicInputData("student"));
      assertEquals("Spotify playback request was interrupted.", presenter.error);
      assertNull(presenter.success);
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
  }
}