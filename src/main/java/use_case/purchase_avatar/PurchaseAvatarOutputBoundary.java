package use_case.purchase_avatar;

/**
 * The output boundary for the Purchase Avatar Use Case.
 */
public interface PurchaseAvatarOutputBoundary {
    /**
     * Prepares the success view for the Purchase Avatar Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(PurchaseAvatarOutputData outputData);

    /**
     * Prepares the failure view for the Purchase Avatar Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}
