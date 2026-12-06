package usecase.quitstudysession;

/**
 * Output boundary for the Quit Study Session use case.
 */
public interface QuitStudySessionOutputBoundary {

  /**
   * Prepares the success view for the Quit Study Session use case.
   *
   * @param outputData the output data describing the quit session
   */
  void prepareSuccessView(
      QuitStudySessionOutputData outputData
  );

  /**
   * Prepares the failure view for the Quit Study Session use case.
   *
   * @param error the explanation of the failure
   */
  void prepareFailView(String error);
}