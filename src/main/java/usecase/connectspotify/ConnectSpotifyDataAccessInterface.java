package usecase.connectspotify;

/**
 * The data access interface for the Connect Spotify Use Case.
 */
public interface ConnectSpotifyDataAccessInterface {

  /**
   * Connects a student's account to Spotify.
   *
   * @param username the username of the student
   * @throws Exception if the connection fails
   */
  void connectSpotify(String username) throws Exception;

  /**
   * Checks whether a student's account is connected to Spotify.
   *
   * @param username the username of the student
   * @return true if the account is connected
   */
  boolean isConnected(String username);
}