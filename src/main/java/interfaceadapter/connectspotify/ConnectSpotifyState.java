package interfaceadapter.connectspotify;

/**
 * The state of the Connect Spotify screen.
 */
public class ConnectSpotifyState {

  private final String username;
  private final boolean connected;
  private final String error;

  /**
   * Creates an empty state: no username, not connected and no error.
   */
  public ConnectSpotifyState() {
    this("", false, "");
  }

  /**
   * Creates a state.
   *
   * @param username the username of the student
   * @param connected whether the student's Spotify account is connected
   * @param error the error message to show, or an empty string if there is none
   */
  public ConnectSpotifyState(
      String username,
      boolean connected,
      String error) {

    this.username = username;
    this.connected = connected;
    this.error = error;
  }

  public String getUsername() {
    return username;
  }

  public boolean isConnected() {
    return connected;
  }

  public String getError() {
    return error;
  }
}