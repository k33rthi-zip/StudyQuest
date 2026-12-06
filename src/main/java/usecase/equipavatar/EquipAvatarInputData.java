package usecase.equipavatar;

/**
 * The Input Data for the EquipAvatar Use Case.
 */
public class EquipAvatarInputData {

  private final String avatarName;

  /**
   * Creates the input data.
   *
   * @param avatarName the name of the avatar selected to be equipped
   */
  public EquipAvatarInputData(String avatarName) {
    this.avatarName = avatarName;
  }

  public String getAvatarName() {
    return avatarName;
  }

}