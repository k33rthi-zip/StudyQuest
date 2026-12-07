package dataaccess;

import entity.Task;
import java.util.ArrayList;
import java.util.List;
import usecase.addtask.AddTaskUserDataAccessInterface;
import usecase.completetask.CompleteTaskUserDataAccessInterface;
import usecase.sorttasks.SortTasksUserDataAccessInterface;

/**
 * In-memory data access for tasks. Tasks are lost when the app closes.
 */
public class InMemoryTaskDataAccessObject
    implements AddTaskUserDataAccessInterface, CompleteTaskUserDataAccessInterface,
    SortTasksUserDataAccessInterface {

  private final List<Task> tasks = new ArrayList<>();

  @Override
  public void saveTask(Task task) {
    tasks.add(task);
  }

  @Override
  public List<Task> getAllTasks() {
    return new ArrayList<>(tasks);
  }

  @Override
  public Task getTaskById(String taskId) {
    for (Task task : tasks) {
      if (task.getId().equals(taskId)) {
        return task;
      }
    }
    return null;
  }

  @Override
  public void updateTask(Task task) {
    // Tasks are held by reference, so the stored object is already up to date.
  }
}