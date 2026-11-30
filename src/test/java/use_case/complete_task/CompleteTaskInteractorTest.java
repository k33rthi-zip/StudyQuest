package use_case.complete_task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import entity.Task;

class CompleteTaskInteractorTest {

    /** A simple in-memory stand-in for the data access layer. */
    private static final class FakeDao
            implements CompleteTaskUserDataAccessInterface, CompleteTaskCharacterDataAccessInterface {
        private final List<Task> tasks = new ArrayList<>();
        private int coins;

        @Override
        public Task getTaskById(String taskId) {
            for (Task task : tasks) {
                if (task.getId().equals(taskId)) {
                    return task;
                }
            }
            return null;
        }

        @Override
        public void updateTask(Task task) {
            // held by reference
        }

        @Override
        public List<Task> getAllTasks() {
            return new ArrayList<>(tasks);
        }

        @Override
        public void addCoins(int amount) {
            coins += amount;
        }

        @Override
        public int getCoins() {
            return coins;
        }
    }

    /** Records which presenter method the interactor called. */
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

    private static Task task(String id, int priority, int daysFromToday) {
        return new Task(id, "Task " + id, LocalDate.now().plusDays(daysFromToday), priority, "");
    }

    @Test
    void earlyHighPriorityEarnsBaseAndBonus() {
        final FakeDao dao = new FakeDao();
        dao.tasks.add(task("a", 3, 4));
        dao.tasks.add(task("b", 1, 10));
        final RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(dao, dao, presenter).execute(new CompleteTaskInputData("a"));

        // base 15 + 4 days early * priority 3 = 27
        assertEquals(27, presenter.success.getCoinsEarned());
        assertEquals(27, presenter.success.getTotalCoins());
        assertEquals(4, presenter.success.getDaysEarly());
        assertEquals(27, dao.getCoins());
        assertTrue(dao.tasks.get(0).isCompleted());
        assertEquals(1, presenter.success.getUpcomingTasks().size());
        assertEquals("b", presenter.success.getUpcomingTasks().get(0).getId());
    }

    @Test
    void earlyBonusIsCappedAtSevenDays() {
        final FakeDao dao = new FakeDao();
        dao.tasks.add(task("a", 2, 30));
        final RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(dao, dao, presenter).execute(new CompleteTaskInputData("a"));

        // base 10 + 7 days * priority 2 = 24
        assertEquals(24, presenter.success.getCoinsEarned());
    }

    @Test
    void onTimeEarnsBaseOnly() {
        final FakeDao dao = new FakeDao();
        dao.tasks.add(task("a", 1, 0));
        final RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(dao, dao, presenter).execute(new CompleteTaskInputData("a"));

        assertEquals(5, presenter.success.getCoinsEarned());
        assertEquals(0, presenter.success.getDaysEarly());
    }

    @Test
    void overdueEarnsHalfBase() {
        final FakeDao dao = new FakeDao();
        dao.tasks.add(task("a", 3, -3));
        final RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(dao, dao, presenter).execute(new CompleteTaskInputData("a"));

        // half of base 15, rounded down = 7
        assertEquals(7, presenter.success.getCoinsEarned());
        assertEquals(-3, presenter.success.getDaysEarly());
    }

    @Test
    void alreadyCompleteFailsAndAwardsNothing() {
        final FakeDao dao = new FakeDao();
        final Task done = task("a", 2, 2);
        done.markComplete();
        dao.tasks.add(done);
        final RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(dao, dao, presenter).execute(new CompleteTaskInputData("a"));

        assertEquals("That task is already complete.", presenter.error);
        assertNull(presenter.success);
        assertEquals(0, dao.getCoins());
    }

    @Test
    void unknownTaskFails() {
        final FakeDao dao = new FakeDao();
        final RecordingPresenter presenter = new RecordingPresenter();

        new CompleteTaskInteractor(dao, dao, presenter).execute(new CompleteTaskInputData("nope"));

        assertEquals("That task no longer exists.", presenter.error);
        assertEquals(0, dao.getCoins());
    }
}