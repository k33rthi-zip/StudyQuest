package usecase.quitstudysession;

/**
 * Output data for the Quit Study Session use case.
 */
public class QuitStudySessionOutputData {

  private final int plannedMinutes;
  private final int minutesCompleted;

  /**
   * Constructs a QuitStudySessionOutputData.
   *
   * @param plannedMinutes the number of minutes originally planned
   * @param minutesCompleted the number of minutes completed before quitting
   */
  public QuitStudySessionOutputData(
      int plannedMinutes,
      int minutesCompleted) {

    this.plannedMinutes = plannedMinutes;
    this.minutesCompleted = minutesCompleted;
  }

  public int getPlannedMinutes() {
    return plannedMinutes;
  }

  public int getMinutesCompleted() {
    return minutesCompleted;
  }
}