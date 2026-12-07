package dataaccess;

import entity.User;
import java.util.HashMap;
import java.util.Map;
import usecase.completestudysession.CompleteStudySessionUserDataAccessInterface;
import usecase.login.LoginUserDataAccessInterface;
import usecase.logout.LogoutUserDataAccessInterface;
import usecase.signup.SignupUserDataAccessInterface;
import usecase.viewaccount.ViewAccountUserDataAccessInterface;

/**
 * In-memory data access for the account use cases: signup, login, logout and view account.
 */
public class InMemoryViewAccountDataAccessObject
    implements ViewAccountUserDataAccessInterface,
    CompleteStudySessionUserDataAccessInterface,
    SignupUserDataAccessInterface,
    LoginUserDataAccessInterface,
    LogoutUserDataAccessInterface {

  private final Map<String, User> users = new HashMap<>();

  private User currentUser;

  /**
   * Constructs an InMemoryViewAccountDataAccessObject.
   *
   * @param currentUser the user who is logged in to start with, or null for none
   */
  public InMemoryViewAccountDataAccessObject(User currentUser) {
    this.currentUser = currentUser;

    if (currentUser != null) {
      users.put(currentUser.getUsername(), currentUser);
    }
  }

  @Override
  public User getCurrentUser() {
    return currentUser;
  }

  @Override
  public boolean existsByName(String username) {
    return users.containsKey(username);
  }

  @Override
  public void save(User user) {
    users.put(user.getUsername(), user);
  }

  @Override
  public User get(String username) {
    return users.get(username);
  }

  @Override
  public void setCurrentUser(User user) {
    this.currentUser = user;
  }

  @Override
  public void clearCurrentUser() {
    this.currentUser = null;
  }
}