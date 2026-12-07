package usecase.signup;

import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import java.util.ArrayList;

/**
 * Interactor for the Signup use case.
 */
public class SignupInteractor implements SignupInputBoundary {

  private static final int INITIAL_COINS = 100;
  private static final int MIN_PASSWORD_LENGTH = 8;

  private final SignupUserDataAccessInterface userDataAccessObject;
  private final SignupOutputBoundary presenter;

  /**
   * Constructs a SignupInteractor.
   *
   * @param userDataAccessObject the data access object used to look up and save users
   * @param presenter the output boundary used to present the result
   */
  public SignupInteractor(
      SignupUserDataAccessInterface userDataAccessObject,
      SignupOutputBoundary presenter) {

    this.userDataAccessObject = userDataAccessObject;
    this.presenter = presenter;
  }

  @Override
  public void execute(SignupInputData signupInputData) {

    String username = signupInputData.getUsername();
    String password = signupInputData.getPassword();
    String repeatPassword = signupInputData.getRepeatPassword();

    if (username == null || username.isBlank()) {
      presenter.prepareFailView("Username cannot be empty.");
      return;
    }

    if (password == null || password.isBlank()
        || password.length() < MIN_PASSWORD_LENGTH) {
      presenter.prepareFailView(
          "Password must contain at least 8 characters.");
      return;
    }

    if (!password.equals(repeatPassword)) {
      presenter.prepareFailView("Passwords do not match.");
      return;
    }

    if (userDataAccessObject.existsByName(username)) {
      presenter.prepareFailView("Username already exists.");
      return;
    }

    Wardrobe wardrobe = new Wardrobe();

    StudyCharacter character =
        new StudyCharacter(INITIAL_COINS, wardrobe);

    User user = new User(
        username,
        password,
        character,
        new ArrayList<>()
    );

    userDataAccessObject.save(user);

    SignupOutputData outputData =
        new SignupOutputData(user.getUsername());

    presenter.prepareSuccessView(outputData);
  }
}