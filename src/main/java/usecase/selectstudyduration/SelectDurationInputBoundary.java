package usecase.selectstudyduration;

/**
 * Input boundary for the Select Study Duration use case.
 */
public interface SelectDurationInputBoundary {

  /**
   * Executes the Select Study Duration use case.
   *
   * @param inputData the input data for the use case
   */
  void execute(SelectDurationInputData inputData);

}