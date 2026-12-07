package usecase.equipavatar;

import entity.Avatar;
import entity.StudyCharacter;
import entity.Wardrobe;

/**
 * The Equip Avatar Interactor.
 */
public class EquipAvatarInteractor implements EquipAvatarInputBoundary {
  private final EquipAvatarUserDataAccessInterface dataAccess;
  private final EquipAvatarOutputBoundary presenter;

  /**
   * Creates the interactor.
   *
   * @param dataAccess where the student's character is read from and saved
   * @param presenter the output boundary that shows the result
   */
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