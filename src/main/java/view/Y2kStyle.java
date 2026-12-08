package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.text.JTextComponent;

/**
 * Shared colours, fonts and component styling for the StudyQuest views.
 */
public final class Y2kStyle {

  // Shared StudyQuest colour palette
  public static final Color BACKGROUND = new Color(245, 232, 208);
  public static final Color HEADER = new Color(99, 75, 60);
  public static final Color GOLD = new Color(245, 204, 101);
  public static final Color TEXT = new Color(73, 56, 45);
  public static final Color CARD = new Color(255, 248, 235);
  public static final Color BUTTON = new Color(220, 197, 165);
  public static final Color BORDER = new Color(187, 165, 139);
  public static final Color ERROR_RED = new Color(160, 68, 62);

  // Backwards compatibility with existing views
  public static final Color SILVER = BACKGROUND;
  public static final Color NAVY = HEADER;
  public static final Color SKY = HEADER;

  // Shared fonts
  public static final Font UI_FONT =
      new Font("Arial", Font.PLAIN, 14);

  public static final Font LABEL_FONT =
      new Font("Arial", Font.PLAIN, 16);

  public static final Font SECTION_FONT =
      new Font("Arial", Font.BOLD, 18);

  public static final Font TITLE_FONT =
      new Font("Monospaced", Font.BOLD, 20);

  public static final Font STATUS_FONT =
      new Font("Arial", Font.BOLD, 16);

  public static final Font MONO_FONT =
      new Font("Monospaced", Font.PLAIN, 14);

  public static final Font PAGE_TITLE_FONT =
      new Font("Arial", Font.BOLD, 24);

  public static final Font COIN_FONT =
      new Font("Monospaced", Font.BOLD, 18);

  public static final Font TIMER_FONT =
      new Font("Arial", Font.BOLD, 48);

  private Y2kStyle() {
  }

  /**
   * Creates the border used for raised components.
   *
   * @return a rounded line border
   */
  public static Border raised() {
    return BorderFactory.createLineBorder(BORDER, 1, true);
  }

  /**
   * Creates the border used for sunken components.
   *
   * @return a rounded line border
   */
  public static Border sunken() {
    return BorderFactory.createLineBorder(BORDER, 1, true);
  }

