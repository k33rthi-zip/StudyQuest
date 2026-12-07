package usecase.completestudysession;

/**
 * The output boundary for the Complete Study Session Use Case.
 */
public interface CompleteStudySessionOutputBoundary {

  /**
   * Prepares the success view: the session is complete and the coins were awarded.
   *
   * @param outputData the minutes studied, coins earned and total coins
   */
  void prepareSuccessView(
      CompleteStudySessionOutputData outputData
  );

  /**
   * Prepares the failure view.
   *
   * @param error the explanation of the failure
   */
  void prepareFailView(String error);
}