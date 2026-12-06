package usecase.connectspotify;

/**
 * The input data for the Connect Spotify Use Case.
 */
public class ConnectSpotifyInputData {

  private final String username;

  /**
   * Creates the input data.
   *
   * @param username the username of the student
   */
  public ConnectSpotifyInputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}