package data_access;

import entity.StudyCharacter;
import use_case.purchase_avatar.PurchaseAvatarUserDataAccessInterface;

public class InMemoryPurchaseAvatarDataAccessObject
        implements PurchaseAvatarUserDataAccessInterface {

    private final InMemoryViewAccountDataAccessObject userDAO;

    public InMemoryPurchaseAvatarDataAccessObject(InMemoryViewAccountDataAccessObject userDAO) {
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
