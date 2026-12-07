package usecase.purchaseavatar;

import static org.junit.jupiter.api.Assertions.*;

import dataaccess.InMemoryPurchaseAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import interfaceadapter.purchaseavatar.PurchaseAvatarController;
import interfaceadapter.purchaseavatar.PurchaseAvatarPresenter;
import interfaceadapter.viewshop.ShopViewModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import view.ShopView;

import javax.swing.*;
import java.awt.Component;
import java.awt.BorderLayout;
import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * End-to-end tests for the Purchase Avatar use case.
 *
 * Tests the complete flow from the user clicking a Purchase
 * button to updating the wardrobe, coin balance, and shop view.
 */
class PurchaseAvatarEndToEndTest {

  private ShopView view;
  private ShopViewModel viewModel;
  private Wardrobe wardrobe;
  private StudyCharacter character;

  @BeforeEach
  void setUp() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      viewModel = new ShopViewModel();
      view = new ShopView(viewModel);

      wardrobe = new Wardrobe();
      character = new StudyCharacter(200, wardrobe);

      User user = new User(
          "student",
          "password",
          character,
          new ArrayList<>());

      InMemoryViewAccountDataAccessObject viewAccountDao =
          new InMemoryViewAccountDataAccessObject(user);

      InMemoryPurchaseAvatarDataAccessObject purchaseAvatarDao =
          new InMemoryPurchaseAvatarDataAccessObject(viewAccountDao);

      PurchaseAvatarPresenter presenter =
          new PurchaseAvatarPresenter(viewModel);

      PurchaseAvatarInteractor interactor =
          new PurchaseAvatarInteractor(purchaseAvatarDao, presenter);

      PurchaseAvatarController controller =
          new PurchaseAvatarController(interactor);

      view.setPurchaseAvatarController(controller);

      // Initialize the view model with the user's wardrobe.
      viewModel.getState().setCurrentAvatar(
          wardrobe.getCurrentAvatar());

      viewModel.getState().setPurchasedAvatars(
          wardrobe.getPurchasedAvatars());

      viewModel.getState().setUnpurchasedAvatars(
          wardrobe.getUnpurchasedAvatars());

      viewModel.getState().setCoins(character.getCoins());

