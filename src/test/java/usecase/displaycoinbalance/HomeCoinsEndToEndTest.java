package usecase.displaycoinbalance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import app.AppBuilder;
import dataaccess.FileUserDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import java.awt.BorderLayout;
import java.awt.Component;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.AddTaskView;
import view.HomeView;
import view.ShopView;

/**
 * End-to-end test for the Home page coin balance.
 * Everything is REAL: the AppBuilder wiring, the views, view models, controllers,
 * interactors, presenters and the user data access object. The test starts at the Home page
 * (clicking buttons), uses another page to change the balance, comes back Home and checks
 * the number in the Home title bar.
 *
 * <p>Completing a task saves the user to data/users.json, which is the path AppBuilder
 * uses. That file is backed up before each test and restored afterwards, so running these
 * tests never changes real user data.
 */
class HomeCoinsEndToEndTest {

  private static final Path USERS_FILE = Path.of("data", "users.json");

  private HomeView homeView;
  private AddTaskView addTaskView;
  private ShopView shopView;
  private User user;
  private byte[] usersFileBackup;
  private boolean usersFileExisted;
  private boolean dataDirExisted;

  @BeforeEach
  void setUp() throws IOException {
    dataDirExisted = Files.exists(USERS_FILE.toAbsolutePath().getParent());
    usersFileExisted = Files.exists(USERS_FILE);
    usersFileBackup = usersFileExisted ? Files.readAllBytes(USERS_FILE) : null;

    // Same wiring as Main, minus the login/signup/profile/study-mode pages and the window.
    AppBuilder builder = new AppBuilder()
        .addHomeView()
        .addAddTaskView()
        .addAddTaskUseCase()
        .addCompleteTaskUseCase()
        .addSortTasksUseCase()
        .addShopView()
        .addEquipAvatarUseCase()
        .addPurchaseAvatarUseCase();

    homeView = (HomeView) read(builder, "homeView");
    addTaskView = (AddTaskView) read(builder, "addTaskView");
    shopView = (ShopView) read(builder, "shopView");

    // The user "logs in": same effect as the login use case setting the current user.
    user = new User("e2e_coin_user", "password",
        new StudyCharacter(200, new Wardrobe()), new ArrayList<>());
    FileUserDataAccessObject userDao =
        (FileUserDataAccessObject) read(builder, "userDataAccessObject");
    userDao.setCurrentUser(user);
  }

  @AfterEach
  void restoreUsersFile() throws IOException {
    if (usersFileExisted) {
      Files.write(USERS_FILE, usersFileBackup);
    } else {
      Files.deleteIfExists(USERS_FILE);
      if (!dataDirExisted) {
        Files.deleteIfExists(USERS_FILE.toAbsolutePath().getParent());
      }
    }
  }

  // ---- helpers that act like a user ----

  private static Object read(Object target, String fieldName) {
    return readFrom(target, target.getClass(), fieldName);
  }

  private static Object readFrom(Object target, Class<?> type, String fieldName) {
    try {
      Field field = type.getDeclaredField(fieldName);
      field.setAccessible(true);
      return field.get(target);
    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException(type.getSimpleName() + " has no field " + fieldName, ex);
    }
  }

  private void click(Object view, Class<?> viewType, String buttonField) {
    ((JButton) readFrom(view, viewType, buttonField)).doClick();
  }

  /** Waits for events that Swing delivers later on the event thread (like "component shown"). */
  private void waitForSwing() throws Exception {
    SwingUtilities.invokeAndWait(() -> { });
  }

  private String homeCoinText() throws Exception {
    waitForSwing();
    return ((JLabel) readFrom(homeView, HomeView.class, "coinLabel")).getText();
  }

  private void userAddsTask(String title, String due, String priority) {
    ((JTextField) readFrom(addTaskView, AddTaskView.class, "titleField")).setText(title);
    ((JTextField) readFrom(addTaskView, AddTaskView.class, "dueField")).setText(due);
    @SuppressWarnings("unchecked")
    JComboBox<String> priorityBox =
        (JComboBox<String>) readFrom(addTaskView, AddTaskView.class, "priorityBox");
    priorityBox.setSelectedItem(priority);
    click(addTaskView, AddTaskView.class, "addButton");
  }

  private void userCompletesFirstTask() {
    JTable table = (JTable) readFrom(addTaskView, AddTaskView.class, "taskTable");
    table.setRowSelectionInterval(0, 0);
    click(addTaskView, AddTaskView.class, "completeButton");
  }

  private JButton avatarButton(String avatarName) {
    JPanel avatarPanel = (JPanel) readFrom(shopView, ShopView.class, "avatarPanel");
    for (Component component : avatarPanel.getComponents()) {
      if (component instanceof JPanel) {
        BorderLayout layout = (BorderLayout) ((JPanel) component).getLayout();
        JLabel nameLabel = (JLabel) layout.getLayoutComponent(BorderLayout.NORTH);
        if (nameLabel != null && avatarName.equals(nameLabel.getText())) {
          return (JButton) layout.getLayoutComponent(BorderLayout.SOUTH);
        }
      }
    }
    throw new IllegalArgumentException("Avatar card not found: " + avatarName);
  }

  // ---- tests ----

  @Test
  void userCompletesATask_homeTitleBarShowsTheNewBalance() throws Exception {
    click(homeView, HomeView.class, "taskManagerButton");
    userAddsTask("Lab report", "2099-03-01", "High");
    userCompletesFirstTask();
    int coinsNow = user.getCharacter().getCoins();
    assertTrue(coinsNow > 200, "completing a task should earn coins");

    click(addTaskView, AddTaskView.class, "backButton");

    assertEquals("Coins: " + coinsNow, homeCoinText());
  }

  @Test
  void userBuysAnAvatar_homeTitleBarShowsTheReducedBalance() throws Exception {
    click(homeView, HomeView.class, "shopButton");
    JButton purchase = avatarButton("Otis");
    assertEquals("Purchase", purchase.getText());
    purchase.doClick();

    click(shopView, ShopView.class, "homeButton");

    assertEquals("Coins: 100", homeCoinText());
  }

  @Test
  void userEarnsThenSpends_homeTitleBarFollowsEveryChange() throws Exception {
    // Earn: complete a task.
    click(homeView, HomeView.class, "taskManagerButton");
    userAddsTask("Quiz prep", "2099-04-01", "Mid");
    userCompletesFirstTask();
    int afterTask = user.getCharacter().getCoins();
    click(addTaskView, AddTaskView.class, "backButton");
    assertEquals("Coins: " + afterTask, homeCoinText());

    // Spend: buy an avatar.
    click(homeView, HomeView.class, "shopButton");
    avatarButton("Otis").doClick();
    click(shopView, ShopView.class, "homeButton");

    assertEquals("Coins: " + (afterTask - 100), homeCoinText());
  }

  @Test
  void userVisitsAPageWithoutChangingCoins_homeBalanceStaysTheSame() throws Exception {
    click(homeView, HomeView.class, "shopButton");
    click(shopView, ShopView.class, "homeButton");

    assertEquals("Coins: 200", homeCoinText());
  }
}