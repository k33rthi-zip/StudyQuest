package use_case.equip_avatar;

/**
 * The output boundary for the Equip Avatar Use Case.
 */
public interface EquipAvatarOutputBoundary {
    /**
     * Prepares the success view for the Equip Avatar Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(EquipAvatarOutputData outputData);

    /**
     * Prepares the failure view for the Equip Avatar Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}
