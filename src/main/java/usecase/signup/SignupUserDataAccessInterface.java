package usecase.signup;

import entity.User;

/**
 * Data access interface for the Signup use case.
 */
public interface SignupUserDataAccessInterface {

  /**
   * Checks whether a user with the given username already exists.
   *
   * @param username the username to look up
   * @return true if a user with that username exists, false otherwise
   */
  boolean existsByName(String username);

  /**
   * Saves the given user.
   *
   * @param user the user to save
   */
  void save(User user);
}