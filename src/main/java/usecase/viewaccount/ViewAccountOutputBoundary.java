package usecase.viewaccount;

/**
 * Output boundary for the View Account use case.
 */
public interface ViewAccountOutputBoundary {

  /**
   * Prepares the success view for the View Account use case.
   *
   * @param outputData the output data containing the account details
   */
  void prepareSuccessView(ViewAccountOutputData outputData);

  /**
   * Prepares the failure view for the View Account use case.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);
}