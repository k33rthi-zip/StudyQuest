package interface_adapter.purchase_avatar;

import entity.Avatar;
import use_case.purchase_avatar.PurchaseAvatarInputBoundary;
import use_case.purchase_avatar.PurchaseAvatarInputData;

/**
 * Controller for the Purchase Avatar Use Case.
 */
public class PurchaseAvatarController {
    private final PurchaseAvatarInputBoundary userPurchaseAvatarUseCaseInteractor;

    public PurchaseAvatarController(PurchaseAvatarInputBoundary userPurchaseAvatarUseCaseInteractor) {
        this.userPurchaseAvatarUseCaseInteractor = userPurchaseAvatarUseCaseInteractor;
    }

    /**
     * Executes the Purchase Avatar Use Case.
     * @param avatarName the name of the avatar selected to be purchased
     */
    public void execute(String avatarName) {
        final PurchaseAvatarInputData purchaseAvatarInputData = new PurchaseAvatarInputData(avatarName);
        userPurchaseAvatarUseCaseInteractor.execute(purchaseAvatarInputData);
    }
}
