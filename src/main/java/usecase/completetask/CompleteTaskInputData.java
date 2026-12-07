package usecase.completetask;

/**
 * The input data for the Complete Task Use Case.
 */
public class CompleteTaskInputData {

  private final String taskId;

  /**
   * Creates the input data.
   *
   * @param taskId the id of the task the student selected
   */
  public CompleteTaskInputData(String taskId) {
    this.taskId = taskId;
  }

  public String getTaskId() {
    return taskId;
  }
}