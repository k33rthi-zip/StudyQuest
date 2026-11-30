package interface_adapter.add_task;

import interface_adapter.task_list.AddTaskState;
import interface_adapter.task_list.AddTaskViewModel;
import interface_adapter.task_list.TaskListPresenter;
import use_case.add_task.AddTaskOutputBoundary;
import use_case.add_task.AddTaskOutputData;

/**
 * The Presenter for the Add Task Use Case. The shared steps live in {@link TaskListPresenter}.
 */
public class AddTaskPresenter extends TaskListPresenter implements AddTaskOutputBoundary {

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