package usecase.signup;

/**
 * Input data for the Signup use case.
 */
public class SignupInputData {

  private final String username;
  private final String password;
  private final String repeatPassword;

  /**
   * Constructs a SignupInputData.
   *
   * @param username the username entered by the user
   * @param password the password entered by the user
   * @param repeatPassword the repeated password entered by the user
   */
  public SignupInputData(
      String username,
      String password,
      String repeatPassword) {
    this.username = username;
    this.password = password;
    this.repeatPassword = repeatPassword;
  }

  public String getUsername() {
    return username;
  }

  public String getPassword() {
    return password;
  }

  public String getRepeatPassword() {
    return repeatPassword;
  }
}