package usecase.equipavatar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dataaccess.InMemoryEquipAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import interfaceadapter.equipavatar.EquipAvatarController;
import interfaceadapter.equipavatar.EquipAvatarPresenter;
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
 * End-to-end tests for the Equip Avatar use case.
 *
 * <p>Tests the complete flow from the user clicking an Equip button
 * to the view and entity updating.
 */
class EquipAvatarEndToEndTest {

  private ShopView view;
  private ShopViewModel viewModel;
  private Wardrobe wardrobe;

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

      User user = new User(
          "student",
          "password",
          new StudyCharacter(100, wardrobe),
          new ArrayList<>());

      InMemoryViewAccountDataAccessObject viewAccountDao =
          new InMemoryViewAccountDataAccessObject(user);

      InMemoryEquipAvatarDataAccessObject equipAvatarDao =
          new InMemoryEquipAvatarDataAccessObject(viewAccountDao);

      EquipAvatarPresenter presenter = new EquipAvatarPresenter(viewModel);

      EquipAvatarInteractor interactor =
          new EquipAvatarInteractor(equipAvatarDao, presenter);

      EquipAvatarController controller = new EquipAvatarController(interactor);

      view.setEquipAvatarController(controller);

      // Initialize the view model with the user's wardrobe.
      viewModel.getState().setCurrentAvatar(wardrobe.getCurrentAvatar());
      viewModel.getState().setPurchasedAvatars(wardrobe.getPurchasedAvatars());
      viewModel.getState().setUnpurchasedAvatars(wardrobe.getUnpurchasedAvatars());
      viewModel.getState().setCoins(user.getCharacter().getCoins());

      viewModel.firePropertyChanged();
    });
  }

  /**
   * Retrieves a private Swing component from the shop view using reflection.
   *
   * @param fieldName the name of the field to retrieve
   * @param <T> the expected type of the component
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

        JLabel nameLabel =
            (JLabel) layout.getLayoutComponent(BorderLayout.NORTH);

        if (nameLabel != null && avatarName.equals(nameLabel.getText())) {
          return (JButton) layout.getLayoutComponent(BorderLayout.SOUTH);
        }
      }
    }

    throw new IllegalArgumentException("Avatar card not found: " + avatarName);
  }

  /**
   * Simulates the user clicking the Equip button for an avatar.
   *
   * @param avatarName the name of the avatar to equip
   */
  private void userEquipsAvatar(String avatarName) {
    avatarButton(avatarName).doClick();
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
   * Verifies that the default avatar is displayed and its Equip button
   * is disabled.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void defaultAvatarIsDisplayed() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      assertEquals("Currently equipped: Viv", currentAvatarText());
      assertEquals("Equipped", avatarButton("Viv").getText());
      assertFalse(avatarButton("Viv").isEnabled());
    });
  }

  /**
   * Verifies that equipping an avatar updates both the displayed label
   * and the wardrobe entity.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userEquipsAvatarLabelAndEntityUpdate() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      assertEquals("Currently equipped: Mike", currentAvatarText());
      assertEquals("Mike", wardrobe.getCurrentAvatar().getAvatarName());
    });
  }

  /**
   * Verifies that the newly equipped avatar's button displays Equipped
   * and becomes disabled.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userEquipsAvatarButtonBecomesDisabled() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      assertEquals("Equipped", avatarButton("Mike").getText());
      assertFalse(avatarButton("Mike").isEnabled());
    });
  }

  /**
   * Verifies that a previously equipped avatar becomes available
   * to equip again.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void previouslyEquippedAvatarCanBeEquippedAgain() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      assertEquals("Equip", avatarButton("Viv").getText());
      assertTrue(avatarButton("Viv").isEnabled());
    });
  }

  /**
   * Verifies that the user can switch between purchased avatars and
   * that the corresponding buttons update correctly.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void userSwitchesBetweenAvatars() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");
      userEquipsAvatar("Daisy");

      assertEquals("Currently equipped: Daisy", currentAvatarText());
      assertEquals("Daisy", wardrobe.getCurrentAvatar().getAvatarName());

      assertTrue(avatarButton("Mike").isEnabled());
      assertFalse(avatarButton("Daisy").isEnabled());
    });
  }

  /**
   * Verifies that an unpurchased avatar displays a Purchase button
   * instead of an Equip button.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void unpurchasedAvatarCannotBeEquipped() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      assertEquals("Purchase", avatarButton("Otis").getText());
      assertEquals("Viv", wardrobe.getCurrentAvatar().getAvatarName());
    });
  }

  /**
   * Verifies that equipping an avatar does not change the displayed
   * coin balance or the coin balance stored in the view model.
   *
   * @throws Exception if execution on the event dispatch thread fails
   */
  @Test
  void equippingAvatarDoesNotChangeCoinBalance() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      JLabel coinLabel = widget("coinLabel");

      assertEquals("Coins: 100", coinLabel.getText());
      assertEquals(100, viewModel.getState().getCoins());
    });
  }
}
