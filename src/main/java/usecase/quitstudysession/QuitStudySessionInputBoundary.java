package usecase.quitstudysession;

/**
 * Input boundary for the Quit Study Session use case.
 */
public interface QuitStudySessionInputBoundary {

  /**
   * Executes the Quit Study Session use case.
   *
   * @param inputData the input data for the use case
   */
  void execute(QuitStudySessionInputData inputData);
}