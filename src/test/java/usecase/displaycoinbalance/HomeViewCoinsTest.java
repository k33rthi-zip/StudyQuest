package usecase.displaycoinbalance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.lang.reflect.Field;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.HomeView;
import view.Y2kStyle;

/**
 * Unit tests for the coin balance shown in the Home page title bar.
 * Only HomeView and Y2kStyle are involved; nothing else is wired up.
 */
class HomeViewCoinsTest {

  private HomeView view;

  @BeforeEach
  void setUp() {
    view = new HomeView();
  }

  // The view's widgets are private, so we reach them by name.
  private JLabel coinLabel() {
    try {
      Field field = HomeView.class.getDeclaredField("coinLabel");
      field.setAccessible(true);
      return (JLabel) field.get(view);
    } catch (ReflectiveOperationException ex) {
      throw new IllegalStateException("HomeView has no field coinLabel", ex);
    }
  }

  private static boolean contains(Container root, Component target) {
    for (Component child : root.getComponents()) {
      if (child == target) {
        return true;
      }
      if (child instanceof Container && contains((Container) child, target)) {
        return true;
      }
    }
    return false;
  }

  @Test
  void newHomeView_showsZeroCoins() {
    assertEquals("Coins: 100", coinLabel().getText());
  }

  @Test
  void setCoins_updatesTheLabel() {
    view.setCoins(125);

    assertEquals("Coins: 125", coinLabel().getText());
  }

  @Test
  void setCoins_calledAgain_replacesThePreviousBalance() {
    view.setCoins(125);
    view.setCoins(40);

    assertEquals("Coins: 40", coinLabel().getText());
  }

  @Test
  void setCoins_zero_isShownAsZero() {
    view.setCoins(10);
    view.setCoins(0);

    assertEquals("Coins: 0", coinLabel().getText());
  }

  @Test
  void setCoins_largeBalance_isShownInFull() {
    view.setCoins(1_000_000);

    assertEquals("Coins: 1000000", coinLabel().getText());
  }

  @Test
  void coinLabel_isInsideTheHomeView() {
    assertTrue(contains(view, coinLabel()));
  }

  @Test
  void titleBarWithCoinLabel_containsTitleAndCoinLabel() {
    JLabel coins = new JLabel("Coins: 7");

    JPanel bar = Y2kStyle.titleBar("StudyQuest - Home", coins, new JButton("Log Out"));

    assertTrue(contains(bar, coins));
    assertEquals(Y2kStyle.GOLD, coins.getForeground());
    assertEquals(Y2kStyle.COIN_FONT, coins.getFont());
  }

  @Test
  void titleBarWithCoinLabel_keepsTheRightButtonOnTheRight() {
    JButton logOut = new JButton("Log Out");

    JPanel bar = Y2kStyle.titleBar("StudyQuest - Home", new JLabel("Coins: 7"), logOut);

    BorderLayout layout = (BorderLayout) bar.getLayout();
    assertSame(logOut, layout.getLayoutComponent(BorderLayout.EAST));
  }

  @Test
  void titleBarWithoutCoinLabel_stillShowsTheTitle() {
    JPanel bar = Y2kStyle.titleBar("StudyQuest - Shop", new JButton("Home"));

    BorderLayout layout = (BorderLayout) bar.getLayout();
    Component center = layout.getLayoutComponent(BorderLayout.CENTER);
    assertNotNull(center);
    assertEquals("StudyQuest - Shop", ((JLabel) center).getText());
  }

  @Test
  void titleBarWithNullCoinLabel_behavesLikeTheOldOverload() {
    JPanel bar = Y2kStyle.titleBar("StudyQuest - Shop", null, null);

    BorderLayout layout = (BorderLayout) bar.getLayout();
    assertNotNull(layout.getLayoutComponent(BorderLayout.CENTER));
    assertNull(layout.getLayoutComponent(BorderLayout.EAST));
  }
}