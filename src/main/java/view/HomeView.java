package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * The view for the Home page: the main menu that links to the other pages.
 */
public class HomeView extends JPanel {

  public static final String VIEW_NAME = "home";

  private static final Font MENU_FONT = new Font("Tahoma", Font.PLAIN, 19);
  private final JButton taskManagerButton = Y2kStyle.button("Task Manager");
  private final JButton shopButton = Y2kStyle.button("Shop");
  private final JButton logOutButton = Y2kStyle.compactButton("Log Out");
  private final JLabel coinLabel = new JLabel("Coins: 100");
  private final JButton profileButton = Y2kStyle.button("Profile");
  private final JButton studyModeButton =
      Y2kStyle.button("Study Mode");
  private final JButton affirmationButton =
      Y2kStyle.button("Affirmation Space");
  private Runnable taskManagerAction = new Runnable() {
    @Override
    public void run() {
    }
  };
  private Runnable shopAction = new Runnable() {
    @Override
    public void run() {
    }
  };
  private Runnable logOutAction = new Runnable() {
    @Override
    public void run() {
    }
  };
  private Runnable studyModeAction = () -> {
  };

  private Runnable profileAction = () -> {
  };
  private Runnable affirmationAction = () -> {
  };

  /**
   * Constructs the Home page view.
   */
  public HomeView() {
    setLayout(new BorderLayout());
    add(buildWindow(), BorderLayout.CENTER);

    taskManagerButton.addActionListener(event -> taskManagerAction.run());
    shopButton.addActionListener(event -> shopAction.run());
    logOutButton.addActionListener(event -> logOutAction.run());
    profileButton.addActionListener(event -> profileAction.run());
    studyModeButton.addActionListener(event -> studyModeAction.run());
    affirmationButton.addActionListener(event -> affirmationAction.run());

    for (JButton button : new JButton[] {taskManagerButton, shopButton, profileButton,
        studyModeButton, affirmationButton}) {
      button.setFont(MENU_FONT);
    }

  }

  public void setTaskManagerAction(Runnable action) {
    this.taskManagerAction = action;
  }

  public void setProfileAction(Runnable action) {
    this.profileAction = action;
  }

  /**
   * Updates the coin balance shown in the title bar.
   *
   * @param coins the character's current coin balance
   */
  public void setCoins(int coins) {
    coinLabel.setText("Coins: " + coins);
  }

  /**
   * Sets what the Shop button does and makes sure the button is enabled.
   *
   * @param action the code to run when the button is clicked
   */
  public void setShopAction(Runnable action) {
    this.shopAction = action;
    shopButton.setText("Shop");
    shopButton.setEnabled(true);
  }

  public void setStudyModeAction(Runnable action) {
    this.studyModeAction = action;
  }

  public void setAffirmationAction(Runnable action) {
    this.affirmationAction = action;
  }

  public void setLogOutAction(Runnable action) {
    this.logOutAction = action;
  }

  private JPanel buildWindow() {
    final JPanel window = new JPanel(new BorderLayout());
    window.setBackground(Y2kStyle.SILVER);
    window.setBorder(BorderFactory.createCompoundBorder(Y2kStyle.raised(),
        BorderFactory.createEmptyBorder(3, 3, 3, 3)));
    window.setPreferredSize(new Dimension(960, 680));

    window.add(Y2kStyle.titleBar("StudyQuest - Home", coinLabel, logOutButton), BorderLayout.NORTH);
    window.add(buildMenu(), BorderLayout.CENTER);
    return window;
  }

  private JPanel buildMenu() {
    final JPanel grid = new JPanel(new GridLayout(0, 1, 0, 16));
    grid.setBackground(Y2kStyle.SILVER);
    grid.setBorder(BorderFactory.createEmptyBorder(30, 250, 30, 30));
    grid.add(taskManagerButton);
    grid.add(profileButton);
    grid.add(studyModeButton);
    grid.add(shopButton);

    final JPanel section = new JPanel(new BorderLayout());
    section.setBackground(Y2kStyle.SILVER);
    // section.setBorder(Y2kStyle.section("Main Menu"));
    section.add(grid, BorderLayout.CENTER);
    section.add(buildSidePanel(), BorderLayout.EAST);
    return section;
  }

  private JPanel buildSidePanel() {
    final JPanel side = new JPanel(new GridBagLayout());
    side.setBackground(Y2kStyle.SILVER);
    side.setPreferredSize(new Dimension(220, 0));
    affirmationButton.setPreferredSize(new Dimension(190, 145));
    side.add(affirmationButton);
    return side;
  }
}