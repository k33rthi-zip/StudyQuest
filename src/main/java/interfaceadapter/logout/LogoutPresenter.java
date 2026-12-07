package interfaceadapter.logout;

import usecase.logout.LogoutOutputBoundary;

/**
 * The Presenter for the Logout Use Case.
 */
public class LogoutPresenter implements LogoutOutputBoundary {

  private final Runnable logoutSuccessAction;

  /**
   * Creates the presenter.
   *
   * @param logoutSuccessAction the action to run after a successful logout
   */
  public LogoutPresenter(Runnable logoutSuccessAction) {
    this.logoutSuccessAction = logoutSuccessAction;
  }

  @Override
  public void prepareSuccessView() {
    logoutSuccessAction.run();
  }
}