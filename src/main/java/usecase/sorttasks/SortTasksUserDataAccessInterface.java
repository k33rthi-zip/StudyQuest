package usecase.sorttasks;

import entity.Task;
import java.util.List;

/**
 * The data access interface for the Sort Tasks Use Case.
 */
public interface SortTasksUserDataAccessInterface {

  /**
   * Returns every stored task, complete or not.
   *
   * @return all tasks
   */
  List<Task> getAllTasks();
}