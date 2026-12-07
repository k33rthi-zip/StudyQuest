package usecase.sorttasks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dataaccess.InMemoryCharacterDataAccessObject;
import dataaccess.InMemoryTaskDataAccessObject;
import entity.StudyCharacter;
import entity.Wardrobe;
import interfaceadapter.addtask.AddTaskController;
import interfaceadapter.addtask.AddTaskPresenter;
import interfaceadapter.completetask.CompleteTaskController;
import interfaceadapter.completetask.CompleteTaskPresenter;
import interfaceadapter.sorttasks.SortTasksController;
import interfaceadapter.sorttasks.SortTasksPresenter;
import interfaceadapter.tasklist.AddTaskViewModel;
import java.lang.reflect.Field;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import usecase.addtask.AddTaskInteractor;
import usecase.completetask.CompleteTaskInteractor;
import view.AddTaskView;

/**
 * End-to-end test for Sort Tasks.
 * Everything is REAL (view, view model, controllers, interactors, presenters,
 * data access objects).
 * The test starts at the View (typing and clicking) and ends at the View
 * (the table and status bar).
 */
class SortTasksEndToEndTest {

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
        new CompleteTaskInteractor(
            taskDao, characterDao, new CompleteTaskPresenter(viewModel))));
    view.setSortTasksController(new SortTasksController(
        new SortTasksInteractor(taskDao, new SortTasksPresenter(viewModel))));
  }

  // ---- small helpers that act like a user.
  // The view's widgets are private, so we reach them by name. ----

  @SuppressWarnings("unchecked")
  private <T> T widget(String fieldName) {
    try {
      Field field = AddTaskView.class.getDeclaredField(fieldName);
      field.setAccessible(true);
      return (T) field.get(view);
    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException("AddTaskView has no field " + fieldName, ex);
    }
  }

  private void userAddsTask(String title, String due, String priority) {
    JTextField titleField = widget("titleField");
    JTextField dueField = widget("dueField");
    JComboBox<String> priorityBox = widget("priorityBox");
    titleField.setText(title);
    dueField.setText(due);
    priorityBox.setSelectedItem(priority);
    JButton addButton = widget("addButton");
    addButton.doClick();
  }

  private void userPicksSort(String option) {
    JComboBox<String> sortBox = widget("sortBox");
    sortBox.setSelectedItem(option);
  }

  private String titleOfRow(int row) {
    JTable table = widget("taskTable");
    return (String) table.getValueAt(row, 2);
  }

  private String status() {
    JLabel statusLabel = widget("statusLabel");
    return statusLabel.getText();
  }

  @BeforeEach
  void addSampleTasks() {
    userAddsTask("Low soon", "2099-01-01", "Low");
    userAddsTask("High late", "2099-03-01", "High");
    userAddsTask("Mid", "2099-02-01", "Mid");
  }

  @Test
  void defaultSortIsDueDate() {
    JComboBox<String> sortBox = widget("sortBox");

    assertEquals(SortTasksController.DUE_DATE, sortBox.getSelectedItem());
    assertEquals("Low soon", titleOfRow(0));
    assertEquals("Mid", titleOfRow(1));
    assertEquals("High late", titleOfRow(2));
  }

  @Test
  void userPicksPriority_highComesFirstAndStatusSaysSo() {
    userPicksSort(SortTasksController.PRIORITY);

    assertEquals("High late", titleOfRow(0));
    assertEquals("Mid", titleOfRow(1));
    assertEquals("Low soon", titleOfRow(2));
    assertEquals("Sorted by Priority.", status());
  }

  @Test
  void userSwitchesBackToDueDate_orderChangesBack() {
    userPicksSort(SortTasksController.PRIORITY);
    userPicksSort(SortTasksController.DUE_DATE);

    assertEquals("Low soon", titleOfRow(0));
    assertEquals("Sorted by Due Date.", status());
  }

  @Test
  void newTaskKeepsTheChosenSort() {
    userPicksSort(SortTasksController.PRIORITY);

    userAddsTask("Top", "2099-05-01", "High");

    // Both are High priority, so the earlier due date comes first.
    assertEquals("High late", titleOfRow(0));
    assertEquals("Top", titleOfRow(1));
    assertEquals("Mid", titleOfRow(2));
    assertEquals("Task added.", status());
  }
}