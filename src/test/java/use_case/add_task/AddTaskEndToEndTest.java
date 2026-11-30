package use_case.add_task;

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
 * End-to-end test for Add Task.
 * Everything is REAL (view, view model, controllers, interactors, presenters, data access objects).
 * The test starts at the View (typing and clicking) and ends at the View (the table and status bar).
 */
class AddTaskEndToEndTest {

    private AddTaskView view;

    @BeforeEach
    void setUp() {
        AddTaskViewModel viewModel = new AddTaskViewModel();
        InMemoryTaskDataAccessObject taskDao = new InMemoryTaskDataAccessObject();
        InMemoryCharacterDataAccessObject characterDao =
                new InMemoryCharacterDataAccessObject(new StudyCharacter(0, new Wardrobe()));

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

    private int rows() {
        JTable table = widget("taskTable");
        return table.getRowCount();
    }

    /** Column 0 = Priority, 1 = Due Date, 2 = Title, 3 = Notes. */
    private String cell(int row, int column) {
        JTable table = widget("taskTable");
        return (String) table.getValueAt(row, column);
    }

    private String status() {
        JLabel statusLabel = widget("statusLabel");
        return statusLabel.getText();
    }

    @Test
    void userAddsATask_rowAndMessageAppear() {
        userAddsTask("Lab report", "2099-03-01", "High");

        assertEquals(1, rows());
        assertEquals("High", cell(0, 0));
        assertEquals("2099-03-01", cell(0, 1));
        assertEquals("Lab report", cell(0, 2));
        assertEquals("Task added.", status());
    }

    @Test
    void userAddsTwoTasks_listIsOrderedByDueDate() {
        userAddsTask("Later", "2099-03-01", "Low");
        userAddsTask("Sooner", "2099-01-01", "Low");

        assertEquals(2, rows());
        assertEquals("Sooner", cell(0, 2));
        assertEquals("Later", cell(1, 2));
    }

    @Test
    void userLeavesTitleEmpty_errorShowsAndNoRowAdded() {
        userAddsTask("", "2099-01-01", "Low");

        assertTrue(status().startsWith("Error:"));
        assertEquals(0, rows());
    }

    @Test
    void userTypesBadDate_errorShows() {
        userAddsTask("Essay", "tomorrow", "Mid");

        assertTrue(status().startsWith("Error:"));
        assertEquals(0, rows());
    }
}