package use_case.equip_avatar;

import entity.StudyCharacter;

public interface EquipAvatarUserDataAccessInterface {

    StudyCharacter getCharacter();

    default void saveCurrentUser() {
        // In-memory implementations do not require file saving.
    }
}