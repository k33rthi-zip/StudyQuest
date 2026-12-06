package usecase.completestudysession;

/**
 * The input boundary for the Complete Study Session Use Case.
 */
public interface CompleteStudySessionInputBoundary {

  /**
   * Executes the complete study session use case.
   *
   * @param inputData the username of the student who finished the session
   */
  void execute(CompleteStudySessionInputData inputData);
}