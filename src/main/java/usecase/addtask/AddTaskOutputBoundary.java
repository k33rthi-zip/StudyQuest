package usecase.addtask;

/**
 * The output boundary for the Add Task Use Case.
 */
public interface AddTaskOutputBoundary {

  /**
   * Prepares the success view: the task was saved.
   *
   * @param outputData the upcoming tasks, already ordered
   */
  void prepareSuccessView(AddTaskOutputData outputData);

  /**
   * Prepares the failure view.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);

  /**
   * Asks the student to confirm adding a task whose due date is in the past.
   */
  void prepareConfirmPastDueView();
}