package usecase.sorttasks;

import entity.Task;
import java.util.List;

/**
 * The output data for the Sort Tasks Use Case.
 */
public class SortTasksOutputData {

  private final List<Task> sortedTasks;
  private final SortOption sortOption;
  private final boolean announceResult;

  /**
   * Constructs a SortTasksOutputData.
   *
   * @param sortedTasks the incomplete tasks in sorted order
   * @param sortOption the sort option that was applied
   * @param announceResult whether the result should be announced to the user
   */
  public SortTasksOutputData(
      List<Task> sortedTasks,
      SortOption sortOption,
      boolean announceResult) {
    this.sortedTasks = sortedTasks;
    this.sortOption = sortOption;
    this.announceResult = announceResult;
  }

  public List<Task> getSortedTasks() {
    return sortedTasks;
  }

  public SortOption getSortOption() {
    return sortOption;
  }

  public boolean isAnnounceResult() {
    return announceResult;
  }
}