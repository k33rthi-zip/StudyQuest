package usecase.purchaseavatar;

import entity.Avatar;
import entity.StudyCharacter;
import entity.Wardrobe;

/**
 * The Purchase Avatar Interactor.
 */
public class PurchaseAvatarInteractor implements PurchaseAvatarInputBoundary {
  private final PurchaseAvatarUserDataAccessInterface dataAccess;
  private final PurchaseAvatarOutputBoundary presenter;

  /**
   * Constructs a PurchaseAvatarInteractor.
   *
   * @param dataAccess the data access object used to read the current character
   * @param presenter the output boundary used to present the result
   */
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

    if (selectedAvatar == null){
      presenter.prepareFailView("Selected Avatar is null.");
      return;
    }
    else if (character.getCoins() < selectedAvatar.getPrice()) {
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