package usecase.generateaffirmation;

import java.io.IOException;

/**
 * Interactor for the Generate Affirmation use case.
 */
public class GenerateAffirmationInteractor implements GenerateAffirmationInputBoundary {
  public static final String FAILURE_MESSAGE =
      "Couldn't get an affirmation. Check your internet and try again!";

  private final GenerateAffirmationDataAccessInterface affirmationDataAccess;
  private final GenerateAffirmationOutputBoundary outputBoundary;

  /**
   * Constructs a GenerateAffirmationInteractor.
   *
   * @param affirmationDataAccess the data access object that fetches affirmations
   * @param outputBoundary the output boundary used to present the result
   */
  public GenerateAffirmationInteractor(
      GenerateAffirmationDataAccessInterface affirmationDataAccess,
      GenerateAffirmationOutputBoundary outputBoundary) {
    this.affirmationDataAccess = affirmationDataAccess;
    this.outputBoundary = outputBoundary;
  }

  @Override
  public void execute() {
    try {
      final String affirmation = affirmationDataAccess.getRandomAffirmation();
      outputBoundary.prepareSuccessView(new GenerateAffirmationOutputData(affirmation));
    } catch (IOException ex) {
      outputBoundary.prepareFailView(FAILURE_MESSAGE);
    } catch (InterruptedException ex) {
      Thread.currentThread().interrupt();
      outputBoundary.prepareFailView(FAILURE_MESSAGE);
    }
  }
}