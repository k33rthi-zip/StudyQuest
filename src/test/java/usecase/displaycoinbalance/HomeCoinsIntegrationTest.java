package usecase.displaycoinbalance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import app.AppBuilder;
import dataaccess.FileUserDataAccessObject;
import dataaccess.InMemoryCharacterDataAccessObject;
import dataaccess.InMemoryTaskDataAccessObject;
import entity.StudyCharacter;
import entity.Task;
import entity.User;
import entity.Wardrobe;
import java.awt.CardLayout;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import usecase.completetask.CompleteTaskInputData;
import usecase.completetask.CompleteTaskInteractor;
import usecase.completetask.CompleteTaskOutputBoundary;
import usecase.completetask.CompleteTaskOutputData;
import usecase.purchaseavatar.PurchaseAvatarInputData;
import usecase.purchaseavatar.PurchaseAvatarInteractor;
import usecase.purchaseavatar.PurchaseAvatarOutputBoundary;
import usecase.purchaseavatar.PurchaseAvatarOutputData;
import view.HomeView;

/**
 * Integration test for the Home page coin balance.
 * The REAL AppBuilder wiring (HomeView plus its "refresh when shown" listener) is used
 * together with the REAL Complete Task and Purchase Avatar interactors and the REAL
 * entities. Only the presenters are test stand-ins, and no file is written because the
 * interactors use in-memory data access over the same User object the Home page reads.
 */
class HomeCoinsIntegrationTest {

  private static final String OTHER_CARD = "other";

  private AppBuilder builder;
  private HomeView homeView;
  private FileUserDataAccessObject appUserDao;
  private JPanel cardPanel;
  private CardLayout cardLayout;

  /** Records what the Complete Task interactor reported. */
  private static final class RecordingCompleteTaskPresenter implements CompleteTaskOutputBoundary {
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

  /** Records what the Purchase Avatar interactor reported. */
  private static final class RecordingPurchasePresenter implements PurchaseAvatarOutputBoundary {
    private PurchaseAvatarOutputData success;
    private String error;

    @Override
    public void prepareSuccessView(PurchaseAvatarOutputData outputData) {
      success = outputData;
    }

    @Override
    public void prepareFailView(String errorMessage) {
      error = errorMessage;
    }
  }

  @BeforeEach
  void setUp() {
    builder = new AppBuilder().addHomeView();
    homeView = (HomeView) read(builder, "homeView");
    appUserDao = (FileUserDataAccessObject) read(builder, "userDataAccessObject");
    cardPanel = (JPanel) read(builder, "cardPanel");
    cardLayout = (CardLayout) read(builder, "cardLayout");

    // A second card lets the test hide Home, so that showing it again is a real "shown" event.
    cardPanel.add(new JPanel(), OTHER_CARD);
  }

  // ---- helpers ----

  private static Object read(Object target, String fieldName) {
    try {
      Field field = target.getClass().getDeclaredField(fieldName);
      field.setAccessible(true);
      return field.get(target);
    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException("No field " + fieldName, ex);
    }
  }

  private static Object readFrom(Object target, Class<?> type, String fieldName) {
    try {
      Field field = type.getDeclaredField(fieldName);
      field.setAccessible(true);
      return field.get(target);
    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException("No field " + fieldName, ex);
    }
  }

  private static User userWithCoins(String name, int coins) {
    return new User(name, "password", new StudyCharacter(coins, new Wardrobe()), new ArrayList<>());
  }

  private static Task task(int priority, int daysFromToday) {
    return new Task("a", "Task a", LocalDate.now().plusDays(daysFromToday), priority, "");
  }

  /** Leaves the Home page and comes back, the way a user does after using another page. */
  private void userLeavesHomeAndComesBack() throws Exception {
    cardLayout.show(cardPanel, OTHER_CARD);
    cardLayout.show(cardPanel, HomeView.VIEW_NAME);
    // The "component shown" event is delivered on the Swing event thread; wait for it.
    SwingUtilities.invokeAndWait(() -> { });
  }

