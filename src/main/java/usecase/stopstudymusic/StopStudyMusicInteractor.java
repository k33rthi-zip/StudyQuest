package usecase.stopstudymusic;

import java.io.IOException;

/**
 * Interactor for the Stop Study Music use case.
 */
public class StopStudyMusicInteractor
    implements StopStudyMusicInputBoundary {

  private final StopStudyMusicDataAccessInterface spotifyDataAccess;

  private final StopStudyMusicOutputBoundary presenter;

  /**
   * Constructs a StopStudyMusicInteractor.
   *
   * @param spotifyDataAccess the data access object used to control Spotify playback
   * @param presenter the output boundary used to present the result
   */
  public StopStudyMusicInteractor(
      StopStudyMusicDataAccessInterface spotifyDataAccess,
      StopStudyMusicOutputBoundary presenter) {

    this.spotifyDataAccess = spotifyDataAccess;
    this.presenter = presenter;
  }

  @Override
  public void execute(StopStudyMusicInputData inputData) {

    String username = inputData.getUsername();

    if (username == null || username.isBlank()) {
      presenter.prepareFailView("Invalid user.");
      return;
    }

    if (!spotifyDataAccess.isConnected(username)) {
      presenter.prepareFailView(
          "Please connect Spotify through your profile.");
      return;
    }

    try {
      spotifyDataAccess.pausePlayback(username);

      StopStudyMusicOutputData outputData =
          new StopStudyMusicOutputData(false);

      presenter.prepareSuccessView(outputData);

    } catch (IOException e) {
      presenter.prepareFailView(e.getMessage());

    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();

      presenter.prepareFailView(
          "Spotify pause request was interrupted.");
    }
  }
}