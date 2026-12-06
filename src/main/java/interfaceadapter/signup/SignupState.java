package interfaceadapter.signup;

/**
 * The state of the Signup screen: the username, any error message and whether the signup worked.
 */
public class SignupState {

  private String username = "";
  private String error = "";
  private boolean signupSuccessful = false;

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

  public boolean isSignupSuccessful() {
    return signupSuccessful;
  }

  public void setSignupSuccessful(boolean signupSuccessful) {
    this.signupSuccessful = signupSuccessful;
  }
}