package entity;

import java.time.Duration;
import java.time.Instant;

/**
 * A study session: a planned length, how much was completed and its current status.
 */
public class StudySession {

  private final int plannedMinutes;
  private int minutesCompleted;
  private String status;
  private final Instant startTime;

  /**
   * Constructs a StudySession that starts now.
   *
   * @param plannedMinutes the planned length of the session in minutes
   * @throws IllegalArgumentException if the planned length is not positive
   */
  public StudySession(int plannedMinutes) {
    if (plannedMinutes <= 0) {
      throw new IllegalArgumentException(
          "Study duration must be positive."
      );
    }

    this.plannedMinutes = plannedMinutes;
    this.minutesCompleted = 0;
    this.status = "In Progress";
    this.startTime = Instant.now();
  }

  /**
   * Returns how many seconds are left in the session.
   *
   * @return the remaining seconds, never less than zero
   */
  public long getRemainingSeconds() {
    long elapsedSeconds = Duration.between(
        startTime, Instant.now()
    ).getSeconds();

    return Math.max(
        0, plannedMinutes * 60L - elapsedSeconds
    );
  }

  public boolean isFinished() {
    return getRemainingSeconds() == 0;
  }

  public int getPlannedMinutes() {
    return plannedMinutes;
  }

  public int getMinutesCompleted() {
    return minutesCompleted;
  }

  public String getStatus() {
    return status;
  }

  public Instant getStartTime() {
    return startTime;
  }

  /**
   * Marks the session as completed.
   *
   * @throws IllegalStateException if the session is not active or has not finished yet
   */
  public void complete() {
    if (!status.equals("In Progress")) {
      throw new IllegalStateException(
          "Session is not active."
      );
    }

    if (!isFinished()) {
      throw new IllegalStateException(
          "Session has not finished yet."
      );
    }

    minutesCompleted = plannedMinutes;
    status = "Completed";
  }

  /**
   * Ends the session early. Does nothing if the session is already completed or quit.
   *
   * @param minutesElapsed the number of minutes studied before quitting
   * @throws IllegalArgumentException if the elapsed minutes are negative
   */
  public void quit(int minutesElapsed) {
    if (status.equals("Completed")
        || status.equals("Quit")) {
      return;
    }

    if (minutesElapsed < 0) {
      throw new IllegalArgumentException(
          "Elapsed minutes cannot be negative."
      );
    }

    minutesCompleted = Math.min(
        minutesElapsed, plannedMinutes
    );

    status = "Quit";
  }

  /**
   * Returns the coins earned by this session.
   *
   * @return one coin for every five planned minutes if the session was completed, otherwise zero
   */
  public int earnCoin() {
    if (status.equals("Completed")) {
      return plannedMinutes / 5;
    }

    return 0;
  }
}