package usecase.selectstudyduration;

/**
 * Output boundary for the Select Study Duration use case.
 */
public interface SelectDurationOutputBoundary {

  /**
   * Prepares the success view for the Select Study Duration use case.
   *
   * @param outputData the output data containing the selected duration
   */
  void prepareSuccessView(SelectDurationOutputData outputData);

  /**
   * Prepares the failure view for the Select Study Duration use case.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);
}