  /**
   * Creates a titled border for a section of a page.
   *
   * @param title the section title
   * @return a titled border with padding inside it
   */
  public static Border section(String title) {
    return BorderFactory.createCompoundBorder(
        BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            SECTION_FONT,
            HEADER
        ),
        BorderFactory.createEmptyBorder(10, 12, 12, 12)
    );
  }

  /**
   * Creates a standard rounded button.
   *
   * @param text the button text
   * @return the styled button
   */
  public static JButton button(String text) {
    return new CozyButton(text, 8, 20);
  }

  /**
   * Creates a smaller rounded button.
   *
   * @param text the button text
   * @return the styled button
   */
  public static JButton compactButton(String text) {
    return new CozyButton(text, 5, 12);
  }

  /**
   * Creates a standard text label.
   *
   * @param text the label text
   * @return the styled label
   */
  public static JLabel label(String text) {
    final JLabel label = new JLabel(text);
    label.setFont(LABEL_FONT);
    label.setForeground(TEXT);
    return label;
  }

  /**
   * Creates a large, centred page title label.
   *
   * @param text the title text
   * @return the styled label
   */
  public static JLabel pageTitle(String text) {
    final JLabel label = new JLabel(text);
    label.setFont(PAGE_TITLE_FONT);
    label.setForeground(HEADER);
    label.setAlignmentX(Component.CENTER_ALIGNMENT);
    return label;
  }

  /**
   * Creates a gold label for showing coins.
   *
   * @param text the label text
   * @return the styled label
   */
  public static JLabel coinLabel(String text) {
    final JLabel label = new JLabel(text);
    label.setFont(COIN_FONT);
    label.setForeground(GOLD);
    return label;
  }

  /**
   * Applies the shared input styling to a text field or text area.
   *
   * @param field the text component to style
   */
  public static void styleInput(JTextComponent field) {
    field.setFont(UI_FONT);
    field.setBackground(CARD);
    field.setForeground(TEXT);
    field.setCaretColor(HEADER);
    field.setSelectionColor(BUTTON);
    field.setSelectedTextColor(TEXT);

    field.setBorder(
        BorderFactory.createCompoundBorder(
            sunken(),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
        )
    );
  }

  /**
   * Applies the shared styling to a combo box.
   *
   * @param comboBox the combo box to style
   */
  public static void styleComboBox(JComboBox<?> comboBox) {
    comboBox.setFont(UI_FONT);
    comboBox.setBackground(CARD);
    comboBox.setForeground(TEXT);
    comboBox.setBorder(raised());
  }

  /**
   * Applies the page background colour to a panel.
   *
   * @param panel the panel to style
   */
  public static void stylePanel(JPanel panel) {
    panel.setBackground(BACKGROUND);
  }

  /**
   * Applies the card background and border to a panel.
   *
   * @param panel the panel to style
   */
  public static void styleCard(JPanel panel) {
    panel.setBackground(CARD);
    panel.setBorder(
        BorderFactory.createCompoundBorder(
            raised(),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        )
    );
  }

  /**
   * Applies the shared styling to an existing button.
   *
   * @param button the button to style
   */
  public static void styleButton(JButton button) {
    button.setFont(UI_FONT);
    button.setBackground(BUTTON);
    button.setForeground(TEXT);
    button.setFocusPainted(false);
    button.setContentAreaFilled(false);
    button.setOpaque(true);
    button.setBorder(
        BorderFactory.createCompoundBorder(
            raised(),
            BorderFactory.createEmptyBorder(8, 20, 8, 20)
        )
    );
    button.setCursor(
        Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );
  }

  /**
   * Creates the title bar shown at the top of a page.
   *
   * @param title the title text
   * @param rightButton the button shown on the right, or null for none
   * @return the title bar panel
   */
  public static JPanel titleBar(String title, JButton rightButton) {
    return titleBar(title, null, rightButton);
  }

  /**
   * Creates a title bar with an optional coin label right after the title.
   *
   * @param title the title text shown on the left
   * @param coinLabel the coin label shown next to the title, or null for none
   * @param rightButton the button shown on the right, or null for none
   * @return the title bar panel
   */
  public static JPanel titleBar(String title, JLabel coinLabel, JButton rightButton) {

    final JPanel bar = new JPanel(new BorderLayout(8, 0));

    bar.setBackground(HEADER);
    bar.setBorder(
        BorderFactory.createEmptyBorder(12, 16, 12, 16)
    );

    bar.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 60)
    );

    final JLabel text = new JLabel(title);

    text.setFont(TITLE_FONT);
    text.setForeground(BACKGROUND);

    if (coinLabel != null) {
      coinLabel.setForeground(GOLD);
      coinLabel.setFont(COIN_FONT);

      final JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
      left.setOpaque(false);
      left.add(text);
      left.add(coinLabel);
      bar.add(left, BorderLayout.CENTER);
    } else {
      bar.add(text, BorderLayout.CENTER);
    }

    if (rightButton != null) {
      styleButton(rightButton);
      bar.add(rightButton, BorderLayout.EAST);
    }

    return bar;
  }

  /**
   * Creates a header matching the Study Mode layout.
   *
   * @param homeButton the button shown on the left, or null for none
   * @param coinLabel the coin label shown on the right, or null for none
   * @return the header panel
   */
  public static JPanel header(
      JButton homeButton,
      JLabel coinLabel) {

    final JPanel header = new JPanel(new BorderLayout());

    header.setBackground(HEADER);

    header.setBorder(
        BorderFactory.createEmptyBorder(12, 16, 12, 16)
    );

    header.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 60)
    );

    final JLabel appTitle = new JLabel(
        "StudyQuest", SwingConstants.CENTER
    );

    appTitle.setForeground(BACKGROUND);
    appTitle.setFont(TITLE_FONT);

    if (homeButton != null) {
      styleButton(homeButton);
      header.add(homeButton, BorderLayout.WEST);
    }

    if (coinLabel != null) {
      coinLabel.setForeground(GOLD);
      coinLabel.setFont(COIN_FONT);
      header.add(coinLabel, BorderLayout.EAST);
    }

    header.add(appTitle, BorderLayout.CENTER);

    return header;
  }

  private static final class CozyButton extends JButton {

    CozyButton(String text, int vertical, int horizontal) {
      super(text);

      setFont(UI_FONT);
      setForeground(TEXT);
      setBackground(BUTTON);

      setFocusPainted(false);
      setContentAreaFilled(false);
      setBorderPainted(false);
      setOpaque(false);
      setRolloverEnabled(true);

      setCursor(
          Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
      );

      setBorder(
          BorderFactory.createEmptyBorder(
              vertical,
              horizontal,
              vertical,
              horizontal
          )
      );
    }

    @Override
    protected void paintComponent(Graphics graphics) {

      final Graphics2D g2 =
          (Graphics2D) graphics.create();

      g2.setRenderingHint(
          RenderingHints.KEY_ANTIALIASING,
          RenderingHints.VALUE_ANTIALIAS_ON
      );

      if (!isEnabled()) {
        g2.setColor(new Color(225, 216, 201));
      } else if (getModel().isPressed()) {
        g2.setColor(BORDER);
      } else if (getModel().isRollover()) {
        g2.setColor(BUTTON.brighter());
      } else {
        g2.setColor(BUTTON);
      }

      g2.fillRoundRect(
          0, 0,
          getWidth() - 1,
          getHeight() - 1,
          12, 12
      );

      g2.setColor(BORDER);

      g2.drawRoundRect(
          0, 0,
          getWidth() - 1,
          getHeight() - 1,
          12, 12
      );

      g2.dispose();

      super.paintComponent(graphics);
    }
  }
}