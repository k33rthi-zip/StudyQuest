package usecase.startstudysession;

/**
 * Output boundary for the Start Study Session use case.
 */
public interface StartStudySessionOutputBoundary {

  /**
   * Prepares the success view for the Start Study Session use case.
   *
   * @param outputData the output data describing the started session
   */
  void prepareSuccessView(
      StartStudySessionOutputData outputData);

  /**
   * Prepares the failure view for the Start Study Session use case.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);
}