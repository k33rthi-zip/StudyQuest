package interfaceadapter.addtask;

import interfaceadapter.tasklist.AddTaskState;
import interfaceadapter.tasklist.AddTaskViewModel;
import interfaceadapter.tasklist.TaskListPresenter;
import usecase.addtask.AddTaskOutputBoundary;
import usecase.addtask.AddTaskOutputData;

/**
 * The Presenter for the Add Task Use Case. The shared steps live in {@link TaskListPresenter}.
 */
public class AddTaskPresenter extends TaskListPresenter implements AddTaskOutputBoundary {

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Task Manager screen
   */
  public AddTaskPresenter(AddTaskViewModel viewModel) {
    super(viewModel);
  }

  @Override
  public void prepareSuccessView(AddTaskOutputData outputData) {
    showTaskList(outputData.getUpcomingTasks());
  }

  @Override
  protected void updateStatus(AddTaskState state) {
    state.setError("");
    state.setSuccessMessage("Task added.");
    state.setTaskAdded(true);
  }

  @Override
  public void prepareFailView(String errorMessage) {
    showError(errorMessage);
  }

  @Override
  public void prepareConfirmPastDueView() {
    final AddTaskState state = viewModel.getState();
    state.setError("");
    state.setSuccessMessage("");
    state.setTaskAdded(false);
    state.setConfirmPastDueRequested(true);
    viewModel.notifyStateChanged();
  }
}