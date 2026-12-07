package usecase.completestudysession;

import entity.User;

/**
 * The user data access interface for the Complete Study Session Use Case.
 */
public interface CompleteStudySessionUserDataAccessInterface {

  /**
   * Gets the user who is currently logged in.
   *
   * @return the current user
   */
  User getCurrentUser();

  /**
   * Saves the current user. Does nothing by default, because in-memory implementations do not
   * need to save to a file.
   */
  default void saveCurrentUser() {
    // In-memory implementations do not require file saving.
  }
}