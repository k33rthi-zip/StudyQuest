package usecase.purchaseavatar;

/**
 * The Input Data for the PurchaseAvatar Use Case.
 */
public class PurchaseAvatarInputData {

  private final String avatarName;

  /**
   * Constructs a PurchaseAvatarInputData.
   *
   * @param avatarName the name of the avatar to purchase
   */
  public PurchaseAvatarInputData(String avatarName) {
    this.avatarName = avatarName;
  }

  public String getAvatarName() {
    return avatarName;
  }

}