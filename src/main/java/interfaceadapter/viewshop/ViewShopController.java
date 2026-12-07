package interfaceadapter.viewshop;

import usecase.viewshop.ViewShopInputBoundary;

/**
 * The controller for the View Shop Use Case.
 */
public class ViewShopController {

  private final ViewShopInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the View Shop input boundary to call
   */
  public ViewShopController(ViewShopInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the view shop use case.
   */
  public void execute() {
    interactor.execute();
  }
}