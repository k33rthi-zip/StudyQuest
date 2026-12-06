package interfaceadapter.logout;

import usecase.logout.LogoutInputBoundary;

/**
 * The controller for the Logout Use Case.
 */
public class LogoutController {

  private final LogoutInputBoundary logoutInteractor;

  /**
   * Creates the controller.
   *
   * @param logoutInteractor the Logout input boundary to call
   */
  public LogoutController(LogoutInputBoundary logoutInteractor) {
    this.logoutInteractor = logoutInteractor;
  }

  /**
   * Executes the logout use case.
   */
  public void execute() {
    logoutInteractor.execute();
  }
}