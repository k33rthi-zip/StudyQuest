package usecase.addtask;

import entity.Task;
import java.util.List;

/**
 * The output data for the Add Task Use Case: the upcoming tasks list, ordered by due date then
 * priority.
 */
public class AddTaskOutputData {

  private final List<Task> upcomingTasks;

  /**
   * Creates the output data.
   *
   * @param upcomingTasks the upcoming tasks, already ordered
   */
  public AddTaskOutputData(List<Task> upcomingTasks) {
    this.upcomingTasks = upcomingTasks;
  }

  public List<Task> getUpcomingTasks() {
    return upcomingTasks;
  }
}