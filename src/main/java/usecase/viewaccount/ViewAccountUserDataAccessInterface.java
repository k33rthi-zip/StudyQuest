package usecase.viewaccount;

import entity.User;

/**
 * Data access interface for the View Account use case.
 */
public interface ViewAccountUserDataAccessInterface {

  /**
   * Returns the currently logged-in user.
   *
   * @return the current user, or null if no user is logged in
   */
  User getCurrentUser();
}