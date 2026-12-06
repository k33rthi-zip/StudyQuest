package interfaceadapter.completetask;

import usecase.completetask.CompleteTaskInputBoundary;
import usecase.completetask.CompleteTaskInputData;

/**
 * The controller for the Complete Task Use Case.
 */
public class CompleteTaskController {

  private final CompleteTaskInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Complete Task input boundary to call
   */
  public CompleteTaskController(CompleteTaskInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the complete task use case.
   *
   * @param taskId the id of the task the student selected
   */
  public void execute(String taskId) {
    interactor.execute(new CompleteTaskInputData(taskId));
  }
}