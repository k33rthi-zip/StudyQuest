package interfaceadapter.addtask;

import usecase.addtask.AddTaskInputBoundary;
import usecase.addtask.AddTaskInputData;

/**
 * The controller for the Add Task Use Case.
 */
public class AddTaskController {
  private final AddTaskInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Add Task input boundary to call
   */
  public AddTaskController(AddTaskInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the add task use case.
   *
   * @param title the task title
   * @param dueDate the due date as typed (YYYY-MM-DD)
   * @param priority 1 (low), 2 (mid) or 3 (high)
   * @param note optional note text
   * @param confirmPastDue true if the student already agreed to a past due date
   */
  public void execute(String title, String dueDate, int priority, String note,
                      boolean confirmPastDue) {
    interactor.execute(new AddTaskInputData(title, dueDate, priority, note, confirmPastDue));
  }
}