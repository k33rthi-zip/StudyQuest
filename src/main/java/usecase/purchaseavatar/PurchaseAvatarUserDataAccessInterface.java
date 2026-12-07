package usecase.purchaseavatar;

import entity.StudyCharacter;

/**
 * Data access interface for the Purchase Avatar use case.
 */
public interface PurchaseAvatarUserDataAccessInterface {

  /**
   * Returns the character of the currently logged-in user.
   *
   * @return the current character, or null if no user is logged in
   */
  StudyCharacter getCharacter();

}