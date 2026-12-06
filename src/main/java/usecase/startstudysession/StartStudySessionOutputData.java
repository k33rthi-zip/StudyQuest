package usecase.startstudysession;

import java.time.Instant;

/**
 * Output data for the Start Study Session use case.
 */
public class StartStudySessionOutputData {

  private final int plannedMinutes;
  private final long remainingSeconds;
  private final Instant endTime;

  /**
   * Constructs a StartStudySessionOutputData.
   *
   * @param plannedMinutes the number of minutes planned for the session
   * @param remainingSeconds the number of seconds remaining in the session
   * @param endTime the time at which the session ends
   */
  public StartStudySessionOutputData(
      int plannedMinutes,
      long remainingSeconds,
      Instant endTime) {

    this.plannedMinutes = plannedMinutes;
    this.remainingSeconds = remainingSeconds;
    this.endTime = endTime;
  }

  public int getPlannedMinutes() {
    return plannedMinutes;
  }

  public long getRemainingSeconds() {
    return remainingSeconds;
  }

  public Instant getEndTime() {
    return endTime;
  }
}