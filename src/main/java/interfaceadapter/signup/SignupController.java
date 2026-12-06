package interfaceadapter.signup;

import usecase.signup.SignupInputBoundary;
import usecase.signup.SignupInputData;

/**
 * The controller for the Signup Use Case.
 */
public class SignupController {

  private final SignupInputBoundary signupInteractor;

  /**
   * Creates the controller.
   *
   * @param signupInteractor the Signup input boundary to call
   */
  public SignupController(SignupInputBoundary signupInteractor) {
    this.signupInteractor = signupInteractor;
  }

  /**
   * Executes the signup use case.
   *
   * @param username the username the student chose
   * @param password the password the student typed
   * @param repeatPassword the password typed a second time, to confirm it
   */
  public void execute(String username,
                      String password,
                      String repeatPassword) {

    SignupInputData signupInputData =
        new SignupInputData(username, password, repeatPassword);

    signupInteractor.execute(signupInputData);
  }
}