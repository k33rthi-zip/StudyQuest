package usecase.login;

/**
 * Output data for the Login use case.
 */
public class LoginOutputData {

  private final String username;

  /**
   * Constructs a LoginOutputData.
   *
   * @param username the username of the logged-in user
   */
  public LoginOutputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}