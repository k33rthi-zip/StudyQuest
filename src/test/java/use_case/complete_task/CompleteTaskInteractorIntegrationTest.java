package use_case.complete_task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import data_access.InMemoryCharacterDataAccessObject;
import data_access.InMemoryTaskDataAccessObject;
import entity.StudyCharacter;
import entity.Task;
import entity.Wardrobe;

/**
 * Integration test for the Complete Task interactor working with the REAL data access objects
 * (InMemoryTaskDataAccessObject and InMemoryCharacterDataAccessObject). Only the presenter is a test stand-in.
 */
class CompleteTaskInteractorIntegrationTest {

    /** Records what the interactor told the presenter. */
    private static final class RecordingPresenter implements CompleteTaskOutputBoundary {
        private CompleteTaskOutputData success;
        private String error;

        @Override
        public void prepareSuccessView(CompleteTaskOutputData outputData) {
            success = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            error = errorMessage;
        }
    }

    private static Task task(int priority, int daysFromToday) {
        return new Task("a", "Task a", LocalDate.now().plusDays(daysFromToday), priority, "");
    }

    @Test
    void successTest_taskIsCompletedAndCoinsAreStored() {
        InMemoryTaskDataAccessObject taskDao = new InMemoryTaskDataAccessObject();
        InMemoryCharacterDataAccessObject characterDao =
                new InMemoryCharacterDataAccessObject(new StudyCharacter(0, new Wardrobe()));
        taskDao.saveTask(task(3, 5));
        RecordingPresenter presenter = new RecordingPresenter();
        CompleteTaskInputBoundary interactor = new CompleteTaskInteractor(taskDao, characterDao, presenter);

        interactor.execute(new CompleteTaskInputData("a"));

        assertNull(presenter.error);
        assertTrue(taskDao.getTaskById("a").isCompleted());
        assertTrue(characterDao.getCoins() > 0);
        assertEquals(characterDao.getCoins(), presenter.success.getTotalCoins());
        assertEquals(characterDao.getCoins(), presenter.success.getCoinsEarned());
        assertTrue(presenter.success.getUpcomingTasks().isEmpty());
    }

    @Test
    void successTest_coinsAddToTheExistingBalance() {
        InMemoryTaskDataAccessObject taskDao = new InMemoryTaskDataAccessObject();
        InMemoryCharacterDataAccessObject characterDao =
                new InMemoryCharacterDataAccessObject(new StudyCharacter(100, new Wardrobe()));
        taskDao.saveTask(task(2, 0));
        RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(taskDao, characterDao, presenter).execute(new CompleteTaskInputData("a"));

        assertEquals(100 + presenter.success.getCoinsEarned(), characterDao.getCoins());
    }

    @Test
    void failureUnknownTaskTest_noCoinsAwarded() {
        InMemoryTaskDataAccessObject taskDao = new InMemoryTaskDataAccessObject();
        InMemoryCharacterDataAccessObject characterDao =
                new InMemoryCharacterDataAccessObject(new StudyCharacter(0, new Wardrobe()));
        RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(taskDao, characterDao, presenter).execute(new CompleteTaskInputData("nope"));

        assertEquals("That task no longer exists.", presenter.error);
        assertEquals(0, characterDao.getCoins());
    }

    @Test
    void failureAlreadyCompleteTest_coinsNotAwardedTwice() {
        InMemoryTaskDataAccessObject taskDao = new InMemoryTaskDataAccessObject();
        InMemoryCharacterDataAccessObject characterDao =
                new InMemoryCharacterDataAccessObject(new StudyCharacter(0, new Wardrobe()));
        taskDao.saveTask(task(3, 5));
        RecordingPresenter presenter = new RecordingPresenter();
        CompleteTaskInputBoundary interactor = new CompleteTaskInteractor(taskDao, characterDao, presenter);

        interactor.execute(new CompleteTaskInputData("a"));
        int coinsAfterFirst = characterDao.getCoins();
        interactor.execute(new CompleteTaskInputData("a"));

        assertEquals("That task is already complete.", presenter.error);
        assertEquals(coinsAfterFirst, characterDao.getCoins());
    }
}