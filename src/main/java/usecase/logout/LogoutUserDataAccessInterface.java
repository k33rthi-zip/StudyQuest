package usecase.logout;

/**
 * Data access interface for the Logout use case.
 */
public interface LogoutUserDataAccessInterface {

  /**
   * Clears the currently logged-in user.
   */
  void clearCurrentUser();
}