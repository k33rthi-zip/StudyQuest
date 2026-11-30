package use_case.sort_tasks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import entity.Task;

class SortTasksInteractorTest {

    private static final class FakeDao implements SortTasksUserDataAccessInterface {
        private final List<Task> tasks = new ArrayList<>();

        @Override
        public List<Task> getAllTasks() {
            return new ArrayList<>(tasks);
        }
    }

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

    private static String ids(SortTasksOutputData data) {
        final StringBuilder order = new StringBuilder();
        for (Task task : data.getSortedTasks()) {
            order.append(task.getId());
        }
        return order.toString();
    }

    private static FakeDao sampleTasks() {
        final FakeDao dao = new FakeDao();
        dao.tasks.add(task("a", 1, 1));   // low, due soonest
        dao.tasks.add(task("b", 3, 5));   // high, due later
        dao.tasks.add(task("c", 3, 2));   // high, due sooner
        dao.tasks.add(task("d", 2, 3));   // mid
        return dao;
    }

    @Test
    void priorityPutsHighFirstThenEarliestDueDate() {
        final RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(sampleTasks(), presenter)
                .execute(new SortTasksInputData(SortOption.PRIORITY, true));

        // high: c (day 2) then b (day 5); mid: d; low: a
        assertEquals("cbda", ids(presenter.success));
        assertEquals(SortOption.PRIORITY, presenter.success.getSortOption());
        assertTrue(presenter.success.isAnnounceResult());
    }

    @Test
    void dueDateIgnoresPriority() {
        final RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(sampleTasks(), presenter)
                .execute(new SortTasksInputData(SortOption.DUE_DATE, false));

        // days 1, 2, 3, 5 regardless of priority
        assertEquals("acdb", ids(presenter.success));
        assertFalse(presenter.success.isAnnounceResult());
    }

    @Test
    void sameDueDateAndPriorityAreOrderedByTitle() {
        final FakeDao dao = new FakeDao();
        dao.tasks.add(task("z", 2, 1));
        dao.tasks.add(task("m", 2, 1));
        final RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(dao, presenter).execute(new SortTasksInputData(SortOption.PRIORITY, true));

        assertEquals("mz", ids(presenter.success));
    }

    @Test
    void completedTasksAreLeftOut() {
        final FakeDao dao = sampleTasks();
        dao.tasks.get(0).markComplete();
        final RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(dao, presenter).execute(new SortTasksInputData(SortOption.DUE_DATE, true));

        assertEquals("cdb", ids(presenter.success));
    }

    @Test
    void noTasksGivesAnEmptyList() {
        final RecordingPresenter presenter = new RecordingPresenter();

        new SortTasksInteractor(new FakeDao(), presenter)
                .execute(new SortTasksInputData(SortOption.PRIORITY, true));

        assertTrue(presenter.success.getSortedTasks().isEmpty());
    }
}