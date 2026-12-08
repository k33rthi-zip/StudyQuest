package usecase.purchaseavatar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dataaccess.InMemoryPurchaseAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import interfaceadapter.purchaseavatar.PurchaseAvatarController;
import interfaceadapter.purchaseavatar.PurchaseAvatarPresenter;
import interfaceadapter.viewshop.ShopViewModel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.lang.reflect.Field;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.ShopView;

/**
 * End-to-end tests for the Purchase Avatar use case.
 *
 * <p>Tests the complete flow from the user clicking a Purchase button
 * to updating the wardrobe, coin balance, and shop view.
 */
class PurchaseAvatarEndToEndTest {

  private ShopView view;
  private ShopViewModel viewModel;
  private Wardrobe wardrobe;
  private StudyCharacter character;

  /**
   * Initializes the entities, data access objects, interactor,
   * presenter, controller, and view before each test.
   *
   * @throws Exception if initialization on the event dispatch thread fails
   */
  @BeforeEach
  void setUp() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      viewModel = new ShopViewModel();
      view = new ShopView(viewModel);

      wardrobe = new Wardrobe();
      character = new StudyCharacter(200, wardrobe);

      User user = new User("student", "password", character, new ArrayList<>());

      InMemoryViewAccountDataAccessObject viewAccountDao =
          new InMemoryViewAccountDataAccessObject(user);

      InMemoryPurchaseAvatarDataAccessObject purchaseAvatarDao =
          new InMemoryPurchaseAvatarDataAccessObject(viewAccountDao);

      PurchaseAvatarPresenter presenter = new PurchaseAvatarPresenter(viewModel);

      PurchaseAvatarInteractor interactor =
          new PurchaseAvatarInteractor(purchaseAvatarDao, presenter);

      PurchaseAvatarController controller = new PurchaseAvatarController(interactor);

      view.setPurchaseAvatarController(controller);

      // Initialize the view model with the user's wardrobe.
      viewModel.getState().setCurrentAvatar(wardrobe.getCurrentAvatar());
      viewModel.getState().setPurchasedAvatars(wardrobe.getPurchasedAvatars());
      viewModel.getState().setUnpurchasedAvatars(wardrobe.getUnpurchasedAvatars());
      viewModel.getState().setCoins(character.getCoins());

