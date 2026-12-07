package usecase.login;

import entity.User;

/**
 * Data access interface for the Login use case.
 */
public interface LoginUserDataAccessInterface {

  /**
   * Checks whether a user with the given username exists.
   *
   * @param username the username to look up
   * @return true if a user with that username exists, false otherwise
   */
  boolean existsByName(String username);

  /**
   * Returns the user with the given username.
   *
   * @param username the username to look up
   * @return the matching user
   */
  User get(String username);

  /**
   * Sets the currently logged-in user.
   *
   * @param user the user to set as the current user
   */
  void setCurrentUser(User user);
}