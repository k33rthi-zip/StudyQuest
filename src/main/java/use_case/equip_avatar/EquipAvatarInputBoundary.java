package use_case.equip_avatar;

/**
 * Input Boundary for actions which are related to equipping an avatar.
 */
public interface EquipAvatarInputBoundary {

    /**
     * Executes the equip avatar use case.
     * @param equipAvatarInputData the input data
     */
    void execute(EquipAvatarInputData equipAvatarInputData);
}
