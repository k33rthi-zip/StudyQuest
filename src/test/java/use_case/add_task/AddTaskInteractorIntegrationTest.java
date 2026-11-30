package use_case.add_task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import data_access.InMemoryTaskDataAccessObject;

/**
 * Integration test for the Add Task interactor working with the REAL data access object
 * (InMemoryTaskDataAccessObject). Only the presenter is a test stand-in.
 */
class AddTaskInteractorIntegrationTest {

    /** Records what the interactor told the presenter. */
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

    @Test
    void successTest_taskIsSavedInTheRealDao() {
        InMemoryTaskDataAccessObject dao = new InMemoryTaskDataAccessObject();
        RecordingPresenter presenter = new RecordingPresenter();
        AddTaskInputBoundary interactor = new AddTaskInteractor(dao, presenter);

        interactor.execute(new AddTaskInputData("Essay", "2099-01-10", 3, "draft intro", false));

        assertNull(presenter.error);
        assertEquals(1, dao.getAllTasks().size());
        assertEquals("Essay", dao.getAllTasks().get(0).getTitle());
        assertEquals("draft intro", dao.getAllTasks().get(0).getNote());
        assertEquals(1, presenter.success.getUpcomingTasks().size());
    }

    @Test
    void successTest_upcomingListIsOrderedByDueDate() {
        InMemoryTaskDataAccessObject dao = new InMemoryTaskDataAccessObject();
        RecordingPresenter presenter = new RecordingPresenter();
        AddTaskInputBoundary interactor = new AddTaskInteractor(dao, presenter);

        interactor.execute(new AddTaskInputData("Later", "2099-03-01", 1, "", false));
        interactor.execute(new AddTaskInputData("Sooner", "2099-01-01", 1, "", false));

        assertEquals("Sooner", presenter.success.getUpcomingTasks().get(0).getTitle());
        assertEquals("Later", presenter.success.getUpcomingTasks().get(1).getTitle());
    }

    @Test
    void failureEmptyTitleTest_nothingIsSaved() {
        InMemoryTaskDataAccessObject dao = new InMemoryTaskDataAccessObject();
        RecordingPresenter presenter = new RecordingPresenter();
        AddTaskInputBoundary interactor = new AddTaskInteractor(dao, presenter);

        interactor.execute(new AddTaskInputData("  ", "2099-01-10", 2, "", false));

        assertEquals("Please enter a title.", presenter.error);
        assertTrue(dao.getAllTasks().isEmpty());
    }

    @Test
    void failureBadDateTest_nothingIsSaved() {
        InMemoryTaskDataAccessObject dao = new InMemoryTaskDataAccessObject();
        RecordingPresenter presenter = new RecordingPresenter();
        AddTaskInputBoundary interactor = new AddTaskInteractor(dao, presenter);

        interactor.execute(new AddTaskInputData("Essay", "2026-13-45", 2, "", false));

        assertEquals("Due date must look like 2026-12-31.", presenter.error);
        assertTrue(dao.getAllTasks().isEmpty());
    }

    @Test
    void pastDueTest_confirmationAsked_thenSavedWhenConfirmed() {
        InMemoryTaskDataAccessObject dao = new InMemoryTaskDataAccessObject();
        RecordingPresenter presenter = new RecordingPresenter();
        AddTaskInputBoundary interactor = new AddTaskInteractor(dao, presenter);

        interactor.execute(new AddTaskInputData("Old", "2000-01-01", 1, "", false));
        assertTrue(presenter.confirmAsked);
        assertTrue(dao.getAllTasks().isEmpty());

        interactor.execute(new AddTaskInputData("Old", "2000-01-01", 1, "", true));
        assertEquals(1, dao.getAllTasks().size());
    }
}