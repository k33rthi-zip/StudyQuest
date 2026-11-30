package use_case.add_task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import entity.Task;

class AddTaskInteractorTest {

    /** A simple in-memory stand-in for the data access layer. */
    private static final class FakeTaskDao implements AddTaskUserDataAccessInterface {
        private final List<Task> tasks = new ArrayList<>();

        @Override
        public void saveTask(Task task) {
            tasks.add(task);
        }

        @Override
        public List<Task> getAllTasks() {
            return new ArrayList<>(tasks);
        }
    }

    /** Records which presenter method the interactor called. */
    private static final class RecordingPresenter implements AddTaskOutputBoundary {
        private AddTaskOutputData success;
        private String error;
        private boolean confirmAsked;

        @Override
        public void prepareSuccessView(AddTaskOutputData outputData) {
            success = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            error = errorMessage;
        }

        @Override
        public void prepareConfirmPastDueView() {
            confirmAsked = true;
        }
    }

    private static String inDays(int days) {
        return LocalDate.now().plusDays(days).toString();
    }

    @Test
    void successSavesTaskAndOrdersByDueDateThenPriority() {
        final FakeTaskDao dao = new FakeTaskDao();
        final RecordingPresenter presenter = new RecordingPresenter();
        final AddTaskInteractor interactor = new AddTaskInteractor(dao, presenter);

        interactor.execute(new AddTaskInputData("Later", inDays(5), 3, "", false));
        interactor.execute(new AddTaskInputData("Soon low", inDays(1), 1, "", false));
        interactor.execute(new AddTaskInputData("Soon high", inDays(1), 3, "read ch. 4", false));

        assertEquals(3, dao.getAllTasks().size());
        final List<Task> list = presenter.success.getUpcomingTasks();
        assertEquals("Soon high", list.get(0).getTitle());
        assertEquals("Soon low", list.get(1).getTitle());
        assertEquals("Later", list.get(2).getTitle());
        assertEquals("read ch. 4", list.get(0).getNote());
    }

    @Test
    void emptyTitleFails() {
        final FakeTaskDao dao = new FakeTaskDao();
        final RecordingPresenter presenter = new RecordingPresenter();

        new AddTaskInteractor(dao, presenter).execute(new AddTaskInputData("   ", inDays(1), 2, "", false));

        assertEquals("Please enter a title.", presenter.error);
        assertTrue(dao.getAllTasks().isEmpty());
    }

    @Test
    void badDateFails() {
        final FakeTaskDao dao = new FakeTaskDao();
        final RecordingPresenter presenter = new RecordingPresenter();

        new AddTaskInteractor(dao, presenter).execute(new AddTaskInputData("Essay", "tomorrow", 2, "", false));

        assertEquals("Due date must look like 2026-12-31.", presenter.error);
        assertTrue(dao.getAllTasks().isEmpty());
    }

    @Test
    void pastDueAsksForConfirmationAndDoesNotSave() {
        final FakeTaskDao dao = new FakeTaskDao();
        final RecordingPresenter presenter = new RecordingPresenter();

        new AddTaskInteractor(dao, presenter).execute(new AddTaskInputData("Old", inDays(-3), 2, "", false));

        assertTrue(presenter.confirmAsked);
        assertNull(presenter.success);
        assertTrue(dao.getAllTasks().isEmpty());
    }

    @Test
    void pastDueConfirmedSaves() {
        final FakeTaskDao dao = new FakeTaskDao();
        final RecordingPresenter presenter = new RecordingPresenter();

        new AddTaskInteractor(dao, presenter).execute(new AddTaskInputData("Old", inDays(-3), 2, "", true));

        assertEquals(1, dao.getAllTasks().size());
        assertEquals(1, presenter.success.getUpcomingTasks().size());
    }
}