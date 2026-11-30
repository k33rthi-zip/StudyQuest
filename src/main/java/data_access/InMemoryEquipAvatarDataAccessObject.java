package data_access;

import entity.StudyCharacter;
import use_case.equip_avatar.EquipAvatarUserDataAccessInterface;

public class InMemoryEquipAvatarDataAccessObject
        implements EquipAvatarUserDataAccessInterface {

    private final InMemoryViewAccountDataAccessObject userDAO;

    public InMemoryEquipAvatarDataAccessObject(InMemoryViewAccountDataAccessObject userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public StudyCharacter getCharacter() {
        if (userDAO.getCurrentUser() == null) {
            return null;
        }

        return userDAO.getCurrentUser().getCharacter();
    }
}