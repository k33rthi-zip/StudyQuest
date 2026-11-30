package interface_adapter.equip_avatar;

import entity.Avatar;
import use_case.equip_avatar.EquipAvatarInputBoundary;
import use_case.equip_avatar.EquipAvatarInputData;

/**
 * Controller for the Equip Avatar Use Case.
 */
public class EquipAvatarController {
    private final EquipAvatarInputBoundary userEquipAvatarUseCaseInteractor;

    public EquipAvatarController(EquipAvatarInputBoundary userEquipAvatarUseCaseInteractor) {
        this.userEquipAvatarUseCaseInteractor = userEquipAvatarUseCaseInteractor;
    }

    /**
     * Executes the Equip Avatar Use Case.
     * @param avatarName the name of the avatar selected to be equipped
     */
    public void execute(String avatarName) {
        final EquipAvatarInputData equipAvatarInputData = new EquipAvatarInputData(avatarName);
        userEquipAvatarUseCaseInteractor.execute(equipAvatarInputData);
    }
}
