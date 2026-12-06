package usecase.viewshop;

import entity.StudyCharacter;

/**
 * Data access interface for the View Shop use case.
 */
public interface ViewShopUserDataAccessInterface {

  /**
   * Returns the character of the currently logged-in user.
   *
   * @return the current character, or null if no user is logged in
   */
  StudyCharacter getCharacter();

}