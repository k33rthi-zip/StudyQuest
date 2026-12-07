package usecase.equipavatar;

import entity.Avatar;

/**
 * Output Data for the Equip Avatar Use Case.
 */
public class EquipAvatarOutputData {

  private final Avatar currentAvatar;

  /**
   * Creates the output data.
   *
   * @param currentAvatar the avatar the student now has equipped
   */
  public EquipAvatarOutputData(Avatar currentAvatar) {
    this.currentAvatar = currentAvatar;
  }

  public Avatar getCurrentAvatar() {
    return currentAvatar;
  }
}