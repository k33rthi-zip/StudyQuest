package usecase.viewaccount;

/**
 * Output data for the View Account use case.
 */
public class ViewAccountOutputData {
  private final String username;
  private final int coins;

  /**
   * Constructs a ViewAccountOutputData.
   *
   * @param username the username of the current user
   * @param coins the number of coins the current user has
   */
  public ViewAccountOutputData(String username, int coins) {
    this.username = username;
    this.coins = coins;
  }

  public String getUsername() {
    return username;
  }

  public int getCoins() {
    return coins;
  }
}