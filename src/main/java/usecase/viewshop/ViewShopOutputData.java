package usecase.viewshop;

import entity.Avatar;
import java.util.List;

/**
 * Output data for the View Shop use case.
 */
public class ViewShopOutputData {
  private final Avatar currentAvatar;
  private final List<Avatar> purchasedAvatars;
  private final List<Avatar> unpurchasedAvatars;

  /**
   * Constructs a ViewShopOutputData.
   *
   * @param currentAvatar the avatar the character currently has equipped
   * @param purchasedAvatars the avatars the user has purchased
   * @param unpurchasedAvatars the avatars the user has not yet purchased
   */
  public ViewShopOutputData(
      Avatar currentAvatar,
      List<Avatar> purchasedAvatars,
      List<Avatar> unpurchasedAvatars) {
    this.currentAvatar = currentAvatar;
    this.purchasedAvatars = purchasedAvatars;
    this.unpurchasedAvatars = unpurchasedAvatars;
  }

  public Avatar getCurrentAvatar() {
    return currentAvatar;
  }

  public List<Avatar> getPurchasedAvatars() {
    return purchasedAvatars;
  }

  public List<Avatar> getUnpurchasedAvatars() {
    return unpurchasedAvatars;
  }
}