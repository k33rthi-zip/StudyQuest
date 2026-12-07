package usecase.signup;

/**
 * Output boundary for the Signup use case.
 */
public interface SignupOutputBoundary {

  /**
   * Prepares the success view for the Signup use case.
   *
   * @param outputData the output data containing the new user's details
   */
  void prepareSuccessView(SignupOutputData outputData);

  /**
   * Prepares the failure view for the Signup use case.
   *
   * @param error the explanation of the failure
   */
  void prepareFailView(String error);
}