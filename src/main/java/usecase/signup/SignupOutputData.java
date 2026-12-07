package usecase.signup;

/**
 * Output data for the Signup use case.
 */
public class SignupOutputData {

  private final String username;

  /**
   * Constructs a SignupOutputData.
   *
   * @param username the username of the newly created user
   */
  public SignupOutputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}