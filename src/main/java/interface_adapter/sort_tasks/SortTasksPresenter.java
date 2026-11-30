package interface_adapter.sort_tasks;

import interface_adapter.task_list.AddTaskState;
import interface_adapter.task_list.AddTaskViewModel;
import interface_adapter.task_list.TaskListPresenter;
import use_case.sort_tasks.SortOption;
import use_case.sort_tasks.SortTasksOutputBoundary;
import use_case.sort_tasks.SortTasksOutputData;

/**
 * The Presenter for the Sort Tasks Use Case. It updates the Task Manager screen's view model,
 * which is shared with the Add Task and Complete Task use cases. The shared steps live in
 * {@link TaskListPresenter}.
 */
public class SortTasksPresenter extends TaskListPresenter implements SortTasksOutputBoundary {

    private boolean announceResult;
    private SortOption sortOption = SortOption.DUE_DATE;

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
            }
            else {
                state.setSuccessMessage("Sorted by " + label(sortOption) + ".");
            }
        }
    }

    private static String label(SortOption option) {
        return option == SortOption.PRIORITY ? "Priority" : "Due Date";
    }
}