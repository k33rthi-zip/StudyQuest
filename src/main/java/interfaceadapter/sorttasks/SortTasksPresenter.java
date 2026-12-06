package interfaceadapter.sorttasks;

import interfaceadapter.tasklist.AddTaskState;
import interfaceadapter.tasklist.AddTaskViewModel;
import interfaceadapter.tasklist.TaskListPresenter;
import usecase.sorttasks.SortOption;
import usecase.sorttasks.SortTasksOutputBoundary;
import usecase.sorttasks.SortTasksOutputData;

/**
 * The Presenter for the Sort Tasks Use Case. It updates the Task Manager screen's view model,
 * which is shared with the Add Task and Complete Task use cases. The shared steps live in
 * {@link TaskListPresenter}.
 */
public class SortTasksPresenter extends TaskListPresenter implements SortTasksOutputBoundary {

  private boolean announceResult;
  private SortOption sortOption = SortOption.DUE_DATE;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Task Manager screen
   */
  public SortTasksPresenter(AddTaskViewModel viewModel) {
    super(viewModel);
  }

  @Override
  public void prepareSuccessView(SortTasksOutputData outputData) {
    announceResult = outputData.isAnnounceResult();
    sortOption = outputData.getSortOption();
    showTaskList(outputData.getSortedTasks());
  }

  @Override
  protected void updateStatus(AddTaskState state) {
    // When the list is only being re-sorted after adding or completing a task, leave the status
    // message alone so "Task added." or the coins earned stay visible.
    if (announceResult) {
      state.setError("");
      state.setTaskAdded(false);
      if (state.getUpcomingTasks().isEmpty()) {
        state.setSuccessMessage("");
      } else {
        state.setSuccessMessage("Sorted by " + label(sortOption) + ".");
      }
    }
  }

  private static String label(SortOption option) {
    return option == SortOption.PRIORITY ? "Priority" : "Due Date";
  }
}