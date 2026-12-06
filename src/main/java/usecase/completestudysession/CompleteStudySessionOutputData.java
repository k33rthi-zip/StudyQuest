package usecase.completestudysession;

/**
 * The output data for the Complete Study Session Use Case.
 */
public class CompleteStudySessionOutputData {

  private final int minutesCompleted;
  private final int coinsEarned;
  private final int totalCoins;

  /**
   * Creates the output data.
   *
   * @param minutesCompleted the number of minutes the student studied
   * @param coinsEarned the coins earned for this session
   * @param totalCoins the student's coin balance after the session
   */
  public CompleteStudySessionOutputData(
      int minutesCompleted,
      int coinsEarned,
      int totalCoins) {

    this.minutesCompleted = minutesCompleted;
    this.coinsEarned = coinsEarned;
    this.totalCoins = totalCoins;
  }

  public int getMinutesCompleted() {
    return minutesCompleted;
  }

  public int getCoinsEarned() {
    return coinsEarned;
  }

  public int getTotalCoins() {
    return totalCoins;
  }
}