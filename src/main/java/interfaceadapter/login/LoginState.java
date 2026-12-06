package interfaceadapter.login;

/**
 * The state of the Login screen: the username, any error message and whether the login worked.
 */
public class LoginState {

  private String username = "";
  private String error = "";
  private boolean loginSuccessful = false;

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error;
  }

  public boolean isLoginSuccessful() {
    return loginSuccessful;
  }

  public void setLoginSuccessful(boolean loginSuccessful) {
    this.loginSuccessful = loginSuccessful;
  }
}