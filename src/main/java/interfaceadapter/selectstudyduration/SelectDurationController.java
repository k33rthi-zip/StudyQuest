package interfaceadapter.selectstudyduration;

import usecase.selectstudyduration.SelectDurationInputBoundary;
import usecase.selectstudyduration.SelectDurationInputData;

/**
 * The controller for the Select Study Duration Use Case.
 */
public class SelectDurationController {

  private final SelectDurationInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Select Duration input boundary to call
   */
  public SelectDurationController(
      SelectDurationInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the select study duration use case.
   *
   * @param selectedMinutes the number of minutes the student chose to study
   */
  public void execute(int selectedMinutes) {

    SelectDurationInputData inputData =
        new SelectDurationInputData(selectedMinutes);

    interactor.execute(inputData);
  }
}