package interfaceadapter.quitstudysession;

import usecase.quitstudysession.QuitStudySessionInputBoundary;
import usecase.quitstudysession.QuitStudySessionInputData;

/**
 * The controller for the Quit Study Session Use Case.
 */
public class QuitStudySessionController {

  private final QuitStudySessionInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Quit Study Session input boundary to call
   */
  public QuitStudySessionController(
      QuitStudySessionInputBoundary interactor) {

    this.interactor = interactor;
  }

  /**
   * Executes the quit study session use case.
   *
   * @param username the username of the student who is quitting the session
   */
  public void execute(String username) {

    QuitStudySessionInputData inputData =
        new QuitStudySessionInputData(username);

    interactor.execute(inputData);
  }
}