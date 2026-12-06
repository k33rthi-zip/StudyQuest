package usecase.addtask;

/**
 * The input boundary for the Add Task Use Case.
 */
public interface AddTaskInputBoundary {

  /**
   * Executes the add task use case.
   *
   * @param inputData the title, due date, priority and note the student entered
   */
  void execute(AddTaskInputData inputData);
}