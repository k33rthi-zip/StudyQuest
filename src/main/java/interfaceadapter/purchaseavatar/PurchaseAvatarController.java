package interfaceadapter.purchaseavatar;

import usecase.purchaseavatar.PurchaseAvatarInputBoundary;
import usecase.purchaseavatar.PurchaseAvatarInputData;

/**
 * Controller for the Purchase Avatar Use Case.
 */
public class PurchaseAvatarController {
  private final PurchaseAvatarInputBoundary userPurchaseAvatarUseCaseInteractor;

  /**
   * Creates the controller.
   *
   * @param userPurchaseAvatarUseCaseInteractor the Purchase Avatar input boundary to call
   */
  public PurchaseAvatarController(PurchaseAvatarInputBoundary userPurchaseAvatarUseCaseInteractor) {
    this.userPurchaseAvatarUseCaseInteractor = userPurchaseAvatarUseCaseInteractor;
  }

  /**
   * Executes the Purchase Avatar Use Case.
   *
   * @param avatarName the name of the avatar selected to be purchased
   */
  public void execute(String avatarName) {
    final PurchaseAvatarInputData purchaseAvatarInputData = new PurchaseAvatarInputData(avatarName);
    userPurchaseAvatarUseCaseInteractor.execute(purchaseAvatarInputData);
  }
}