      viewModel.firePropertyChanged();
    });
  }

  // ---- Helpers that simulate user interactions ----

  /**
   * Retrieves a private Swing component from the shop view.
   */
  @SuppressWarnings("unchecked")
  private <T> T widget(String fieldName) {
    try {
      Field field = ShopView.class.getDeclaredField(fieldName);

      field.setAccessible(true);

      return (T) field.get(view);

    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException(
          "ShopView has no field " + fieldName, ex);
    }
  }

  /**
   * Retrieves the action button associated with an avatar.
   */
  private JButton avatarButton(String avatarName) {
    JPanel avatarPanel = widget("avatarPanel");

    for (Component component : avatarPanel.getComponents()) {

      if (component instanceof JPanel) {
        JPanel card = (JPanel) component;

        BorderLayout layout =
            (BorderLayout) card.getLayout();

        JLabel nameLabel = (JLabel)
            layout.getLayoutComponent(BorderLayout.NORTH);

        if (nameLabel != null
            && avatarName.equals(nameLabel.getText())) {

          return (JButton)
              layout.getLayoutComponent(BorderLayout.SOUTH);
        }
      }
    }

    throw new IllegalArgumentException(
        "Avatar card not found: " + avatarName);
  }

  /**
   * Simulates the user clicking an avatar's Purchase button.
   */
  private void userPurchasesAvatar(String avatarName) {
    JButton button = avatarButton(avatarName);

    assertEquals("Purchase", button.getText());
    assertTrue(button.isEnabled());

    button.doClick();
  }

  /**
   * Retrieves the displayed coin balance.
   */
  private String coinBalanceText() {
    JLabel coinLabel = widget("coinLabel");
    return coinLabel.getText();
  }

  /**
   * Retrieves the currently equipped avatar label.
   */
  private String currentAvatarText() {
    JLabel label = widget("currentAvatarLabel");
    return label.getText();
  }

  // ---- End-to-end tests ----

  /**
   * Verifies that unpurchased avatars display a Purchase button.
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
   * Verifies that purchasing an avatar updates its ownership.
   */
  @Test
  void userPurchasesAvatar_ownershipUpdates() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
      assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
    });
  }

  /**
   * Verifies that purchasing an avatar changes its Purchase
   * button to an Equip button.
   */
  @Test
  void userPurchasesAvatar_buttonChangesToEquip() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertEquals("Equip", avatarButton("Otis").getText());
      assertTrue(avatarButton("Otis").isEnabled());
    });
  }

  /**
   * Verifies that purchasing an avatar deducts the correct
   * number of coins from the character and updates the view.
   */
  @Test
  void userPurchasesAvatar_coinBalanceUpdates() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      assertEquals("Coins: 200", coinBalanceText());

      userPurchasesAvatar("Otis");

      assertEquals(100, character.getCoins());
      assertEquals(100, viewModel.getState().getCoins());
      assertEquals("Coins: 100", coinBalanceText());
    });
  }

  /**
   * Verifies that purchasing an avatar moves it from the
   * unpurchased list to the purchased list.
   */
  @Test
  void userPurchasesAvatar_wardrobeListsUpdate() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      int purchasedCount =
          wardrobe.getPurchasedAvatars().size();

      int unpurchasedCount =
          wardrobe.getUnpurchasedAvatars().size();

      userPurchasesAvatar("Otis");

      assertEquals(
          purchasedCount + 1,
          wardrobe.getPurchasedAvatars().size());

      assertEquals(
          unpurchasedCount - 1,
          wardrobe.getUnpurchasedAvatars().size());

      assertEquals(
          purchasedCount + 1,
          viewModel.getState().getPurchasedAvatars().size());

      assertEquals(
          unpurchasedCount - 1,
          viewModel.getState().getUnpurchasedAvatars().size());
    });
  }

  /**
   * Verifies that the user can purchase multiple avatars
   * when sufficient coins are available.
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
   * Verifies that a purchase fails when the user has
   * insufficient coins.
   */
  @Test
  void insufficientCoins_purchaseFails() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");
      userPurchasesAvatar("June");

      assertEquals(0, character.getCoins());

      int purchasedCount =
          wardrobe.getPurchasedAvatars().size();

      int unpurchasedCount =
          wardrobe.getUnpurchasedAvatars().size();

      userPurchasesAvatar("Rocco");

      assertNull(wardrobe.getPurchasedAvatar("Rocco"));
      assertNotNull(wardrobe.getUnpurchasedAvatar("Rocco"));

      assertEquals("Purchase", avatarButton("Rocco").getText());

      assertEquals(
          purchasedCount,
          wardrobe.getPurchasedAvatars().size());

      assertEquals(
          unpurchasedCount,
          wardrobe.getUnpurchasedAvatars().size());

      assertEquals(0, character.getCoins());
      assertEquals("Coins: 0", coinBalanceText());
    });
  }

  /**
   * Verifies that purchasing an avatar does not automatically
   * change the currently equipped avatar.
   */
  @Test
  void purchasingAvatarDoesNotChangeEquippedAvatar() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertNotNull(wardrobe.getPurchasedAvatar("Otis"));

      assertEquals(
          "Viv",
          wardrobe.getCurrentAvatar().getAvatarName());

      assertEquals(
          "Currently equipped: Viv",
          currentAvatarText());

      assertEquals("Equipped", avatarButton("Viv").getText());
      assertFalse(avatarButton("Viv").isEnabled());
    });
  }

  /**
   * Verifies that purchased avatars no longer display
   * a Purchase button.
   */
  @Test
  void purchasedAvatarCannotBePurchasedAgainThroughView()
      throws Exception {

    SwingUtilities.invokeAndWait(() -> {
      userPurchasesAvatar("Otis");

      assertEquals("Equip", avatarButton("Otis").getText());
      assertEquals(100, character.getCoins());

      assertNotNull(wardrobe.getPurchasedAvatar("Otis"));
      assertNull(wardrobe.getUnpurchasedAvatar("Otis"));
    });
  }
}
