package usecase.selectstudyduration;

/**
 * Input data for the Select Study Duration use case.
 */
public class SelectDurationInputData {
  private final int selectedMinutes;

  /**
   * Constructs a SelectDurationInputData.
   *
   * @param selectedMinutes the number of minutes the user selected
   */
  public SelectDurationInputData(int selectedMinutes) {
    this.selectedMinutes = selectedMinutes;
  }

  public int getSelectedMinutes() {
    return selectedMinutes;
  }
}