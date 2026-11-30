package use_case.equip_avatar;

import entity.Avatar;

/**
 * Output Data for the Equip Avatar Use Case.
 */
public class EquipAvatarOutputData {

    private final Avatar currentAvatar;

    public EquipAvatarOutputData(Avatar currentAvatar) {
        this.currentAvatar = currentAvatar;
    }

    public Avatar getCurrentAvatar() {
        return currentAvatar;
    }
}