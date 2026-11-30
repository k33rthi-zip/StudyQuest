package use_case.complete_task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import data_access.InMemoryCharacterDataAccessObject;
import data_access.InMemoryTaskDataAccessObject;
import entity.StudyCharacter;
import entity.Wardrobe;
import interface_adapter.add_task.AddTaskController;
import interface_adapter.add_task.AddTaskPresenter;
import interface_adapter.complete_task.CompleteTaskController;
import interface_adapter.complete_task.CompleteTaskPresenter;
import interface_adapter.sort_tasks.SortTasksController;
import interface_adapter.sort_tasks.SortTasksPresenter;
import interface_adapter.task_list.AddTaskViewModel;
import use_case.add_task.AddTaskInteractor;
import use_case.complete_task.CompleteTaskInteractor;
import use_case.sort_tasks.SortTasksInteractor;
import view.AddTaskView;

/**
 * End-to-end test for Complete Task.
 * Everything is REAL (view, view model, controllers, interactors, presenters, data access objects).
 * The test starts at the View (typing and clicking) and ends at the View (the table and status bar).
 */
class CompleteTaskEndToEndTest {

    private AddTaskView view;
    private InMemoryCharacterDataAccessObject characterDao;

    @BeforeEach
    void setUp() {
        AddTaskViewModel viewModel = new AddTaskViewModel();
        InMemoryTaskDataAccessObject taskDao = new InMemoryTaskDataAccessObject();
        characterDao = new InMemoryCharacterDataAccessObject(new StudyCharacter(0, new Wardrobe()));

        view = new AddTaskView(viewModel);
        view.setAddTaskController(new AddTaskController(
                new AddTaskInteractor(taskDao, new AddTaskPresenter(viewModel))));
        view.setCompleteTaskController(new CompleteTaskController(
                new CompleteTaskInteractor(taskDao, characterDao, new CompleteTaskPresenter(viewModel))));
        view.setSortTasksController(new SortTasksController(
                new SortTasksInteractor(taskDao, new SortTasksPresenter(viewModel))));
    }

    // ---- small helpers that act like a user. The view's widgets are private, so we reach them by name. ----

    @SuppressWarnings("unchecked")
    private <T> T widget(String fieldName) {
        try {
            Field field = AddTaskView.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            return (T) field.get(view);
        }
        catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("AddTaskView has no field " + fieldName, ex);
        }
    }

    private void userAddsTask(String title, String due, String priority) {
        JTextField titleField = widget("titleField");
        JTextField dueField = widget("dueField");
        JComboBox<String> priorityBox = widget("priorityBox");
        JButton addButton = widget("addButton");
        titleField.setText(title);
        dueField.setText(due);
        priorityBox.setSelectedItem(priority);
        addButton.doClick();
    }

    private void userSelectsFirstRowAndClicksComplete() {
        JTable table = widget("taskTable");
        table.setRowSelectionInterval(0, 0);
        JButton completeButton = widget("completeButton");
        completeButton.doClick();
    }

    private int rows() {
        JTable table = widget("taskTable");
        return table.getRowCount();
    }

    private String titleOfFirstRow() {
        JTable table = widget("taskTable");
        return (String) table.getValueAt(0, 2);
    }

    private String status() {
        JLabel statusLabel = widget("statusLabel");
        return statusLabel.getText();
    }

    @Test
    void userCompletesATask_rowDisappearsAndCoinsAreShown() {
        userAddsTask("Lab report", "2099-03-01", "High");
        userAddsTask("Quiz prep", "2099-04-01", "Mid");

        userSelectsFirstRowAndClicksComplete();

        assertEquals(1, rows());
        assertEquals("Quiz prep", titleOfFirstRow());
        assertTrue(characterDao.getCoins() > 0);
        assertTrue(status().startsWith("Task completed! +" + characterDao.getCoins() + " coins"));
    }

    @Test
    void userClicksCompleteWithNothingSelected_isAskedToSelectATask() {
        userAddsTask("Lab report", "2099-03-01", "High");
        JButton completeButton = widget("completeButton");

        completeButton.doClick();

        assertEquals("Select a task in the Task List first.", status());
        assertEquals(1, rows());
        assertEquals(0, characterDao.getCoins());
    }

    @Test
    void userCompletesLastTask_listIsEmptyAgain() {
        userAddsTask("Only task", "2099-03-01", "Low");

        userSelectsFirstRowAndClicksComplete();

        assertEquals(0, rows());
    }
}