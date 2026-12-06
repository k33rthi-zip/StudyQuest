package usecase.login;

import entity.User;

/**
 * Interactor for the Login use case.
 */
public class LoginInteractor implements LoginInputBoundary {

  private final LoginUserDataAccessInterface userDataAccessObject;
  private final LoginOutputBoundary presenter;

  /**
   * Constructs a LoginInteractor.
   *
   * @param userDataAccessObject the data access object used to look up users
   * @param presenter the output boundary used to present the result
   */
  public LoginInteractor(
      LoginUserDataAccessInterface userDataAccessObject,
      LoginOutputBoundary presenter) {

    this.userDataAccessObject = userDataAccessObject;
    this.presenter = presenter;
  }

  @Override
  public void execute(LoginInputData loginInputData) {

    String username = loginInputData.getUsername();
    String password = loginInputData.getPassword();

    if (username == null || username.isBlank()) {
      presenter.prepareFailView("Username cannot be empty.");
      return;
    }

    if (password == null || password.isBlank()) {
      presenter.prepareFailView("Password cannot be empty.");
      return;
    }

    if (!userDataAccessObject.existsByName(username)) {
      presenter.prepareFailView("Invalid username or password.");
      return;
    }

    User user = userDataAccessObject.get(username);

    if (!user.verifyPassword(password)) {
      presenter.prepareFailView("Invalid username or password.");
      return;
    }

    userDataAccessObject.setCurrentUser(user);

    LoginOutputData outputData =
        new LoginOutputData(user.getUsername());

    presenter.prepareSuccessView(outputData);
  }
}