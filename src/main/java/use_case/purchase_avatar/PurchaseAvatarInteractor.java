package use_case.purchase_avatar;

import entity.Avatar;
import entity.Wardrobe;
import entity.StudyCharacter;

/**
 * The Purchase Avatar Interactor.
 */
public class PurchaseAvatarInteractor implements PurchaseAvatarInputBoundary {
    private final PurchaseAvatarUserDataAccessInterface dataAccess;
    private final PurchaseAvatarOutputBoundary presenter;

    public PurchaseAvatarInteractor(
            PurchaseAvatarUserDataAccessInterface dataAccess,
            PurchaseAvatarOutputBoundary presenter) {

        this.dataAccess = dataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(PurchaseAvatarInputData inputData) {

        StudyCharacter character = dataAccess.getCharacter();

        if (character == null) {
            presenter.prepareFailView("No user is logged in.");
            return;
        }

        Wardrobe wardrobe = character.getWardrobe();

        Avatar selectedAvatar = wardrobe.getUnpurchasedAvatar(inputData.getAvatarName());

        if (character.getCoins() < selectedAvatar.getPrice()) {
            presenter.prepareFailView(
                    "You do not have enough coins to purchase "
                            + selectedAvatar.getAvatarName() + "'s avatar");
            return;
        }

        wardrobe.purchaseAvatar(selectedAvatar);
        character.spendCoins(selectedAvatar.getPrice());

        PurchaseAvatarOutputData outputData =
                new PurchaseAvatarOutputData(
                        wardrobe.getPurchasedAvatars(),
                        wardrobe.getUnpurchasedAvatars(),
                        character.getCoins()
                );

        presenter.prepareSuccessView(outputData);
    }
}