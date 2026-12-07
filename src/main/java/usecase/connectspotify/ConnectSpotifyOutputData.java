package usecase.connectspotify;

/**
 * The output data for the Connect Spotify Use Case.
 */
public class ConnectSpotifyOutputData {

  private final String username;
  private final boolean connected;

  /**
   * Creates the output data.
   *
   * @param username the username of the student
   * @param connected whether the student's Spotify account is connected
   */
  public ConnectSpotifyOutputData(
      String username, boolean connected) {

    this.username = username;
    this.connected = connected;
  }

  public String getUsername() {
    return username;
  }

  public boolean isConnected() {
    return connected;
  }
}