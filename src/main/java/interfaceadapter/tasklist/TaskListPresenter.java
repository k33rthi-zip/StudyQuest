package interfaceadapter.tasklist;

import entity.Task;
import java.util.ArrayList;
import java.util.List;

/**
 * The common skeleton for every presenter that updates the Task Manager screen (Add Task,
 * Complete Task and Sort Tasks).
 *
 * <p>This is the Template Method design pattern. {@link #showTaskList(List)} fixes the order of
 * the steps (turn the tasks into table rows, update the state, notify the view) and is final so
 * subclasses cannot change that order. The one step that differs between use cases, the status
 * message, is left to the subclass in {@link #updateStatus(AddTaskState)}.
 */
public abstract class TaskListPresenter {

  protected final AddTaskViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Task Manager screen
   */
  protected TaskListPresenter(AddTaskViewModel viewModel) {
    this.viewModel = viewModel;
  }

  /**
   * The template method: shows these tasks in the Task List and lets the subclass set the
   * status message.
   *
   * @param tasks the tasks to show, already in the order they should appear
   */
  protected final void showTaskList(List<Task> tasks) {
    final List<String> rows = new ArrayList<>();
    final List<String> ids = new ArrayList<>();
    for (Task task : tasks) {
      rows.add(TaskRowFormatter.format(task));
      ids.add(task.getId());
    }
    final AddTaskState state = viewModel.getState();
    state.setUpcomingTasks(rows);
    state.setUpcomingTaskIds(ids);
    state.setConfirmPastDueRequested(false);
    updateStatus(state);
    viewModel.notifyStateChanged();
  }

  /**
   * The step each use case fills in: set the error, success message and "task added" flag for
   * this use case. The task rows are already in the state when this is called.
   *
   * @param state the state of the Task Manager screen
   */
  protected abstract void updateStatus(AddTaskState state);

  /**
   * Shows an error and leaves the Task List as it was. The same for every use case that can
   * fail.
   *
   * @param errorMessage the explanation of the failure
   */
  protected final void showError(String errorMessage) {
    final AddTaskState state = viewModel.getState();
    state.setError(errorMessage);
    state.setSuccessMessage("");
    state.setTaskAdded(false);
    state.setConfirmPastDueRequested(false);
    viewModel.notifyStateChanged();
  }
}