package usecase.equipavatar;

import entity.StudyCharacter;

/**
 * The user data access interface for the Equip Avatar Use Case.
 */
public interface EquipAvatarUserDataAccessInterface {

  /**
   * Gets the character of the user who is currently logged in.
   *
   * @return the current user's character, or null if no user is logged in
   */
  StudyCharacter getCharacter();

  /**
   * Saves the current user. Does nothing by default, because in-memory implementations do not
   * need to save to a file.
   */
  default void saveCurrentUser() {
    // In-memory implementations do not require file saving.
  }
}