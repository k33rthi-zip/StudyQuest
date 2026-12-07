package usecase.viewshop;

import entity.StudyCharacter;
import entity.Wardrobe;

/**
 * Interactor for the View Shop use case.
 */
public class ViewShopInteractor implements ViewShopInputBoundary {

  private final ViewShopUserDataAccessInterface viewShopDataAccess;
  private final ViewShopOutputBoundary outputBoundary;

  /**
   * Constructs a ViewShopInteractor.
   *
   * @param userDataAccess the data access object used to read the current character
   * @param outputBoundary the output boundary used to present the result
   */
  public ViewShopInteractor(
      ViewShopUserDataAccessInterface userDataAccess,
      ViewShopOutputBoundary outputBoundary) {
    this.viewShopDataAccess = userDataAccess;
    this.outputBoundary = outputBoundary;
  }

  @Override
  public void execute() {
    StudyCharacter character = viewShopDataAccess.getCharacter();

    if (character == null) {
      outputBoundary.prepareFailView("No character found.");
      return;
    }

    Wardrobe wardrobe = character.getWardrobe();

    ViewShopOutputData outputData =
        new ViewShopOutputData(
            wardrobe.getCurrentAvatar(),
            wardrobe.getPurchasedAvatars(),
            wardrobe.getUnpurchasedAvatars()
        );

    outputBoundary.prepareSuccessView(outputData);

  }
}