      viewModel.firePropertyChanged();
    });
  }

  /**
   * Retrieves a private Swing component from the shop view using reflection.
   *
   * @param <T> the expected type of the component
   * @param fieldName the name of the field to retrieve
   * @return the requested Swing component
   * @throws IllegalStateException if the field cannot be accessed
   */
  @SuppressWarnings("unchecked")
  private <T> T widget(String fieldName) {
    try {
      Field field = ShopView.class.getDeclaredField(fieldName);
      field.setAccessible(true);
      return (T) field.get(view);
    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException("ShopView has no field " + fieldName, ex);
    }
  }

  /**
   * Retrieves the action button associated with the specified avatar.
   *
   * @param avatarName the name of the avatar
   * @return the action button associated with the avatar
   * @throws IllegalArgumentException if the avatar card cannot be found
   */
  private JButton avatarButton(String avatarName) {
    JPanel avatarPanel = widget("avatarPanel");

    for (Component component : avatarPanel.getComponents()) {
      if (component instanceof JPanel) {
        JPanel card = (JPanel) component;
        BorderLayout layout = (BorderLayout) card.getLayout();

        JLabel nameLabel = (JLabel) layout.getLayoutComponent(BorderLayout.NORTH);

        if (nameLabel != null && avatarName.equals(nameLabel.getText())) {
          return (JButton) layout.getLayoutComponent(BorderLayout.SOUTH);
        }
      }
    }

    throw new IllegalArgumentException("Avatar card not found: " + avatarName);
  }

  /**
   * Simulates the user clicking an avatar's Purchase button.
   *
   * @param avatarName the name of the avatar to purchase
   */
  private void userPurchasesAvatar(String avatarName) {
    JButton button = avatarButton(avatarName);

    assertEquals("Purchase", button.getText());
    assertTrue(button.isEnabled());

    button.doClick();
  }

  /**
   * Retrieves the displayed coin balance.
   *
   * @return the coin balance label text
   */
  private String coinBalanceText() {
    JLabel coinLabel = widget("coinLabel");
    return coinLabel.getText();
  }

  /**
   * Retrieves the text displaying the currently equipped avatar.
   *
   * @return the currently equipped avatar label text
   */
  private String currentAvatarText() {
    JLabel label = widget("currentAvatarLabel");
    return label.getText();
  }

  /**
   * Verifies that unpurchased avatars display an enabled Purchase button.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void unpurchasedAvatarDisplaysPurchaseButton() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      assertEquals("Purchase", avatarButton("Otis").getText());
      assertTrue(avatarButton("Otis").isEnabled());

      assertNull(wardrobe.getPurchasedAvatar("Otis"));
      assertNotNull(wardrobe.getUnpurchasedAvatar("Otis"));
    });
  }

  /**
   * Verifies that purchasing an avatar updates its ownership in the wardrobe.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userPurchasesAvatarOwnershipUpdates() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
      assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
    });
  }

  /**
   * Verifies that purchasing an avatar changes its Purchase button
   * to an enabled Equip button.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userPurchasesAvatarButtonChangesToEquip() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertEquals("Equip", avatarButton("Otis").getText());
      assertTrue(avatarButton("Otis").isEnabled());
    });
  }

  /**
   * Verifies that purchasing an avatar deducts the correct number of coins
   * from the character and updates the view model and shop view.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userPurchasesAvatarCoinBalanceUpdates() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      assertEquals("Coins: 200", coinBalanceText());

      userPurchasesAvatar("Otis");

      assertEquals(100, character.getCoins());
      assertEquals(100, viewModel.getState().getCoins());
      assertEquals("Coins: 100", coinBalanceText());
    });
  }

  /**
   * Verifies that purchasing an avatar moves it from the unpurchased list
   * to the purchased list in both the wardrobe and view model.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userPurchasesAvatarWardrobeListsUpdate() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      int purchasedCount = wardrobe.getPurchasedAvatars().size();
      int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

      userPurchasesAvatar("Otis");

      assertEquals(purchasedCount + 1, wardrobe.getPurchasedAvatars().size());
      assertEquals(unpurchasedCount - 1, wardrobe.getUnpurchasedAvatars().size());

      assertEquals(
          purchasedCount + 1, viewModel.getState().getPurchasedAvatars().size());

      assertEquals(
          unpurchasedCount - 1, viewModel.getState().getUnpurchasedAvatars().size());
    });
  }

  /**
   * Verifies that the user can purchase multiple avatars when sufficient
   * coins are available.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userPurchasesMultipleAvatars() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");
      userPurchasesAvatar("June");

      assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
      assertNotNull(wardrobe.getPurchasedAvatar("June"));

      assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
      assertNull(wardrobe.getUnpurchasedAvatar("June"));

      assertEquals("Equip", avatarButton("Otis").getText());
      assertEquals("Equip", avatarButton("June").getText());

      assertEquals(0, character.getCoins());
      assertEquals("Coins: 0", coinBalanceText());
    });
  }

  /**
   * Verifies that a purchase fails when the user has insufficient coins
   * and that the wardrobe and coin balance remain unchanged.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void insufficientCoinsPurchaseFails() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");
      userPurchasesAvatar("June");

      assertEquals(0, character.getCoins());

      int purchasedCount = wardrobe.getPurchasedAvatars().size();
      int unpurchasedCount = wardrobe.getUnpurchasedAvatars().size();

      userPurchasesAvatar("Rocco");

      assertNull(wardrobe.getPurchasedAvatar("Rocco"));
      assertNotNull(wardrobe.getUnpurchasedAvatar("Rocco"));

      assertEquals("Purchase", avatarButton("Rocco").getText());

      assertEquals(purchasedCount, wardrobe.getPurchasedAvatars().size());
      assertEquals(unpurchasedCount, wardrobe.getUnpurchasedAvatars().size());

      assertEquals(0, character.getCoins());
      assertEquals("Coins: 0", coinBalanceText());
    });
  }

  /**
   * Verifies that purchasing an avatar does not automatically change
   * the currently equipped avatar.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void purchasingAvatarDoesNotChangeEquippedAvatar() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertNotNull(wardrobe.getPurchasedAvatar("Otis"));

      assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
      assertEquals("Currently equipped: Viv", currentAvatarText());

      assertEquals("Equipped", avatarButton("Viv").getText());
      assertFalse(avatarButton("Viv").isEnabled());
    });
  }

  /**
   * Verifies that purchased avatars no longer display a Purchase button,
   * preventing duplicate purchases through the shop view.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void purchasedAvatarCannotBePurchasedAgainThroughView() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertEquals("Equip", avatarButton("Otis").getText());
      assertEquals(100, character.getCoins());

      assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
      assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
    });
  }
}
