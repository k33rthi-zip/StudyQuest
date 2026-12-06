package use_case.equip_avatar;

import entity.Avatar;
import entity.Wardrobe;
import entity.StudyCharacter;

/**
 * The Equip Avatar Interactor.
 */
public class EquipAvatarInteractor implements EquipAvatarInputBoundary {
    private final EquipAvatarUserDataAccessInterface dataAccess;
    private final EquipAvatarOutputBoundary presenter;

    public EquipAvatarInteractor(
            EquipAvatarUserDataAccessInterface dataAccess,
            EquipAvatarOutputBoundary presenter) {

        this.dataAccess = dataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(EquipAvatarInputData inputData) {

        StudyCharacter character = dataAccess.getCharacter();

        if (character == null) {
            presenter.prepareFailView("No user is logged in.");
            return;
        }

        Wardrobe wardrobe = character.getWardrobe();

        Avatar selectedAvatar = wardrobe.getPurchasedAvatar(inputData.getAvatarName());

        if (selectedAvatar == null) {
            presenter.prepareFailView(
                    "You do not own this avatar.");
            return;
        }

        wardrobe.equipAvatar(selectedAvatar);

        dataAccess.saveCurrentUser();

        EquipAvatarOutputData outputData = new EquipAvatarOutputData(selectedAvatar);

        presenter.prepareSuccessView(outputData);
    }
}
