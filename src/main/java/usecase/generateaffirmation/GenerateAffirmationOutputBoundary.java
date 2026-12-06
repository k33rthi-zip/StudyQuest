package usecase.generateaffirmation;

/**
 * Output boundary for the Generate Affirmation use case.
 */
public interface GenerateAffirmationOutputBoundary {

  /**
   * Prepares the success view for the Generate Affirmation use case.
   *
   * @param outputData the output data containing the affirmation
   */
  void prepareSuccessView(GenerateAffirmationOutputData outputData);

  /**
   * Prepares the failure view for the Generate Affirmation use case.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);
}