package usecase.startstudysession;

/**
 * Input data for the Start Study Session use case.
 */
public class StartStudySessionInputData {

  private final String username;
  private final int plannedMinutes;

  /**
   * Constructs a StartStudySessionInputData.
   *
   * @param username the username of the user starting the session
   * @param plannedMinutes the number of minutes the user plans to study
   */
  public StartStudySessionInputData(
      String username, int plannedMinutes) {
    this.username = username;
    this.plannedMinutes = plannedMinutes;
  }

  public String getUsername() {
    return username;
  }

  public int getPlannedMinutes() {
    return plannedMinutes;
  }
}