package interfaceadapter.login;

import usecase.login.LoginInputBoundary;
import usecase.login.LoginInputData;

/**
 * The controller for the Login Use Case.
 */
public class LoginController {

  private final LoginInputBoundary loginInteractor;

  /**
   * Creates the controller.
   *
   * @param loginInteractor the Login input boundary to call
   */
  public LoginController(LoginInputBoundary loginInteractor) {
    this.loginInteractor = loginInteractor;
  }

  /**
   * Executes the login use case.
   *
   * @param username the username the student typed
   * @param password the password the student typed
   */
  public void execute(String username, String password) {

    LoginInputData loginInputData =
        new LoginInputData(username, password);

    loginInteractor.execute(loginInputData);
  }
}