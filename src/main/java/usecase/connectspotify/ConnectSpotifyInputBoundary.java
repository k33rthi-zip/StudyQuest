package usecase.connectspotify;

/**
 * The input boundary for the Connect Spotify Use Case.
 */
public interface ConnectSpotifyInputBoundary {

  /**
   * Executes the connect Spotify use case.
   *
   * @param inputData the username of the student connecting Spotify
   */
  void execute(ConnectSpotifyInputData inputData);

  /**
   * Refreshes whether the student's Spotify account is connected.
   *
   * @param inputData the username of the student whose connection status is checked
   */
  void refreshConnectionStatus(
      ConnectSpotifyInputData inputData);
}