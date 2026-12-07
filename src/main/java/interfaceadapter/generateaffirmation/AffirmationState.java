package interfaceadapter.generateaffirmation;

/**
 * The state of the Affirmation screen: the affirmation to show and any error message.
 */
public class AffirmationState {
  private String affirmation = "";
  private String error = "";

  public String getAffirmation() {
    return affirmation;
  }

  public void setAffirmation(String affirmation) {
    this.affirmation = affirmation;
  }

  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error;
  }
}