package use_case.sort_tasks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import data_access.InMemoryTaskDataAccessObject;
import entity.Task;

/**
 * Integration test for the Sort Tasks interactor working with the REAL data access object
 * (InMemoryTaskDataAccessObject). Only the presenter is a test stand-in.
 */
class SortTasksInteractorIntegrationTest {

    /** Records what the interactor told the presenter. */
    private static final class RecordingPresenter implements SortTasksOutputBoundary {
        private SortTasksOutputData success;

        @Override
        public void prepareSuccessView(SortTasksOutputData outputData) {
            success = outputData;
        }
    }

    private static Task task(String id, int priority, int daysFromToday) {
        return new Task(id, "Task " + id, LocalDate.now().plusDays(daysFromToday), priority, "");
    }

    private static InMemoryTaskDataAccessObject sampleTasks() {
        InMemoryTaskDataAccessObject dao = new InMemoryTaskDataAccessObject();
        dao.saveTask(task("a", 1, 1));   // low, due soonest
        dao.saveTask(task("b", 3, 5));   // high, due later
        dao.saveTask(task("c", 3, 2));   // high, due sooner
        dao.saveTask(task("d", 2, 3));   // mid
        return dao;
    }

    private static String ids(SortTasksOutputData data) {
        StringBuilder order = new StringBuilder();
        for (Task task : data.getSortedTasks()) {
            order.append(task.getId());
        }
        return order.toString();
    }

    @Test
    void priorityTest_highFirstThenEarliestDueDate() {
        RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(sampleTasks(), presenter)
                .execute(new SortTasksInputData(SortOption.PRIORITY, true));

        assertEquals("cbda", ids(presenter.success));
    }

    @Test
    void dueDateTest_earliestFirst() {
        RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(sampleTasks(), presenter)
                .execute(new SortTasksInputData(SortOption.DUE_DATE, true));

        assertEquals("acdb", ids(presenter.success));
    }

    @Test
    void completedTasksAreLeftOut() {
        InMemoryTaskDataAccessObject dao = sampleTasks();
        dao.getTaskById("c").markComplete();
        RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(dao, presenter).execute(new SortTasksInputData(SortOption.PRIORITY, true));

        assertEquals("bda", ids(presenter.success));
    }

    @Test
    void emptyStoreTest_returnsEmptyList() {
        RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(new InMemoryTaskDataAccessObject(), presenter)
                .execute(new SortTasksInputData(SortOption.PRIORITY, true));

        assertTrue(presenter.success.getSortedTasks().isEmpty());
    }
}