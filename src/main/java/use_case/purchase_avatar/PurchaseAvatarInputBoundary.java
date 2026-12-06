package use_case.purchase_avatar;

/**
 * Input Boundary for actions which are related to purchasing an avatar.
 */
public interface PurchaseAvatarInputBoundary {

    /**
     * Executes the purchase avatar use case.
     * @param purchaseAvatarInputData the input data
     */
    void execute(PurchaseAvatarInputData purchaseAvatarInputData);
}
