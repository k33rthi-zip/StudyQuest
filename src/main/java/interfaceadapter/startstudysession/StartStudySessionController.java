package interfaceadapter.startstudysession;

import usecase.startstudysession.StartStudySessionInputBoundary;
import usecase.startstudysession.StartStudySessionInputData;

/**
 * The controller for the Start Study Session Use Case.
 */
public class StartStudySessionController {

  private final StartStudySessionInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Start Study Session input boundary to call
   */
  public StartStudySessionController(
      StartStudySessionInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the start study session use case.
   *
   * @param username the username of the student starting the session
   * @param plannedMinutes the number of minutes the student plans to study
   */
  public void execute(String username, int plannedMinutes) {

    StartStudySessionInputData inputData =
        new StartStudySessionInputData(
            username, plannedMinutes
        );

    interactor.execute(inputData);
  }
}