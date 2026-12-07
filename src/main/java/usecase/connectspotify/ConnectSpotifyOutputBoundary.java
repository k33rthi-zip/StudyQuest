package usecase.connectspotify;

/**
 * The output boundary for the Connect Spotify Use Case.
 */
public interface ConnectSpotifyOutputBoundary {

  /**
   * Prepares the success view with the student's Spotify connection status.
   *
   * @param outputData the username and whether Spotify is connected
   */
  void prepareSuccessView(
      ConnectSpotifyOutputData outputData);

  /**
   * Prepares the failure view.
   *
   * @param username the username of the student
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(
      String username, String errorMessage);
}