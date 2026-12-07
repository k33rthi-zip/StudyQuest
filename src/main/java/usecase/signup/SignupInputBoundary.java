package usecase.signup;

/**
 * Input boundary for the Signup use case.
 */
public interface SignupInputBoundary {

  /**
   * Executes the Signup use case.
   *
   * @param signupInputData the input data for the use case
   */
  void execute(SignupInputData signupInputData);
}