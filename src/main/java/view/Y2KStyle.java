package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.text.JTextComponent;

public final class Y2KStyle {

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

    private Y2KStyle() {
    }

    public static Border raised() {
        return BorderFactory.createLineBorder(BORDER, 1, true);
    }

    public static Border sunken() {
        return BorderFactory.createLineBorder(BORDER, 1, true);
    }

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

    public static JButton button(String text) {
        return new CozyButton(text, 8, 20);
    }

    public static JButton compactButton(String text) {
        return new CozyButton(text, 5, 12);
    }

    public static JLabel label(String text) {
        final JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(TEXT);
        return label;
    }

    public static JLabel pageTitle(String text) {
        final JLabel label = new JLabel(text);
        label.setFont(PAGE_TITLE_FONT);
        label.setForeground(HEADER);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    public static JLabel coinLabel(String text) {
        final JLabel label = new JLabel(text);
        label.setFont(COIN_FONT);
        label.setForeground(GOLD);
        return label;
    }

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

    public static void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setFont(UI_FONT);
        comboBox.setBackground(CARD);
        comboBox.setForeground(TEXT);
        comboBox.setBorder(raised());
    }

    public static void stylePanel(JPanel panel) {
        panel.setBackground(BACKGROUND);
    }

    public static void styleCard(JPanel panel) {
        panel.setBackground(CARD);
        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        raised(),
                        BorderFactory.createEmptyBorder(12, 12, 12, 12)
                )
        );
    }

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

    public static JPanel titleBar(String title, JButton rightButton) {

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

        bar.add(text, BorderLayout.CENTER);

        if (rightButton != null) {
            styleButton(rightButton);
            bar.add(rightButton, BorderLayout.EAST);
        }

        return bar;
    }

    // Header matching the Study Mode layout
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