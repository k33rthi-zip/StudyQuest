package interfaceadapter.completestudysession;

import usecase.completestudysession.CompleteStudySessionInputBoundary;
import usecase.completestudysession.CompleteStudySessionInputData;

/**
 * The controller for the Complete Study Session Use Case.
 */
public class CompleteSessionController {

  private final CompleteStudySessionInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Complete Study Session input boundary to call
   */
  public CompleteSessionController(
      CompleteStudySessionInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the complete study session use case.
   *
   * @param username the username of the student who finished the session
   */
  public void execute(String username) {

    CompleteStudySessionInputData inputData =
        new CompleteStudySessionInputData(username);

    interactor.execute(inputData);
  }
}