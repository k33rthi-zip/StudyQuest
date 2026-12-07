package interfaceadapter.equipavatar;

import usecase.equipavatar.EquipAvatarInputBoundary;
import usecase.equipavatar.EquipAvatarInputData;

/**
 * Controller for the Equip Avatar Use Case.
 */
public class EquipAvatarController {
  private final EquipAvatarInputBoundary userEquipAvatarUseCaseInteractor;

  /**
   * Creates the controller.
   *
   * @param userEquipAvatarUseCaseInteractor the Equip Avatar input boundary to call
   */
  public EquipAvatarController(EquipAvatarInputBoundary userEquipAvatarUseCaseInteractor) {
    this.userEquipAvatarUseCaseInteractor = userEquipAvatarUseCaseInteractor;
  }

  /**
   * Executes the Equip Avatar Use Case.
   *
   * @param avatarName the name of the avatar selected to be equipped
   */
  public void execute(String avatarName) {
    final EquipAvatarInputData equipAvatarInputData = new EquipAvatarInputData(avatarName);
    userEquipAvatarUseCaseInteractor.execute(equipAvatarInputData);
  }
}