package usecase.login;

/**
 * Input data for the Login use case.
 */
public class LoginInputData {

  private final String username;
  private final String password;

  /**
   * Constructs a LoginInputData.
   *
   * @param username the username entered by the user
   * @param password the password entered by the user
   */
  public LoginInputData(String username, String password) {
    this.username = username;
    this.password = password;
  }

  String getUsername() {
    return username;
  }

  String getPassword() {
    return password;
  }

}