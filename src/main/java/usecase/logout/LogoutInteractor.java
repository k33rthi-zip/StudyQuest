package usecase.logout;

/**
 * Interactor for the Logout use case.
 */
public class LogoutInteractor implements LogoutInputBoundary {

  private final LogoutUserDataAccessInterface userDataAccessObject;
  private final LogoutOutputBoundary presenter;

  /**
   * Constructs a LogoutInteractor.
   *
   * @param userDataAccessObject the data access object that tracks the current user
   * @param presenter the output boundary used to present the result
   */
  public LogoutInteractor(
      LogoutUserDataAccessInterface userDataAccessObject,
      LogoutOutputBoundary presenter) {

    this.userDataAccessObject = userDataAccessObject;
    this.presenter = presenter;
  }

  @Override
  public void execute() {
    userDataAccessObject.clearCurrentUser();
    presenter.prepareSuccessView();
  }
}