package usecase.viewaccount;

import entity.User;

/**
 * Interactor for the View Account use case.
 */
public class ViewAccountInteractor implements ViewAccountInputBoundary {

  private final ViewAccountUserDataAccessInterface userDataAccess;
  private final ViewAccountOutputBoundary outputBoundary;

  /**
   * Constructs a ViewAccountInteractor.
   *
   * @param userDataAccess the data access object used to read the current user
   * @param outputBoundary the output boundary used to present the result
   */
  public ViewAccountInteractor(
      ViewAccountUserDataAccessInterface userDataAccess,
      ViewAccountOutputBoundary outputBoundary) {
    this.userDataAccess = userDataAccess;
    this.outputBoundary = outputBoundary;
  }

  @Override
  public void execute() {
    User user = userDataAccess.getCurrentUser();

    if (user == null) {
      outputBoundary.prepareFailView("No user is currently logged in.");
      return;
    }

    String username = user.getUsername();
    int coins = user.getCharacter().getCoins();

    ViewAccountOutputData outputData =
        new ViewAccountOutputData(username, coins);

    outputBoundary.prepareSuccessView(outputData);
  }
}