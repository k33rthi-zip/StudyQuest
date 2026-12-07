package usecase.equipavatar;

import static org.junit.jupiter.api.Assertions.*;

import dataaccess.InMemoryEquipAvatarDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import interfaceadapter.equipavatar.EquipAvatarController;
import interfaceadapter.equipavatar.EquipAvatarPresenter;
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
 * End-to-end tests for the Equip Avatar use case.
 *
 * Tests the complete flow from the user clicking
 * an Equip button to the view and entity updating.
 */
class EquipAvatarEndToEndTest {

  private ShopView view;
  private ShopViewModel viewModel;
  private Wardrobe wardrobe;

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

      EquipAvatarPresenter presenter =
          new EquipAvatarPresenter(viewModel);

      EquipAvatarInteractor interactor =
          new EquipAvatarInteractor(equipAvatarDao, presenter);

      EquipAvatarController controller =
          new EquipAvatarController(interactor);

      view.setEquipAvatarController(controller);

      // Initialize the view model with the user's wardrobe.
      viewModel.getState().setCurrentAvatar(
          wardrobe.getCurrentAvatar());

      viewModel.getState().setPurchasedAvatars(
          wardrobe.getPurchasedAvatars());

      viewModel.getState().setUnpurchasedAvatars(
          wardrobe.getUnpurchasedAvatars());

      viewModel.getState().setCoins(
          user.getCharacter().getCoins());

      viewModel.firePropertyChanged();
    });
  }

  // ---- Helpers that simulate user interactions ----

  @SuppressWarnings("unchecked")
  private <T> T widget(String fieldName) {
    try {
      Field field =
          ShopView.class.getDeclaredField(fieldName);

      field.setAccessible(true);

      return (T) field.get(view);

    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException(
          "ShopView has no field " + fieldName, ex);
    }
  }

  private JButton avatarButton(String avatarName) {
    JPanel avatarPanel = widget("avatarPanel");

    for (Component component : avatarPanel.getComponents()) {

      if (component instanceof JPanel) {
        JPanel card = (JPanel) component;

        BorderLayout layout =
            (BorderLayout) card.getLayout();

        JLabel nameLabel = (JLabel)
            layout.getLayoutComponent(
                BorderLayout.NORTH);

        if (nameLabel != null
            && avatarName.equals(nameLabel.getText())) {

          return (JButton)
              layout.getLayoutComponent(
                  BorderLayout.SOUTH);
        }
      }
    }

    throw new IllegalArgumentException(
        "Avatar card not found: " + avatarName);
  }

  private void userEquipsAvatar(String avatarName) {
    avatarButton(avatarName).doClick();
  }

  private String currentAvatarText() {
    JLabel label = widget("currentAvatarLabel");

    return label.getText();
  }

  // ---- End-to-end tests ----

  @Test
  void defaultAvatarIsDisplayed() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      assertEquals(
          "Currently equipped: Viv",
          currentAvatarText());

      assertEquals(
          "Equipped",
          avatarButton("Viv").getText());

      assertFalse(
          avatarButton("Viv").isEnabled());
    });
  }

  @Test
  void userEquipsAvatar_labelAndEntityUpdate()
      throws Exception {

    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      assertEquals(
          "Currently equipped: Mike",
          currentAvatarText());

      assertEquals(
          "Mike",
          wardrobe.getCurrentAvatar().getAvatarName());
    });
  }

  @Test
  void userEquipsAvatar_buttonBecomesDisabled()
      throws Exception {

    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      assertEquals(
          "Equipped",
          avatarButton("Mike").getText());

      assertFalse(
          avatarButton("Mike").isEnabled());
    });
  }

  @Test
  void previouslyEquippedAvatarCanBeEquippedAgain()
      throws Exception {

    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      assertEquals(
          "Equip",
          avatarButton("Viv").getText());

      assertTrue(
          avatarButton("Viv").isEnabled());
    });
  }

  @Test
  void userSwitchesBetweenAvatars() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");
      userEquipsAvatar("Daisy");

      assertEquals(
          "Currently equipped: Daisy",
          currentAvatarText());

      assertEquals(
          "Daisy",
          wardrobe.getCurrentAvatar().getAvatarName());

      assertTrue(
          avatarButton("Mike").isEnabled());

      assertFalse(
          avatarButton("Daisy").isEnabled());
    });
  }

  @Test
  void unpurchasedAvatarCannotBeEquipped()
      throws Exception {

    SwingUtilities.invokeAndWait(() -> {
      assertEquals(
          "Purchase",
          avatarButton("Otis").getText());

      assertEquals(
          "Viv",
          wardrobe.getCurrentAvatar().getAvatarName());
    });
  }

  @Test
  void equippingAvatarDoesNotChangeCoinBalance()
      throws Exception {

    SwingUtilities.invokeAndWait(() -> {
      userEquipsAvatar("Mike");

      JLabel coinLabel = widget("coinLabel");

      assertEquals("Coins: 100", coinLabel.getText());
      assertEquals(100, viewModel.getState().getCoins());
    });
  }
}
