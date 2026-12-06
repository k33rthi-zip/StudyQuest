package usecase.addtask;

import entity.Task;
import java.util.List;

/**
 * The data access interface for the Add Task Use Case.
 */
public interface AddTaskUserDataAccessInterface {

  /**
   * Saves a new task.
   *
   * @param task the task to save
   */
  void saveTask(Task task);

  /**
   * Gets every saved task, including completed ones.
   *
   * @return all the tasks
   */
  List<Task> getAllTasks();
}