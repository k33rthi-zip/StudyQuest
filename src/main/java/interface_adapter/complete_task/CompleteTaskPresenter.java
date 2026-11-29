package interface_adapter.complete_task;

import interface_adapter.task_list.AddTaskState;
import interface_adapter.task_list.AddTaskViewModel;
import interface_adapter.task_list.TaskListPresenter;
import use_case.complete_task.CompleteTaskOutputBoundary;
import use_case.complete_task.CompleteTaskOutputData;

/**
 * The Presenter for the Complete Task Use Case. It updates the Task Manager screen's view model,
 * which is shared with the Add Task use case. The shared steps live in {@link TaskListPresenter}.
 */
public class CompleteTaskPresenter extends TaskListPresenter implements CompleteTaskOutputBoundary {

    private String message = "";

    public CompleteTaskPresenter(AddTaskViewModel viewModel) {
        super(viewModel);
    }

    @Override
    public void prepareSuccessView(CompleteTaskOutputData outputData) {
        message = buildMessage(outputData);
        showTaskList(outputData.getUpcomingTasks());
    }

    @Override
    protected void updateStatus(AddTaskState state) {
        state.setError("");
        state.setSuccessMessage(message);
        state.setTaskAdded(false);
    }

    @Override
    public void prepareFailView(String errorMessage) {
        showError(errorMessage);
    }

    private static String buildMessage(CompleteTaskOutputData data) {
        final int daysEarly = data.getDaysEarly();
        final String timing;
        if (daysEarly > 0) {
            timing = daysEarly + (daysEarly == 1 ? " day early" : " days early");
        }
        else if (daysEarly == 0) {
            timing = "on time";
        }
        else {
            timing = "late, reduced reward";
        }
        return "Task completed! +" + data.getCoinsEarned() + " coins (" + timing + "). "
                + "Total: " + data.getTotalCoins() + " coins.";
    }
}