  private String homeCoinText() {
    JLabel label = (JLabel) readFrom(homeView, HomeView.class, "coinLabel");
    return label.getText();
  }

  // ---- tests ----

  @Test
  void showingHome_displaysTheLoggedInUsersCoins() throws Exception {
    appUserDao.setCurrentUser(userWithCoins("student", 250));

    userLeavesHomeAndComesBack();

    assertEquals("Coins: 250", homeCoinText());
  }

  @Test
  void completingATask_homeShowsTheIncreasedBalance() throws Exception {
    User user = userWithCoins("student", 100);
    appUserDao.setCurrentUser(user);
    userLeavesHomeAndComesBack();
    assertEquals("Coins: 100", homeCoinText());

    InMemoryTaskDataAccessObject taskDao = new InMemoryTaskDataAccessObject();
    taskDao.saveTask(task(3, 5));
    RecordingCompleteTaskPresenter presenter = new RecordingCompleteTaskPresenter();
    new CompleteTaskInteractor(
        taskDao, new InMemoryCharacterDataAccessObject(user.getCharacter()), presenter)
        .execute(new CompleteTaskInputData("a"));
    userLeavesHomeAndComesBack();

    assertNull(presenter.error);
    assertTrue(presenter.success.getCoinsEarned() > 0);
    assertEquals("Coins: " + (100 + presenter.success.getCoinsEarned()), homeCoinText());
  }

  @Test
  void purchasingAnAvatar_homeShowsTheReducedBalance() throws Exception {
    User user = userWithCoins("student", 250);
    appUserDao.setCurrentUser(user);
    userLeavesHomeAndComesBack();
    assertEquals("Coins: 250", homeCoinText());

    RecordingPurchasePresenter presenter = new RecordingPurchasePresenter();
    new PurchaseAvatarInteractor(user::getCharacter, presenter)
        .execute(new PurchaseAvatarInputData("Otis"));
    userLeavesHomeAndComesBack();

    assertNull(presenter.error);
    assertEquals("Coins: 150", homeCoinText());
  }

  @Test
  void failedPurchase_homeBalanceIsUnchanged() throws Exception {
    User user = userWithCoins("student", 30);
    appUserDao.setCurrentUser(user);
    userLeavesHomeAndComesBack();

    RecordingPurchasePresenter presenter = new RecordingPurchasePresenter();
    new PurchaseAvatarInteractor(user::getCharacter, presenter)
        .execute(new PurchaseAvatarInputData("Otis"));
    userLeavesHomeAndComesBack();

    assertTrue(presenter.error != null && !presenter.error.isEmpty());
    assertEquals("Coins: 30", homeCoinText());
  }

  @Test
  void severalChangesInARow_homeShowsTheLatestBalance() throws Exception {
    User user = userWithCoins("student", 0);
    appUserDao.setCurrentUser(user);

    user.getCharacter().addCoins(40);
    userLeavesHomeAndComesBack();
    assertEquals("Coins: 40", homeCoinText());

    user.getCharacter().addCoins(60);
    userLeavesHomeAndComesBack();
    assertEquals("Coins: 100", homeCoinText());

    user.getCharacter().spendCoins(70);
    userLeavesHomeAndComesBack();
    assertEquals("Coins: 30", homeCoinText());
  }

  @Test
  void anotherUserLogsIn_homeShowsThatUsersBalance() throws Exception {
    appUserDao.setCurrentUser(userWithCoins("alice", 30));
    userLeavesHomeAndComesBack();
    assertEquals("Coins: 30", homeCoinText());

    appUserDao.setCurrentUser(userWithCoins("bob", 75));
    userLeavesHomeAndComesBack();

    assertEquals("Coins: 75", homeCoinText());
  }

  @Test
  void noUserLoggedIn_showingHomeDoesNotFailAndLeavesTheLabelAlone() throws Exception {
    appUserDao.clearCurrentUser();

    userLeavesHomeAndComesBack();

    assertEquals("Coins: 100", homeCoinText());
  }
}