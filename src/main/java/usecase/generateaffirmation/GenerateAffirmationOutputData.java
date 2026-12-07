package usecase.generateaffirmation;

/**
 * Output data for the Generate Affirmation use case.
 */
public class GenerateAffirmationOutputData {
  private final String affirmation;

  /**
   * Constructs a GenerateAffirmationOutputData.
   *
   * @param affirmation the generated affirmation text
   */
  public GenerateAffirmationOutputData(String affirmation) {
    this.affirmation = affirmation;
  }

  public String getAffirmation() {
    return affirmation;
  }
}