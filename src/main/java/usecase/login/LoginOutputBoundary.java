package usecase.login;

/**
 * Output boundary for the Login use case.
 */
public interface LoginOutputBoundary {

  /**
   * Prepares the success view for the Login use case.
   *
   * @param outputData the output data containing the logged-in user's details
   */
  void prepareSuccessView(LoginOutputData outputData);

  /**
   * Prepares the failure view for the Login use case.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);
}