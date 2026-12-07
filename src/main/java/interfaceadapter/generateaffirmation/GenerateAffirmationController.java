package interfaceadapter.generateaffirmation;

import usecase.generateaffirmation.GenerateAffirmationInputBoundary;

/**
 * The controller for the Generate Affirmation Use Case.
 */
public class GenerateAffirmationController {

  private final GenerateAffirmationInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Generate Affirmation input boundary to call
   */
  public GenerateAffirmationController(GenerateAffirmationInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the generate affirmation use case.
   */
  public void execute() {
    interactor.execute();
  }
}