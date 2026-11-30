package use_case.equip_avatar;

import entity.Avatar;

/**
 * The Input Data for the EquipAvatar Use Case.
 */
public class EquipAvatarInputData {

    private final String avatarName;

    public EquipAvatarInputData(String avatarName) {
        this.avatarName = avatarName;
    }

    public String getAvatarName() {
        return avatarName;
    }

}
