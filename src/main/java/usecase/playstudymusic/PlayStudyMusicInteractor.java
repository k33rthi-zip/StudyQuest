package usecase.playstudymusic;

import java.io.IOException;

/**
 * Interactor for the Play Study Music use case.
 */
public class PlayStudyMusicInteractor
    implements PlayStudyMusicInputBoundary {

  private final PlayStudyMusicDataAccessInterface spotifyDataAccess;

  private final PlayStudyMusicOutputBoundary presenter;

  private final String playlistUri;

  /**
   * Constructs a PlayStudyMusicInteractor.
   *
   * @param spotifyDataAccess the data access object used to control Spotify playback
   * @param presenter the output boundary used to present the result
   * @param playlistUri the URI of the study playlist to play
   */
  public PlayStudyMusicInteractor(
      PlayStudyMusicDataAccessInterface spotifyDataAccess,
      PlayStudyMusicOutputBoundary presenter,
      String playlistUri) {

    this.spotifyDataAccess = spotifyDataAccess;
    this.presenter = presenter;
    this.playlistUri = playlistUri;
  }

  @Override
  public void execute(PlayStudyMusicInputData inputData) {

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
      spotifyDataAccess.playPlaylist(username, playlistUri);

      PlayStudyMusicOutputData outputData =
          new PlayStudyMusicOutputData(true);

      presenter.prepareSuccessView(outputData);

    } catch (IOException e) {
      presenter.prepareFailView(e.getMessage());

    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();

      presenter.prepareFailView(
          "Spotify playback request was interrupted.");
    }
  }
}