package interfaceadapter.viewaccount;

import usecase.viewaccount.ViewAccountInputBoundary;

/**
 * The controller for the View Account Use Case.
 */
public class ViewAccountController {

  private final ViewAccountInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the View Account input boundary to call
   */
  public ViewAccountController(ViewAccountInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the view account use case.
   */
  public void execute() {
    interactor.execute();
  }
}