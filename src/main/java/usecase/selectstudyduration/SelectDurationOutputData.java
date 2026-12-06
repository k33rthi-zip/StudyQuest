package usecase.selectstudyduration;

/**
 * Output data for the select study duration use case.
 */
public class SelectDurationOutputData {
  private final int selectedMinutes;

  /**
   * Constructs a SelectDurationOutputData.
   *
   * @param selectedMinutes the selected study duration in minutes
   */
  public SelectDurationOutputData(int selectedMinutes) {
    this.selectedMinutes = selectedMinutes;
  }

  public int getSelectedMinutes() {
    return selectedMinutes;
  }
}