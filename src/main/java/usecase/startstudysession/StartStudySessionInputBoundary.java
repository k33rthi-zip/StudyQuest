package usecase.startstudysession;

/**
 * Input boundary for the Start Study Session use case.
 */
public interface StartStudySessionInputBoundary {

  /**
   * Executes the Start Study Session use case.
   *
   * @param inputData the input data for the use case
   */
  void execute(StartStudySessionInputData inputData);
}