package entity;

/**
 * A student's character, which owns coins and a wardrobe of avatars.
 */
public class StudyCharacter {
  private int coins;
  private final Wardrobe wardrobe;

  /**
   * Constructs a StudyCharacter.
   *
   * @param coins    the number of coins the character starts with
   * @param wardrobe the character's wardrobe
   * @throws IllegalArgumentException if coins is negative or the wardrobe is null
   */
  public StudyCharacter(int coins, Wardrobe wardrobe) {
    if (coins < 0) {
      throw new IllegalArgumentException("Coins cannot be negative.");
    }

    if (wardrobe == null) {
      throw new IllegalArgumentException("Wardrobe cannot be null.");
    }

    this.coins = coins;
    this.wardrobe = wardrobe;
  }

  public int getCoins() {
    return coins;
  }

  public Wardrobe getWardrobe() {
    return wardrobe;
  }

  /**
   * Adds coins to the character.
   *
   * @param amount the number of coins to add, which must be positive
   * @throws IllegalArgumentException if the amount is not positive
   */
  public void addCoins(int amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Amount must be positive.");
    }

    coins = Math.addExact(coins, amount);
  }

  /**
   * Spends coins if the character has enough.
   *
   * @param amount the number of coins to spend, which must be positive
   * @return true if the coins were spent, false if the character can't afford it
   * @throws IllegalArgumentException if the amount is not positive
   */
  public boolean spendCoins(int amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Amount must be positive.");
    }

    if (coins < amount) {
      return false;
    }

    coins -= amount;
    return true;
  }

  /**
   * Checks whether the character has enough coins for a price.
   *
   * @param price the price to check, which must not be negative
   * @return true if the character has at least that many coins, false otherwise
   * @throws IllegalArgumentException if the price is negative
   */
  public boolean canAfford(int price) {
    if (price < 0) {
      throw new IllegalArgumentException("Price cannot be negative.");
    }

    return coins >= price;
  }

}