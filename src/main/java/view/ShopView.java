
package view;

import interface_adapter.view_shop.ShopViewModel;
import interface_adapter.view_shop.ShopViewModelListener;

import java.awt.*;
import java.net.URL;

import javax.swing.*;

public class ShopView extends JPanel
        implements ShopViewModelListener {

    public static final String VIEW_NAME = "shop";

    private final ShopViewModel viewModel;

    private final JButton homeButton = Y2KStyle.button("Home");

    private final JLabel currentAvatarLabel = new JLabel("Currently equipped: None", SwingConstants.CENTER);

    private final ImageIcon avatarA =
            loadIcon("images/avatarA.png", 150, 150);

    private final ImageIcon avatarB =
            loadIcon("images/avatarB.png", 150, 150);

    private final ImageIcon avatarC =
            loadIcon("images/avatarC.png", 150, 150);

    private final JButton btnAvatarA = Y2KStyle.button("Equip");
    private final JButton btnAvatarB = Y2KStyle.button("Equip");
    private final JButton btnAvatarC = Y2KStyle.button("Equip");

    private Runnable homeAction = () -> {};
    private Runnable equipAvatarAAction = () -> {};
    private Runnable equipAvatarBAction = () -> {};
    private Runnable equipAvatarCAction = () -> {};

    public ShopView(ShopViewModel viewModel) {
        this.viewModel = viewModel;

        setLayout(new BorderLayout(0, 8));
        setBackground(Y2KStyle.SILVER);

        add(buildWindow(), BorderLayout.CENTER);

        homeButton.addActionListener(
                event -> homeAction.run());

        btnAvatarA.addActionListener(event -> {
            equipAvatarAAction.run();
        });

        btnAvatarB.addActionListener(event -> {
            equipAvatarBAction.run();
        });

        btnAvatarC.addActionListener(event -> {
            equipAvatarCAction.run();
        });

        this.viewModel.addListener(this);
    }

    public void setHomeAction(Runnable action) {
        this.homeAction = action;
    }

    public void setEquipAvatarAAction(Runnable action) {
        this.equipAvatarAAction = action;
    }

    public void setEquipAvatarBAction(Runnable action) {
        this.equipAvatarBAction = action;
    }

    public void setEquipAvatarCAction(Runnable action) {
        this.equipAvatarCAction = action;
    }

    private JPanel buildWindow() {
        final JPanel window = new JPanel(new BorderLayout());

        window.setBackground(Y2KStyle.SILVER);

        window.setBorder(
                BorderFactory.createCompoundBorder(
                        Y2KStyle.raised(),
                        BorderFactory.createEmptyBorder(3, 3, 3, 3)));

        window.setPreferredSize(new Dimension(960, 680));

        window.add(
                Y2KStyle.titleBar("StudyQuest - Shop", homeButton),
                BorderLayout.NORTH);

        JPanel avatarPanel = new JPanel(new GridLayout(1, 3, 15, 15));

        avatarPanel.setBackground(Y2KStyle.SILVER);

        avatarPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        avatarPanel.add(buildAvatarCard("Avatar A", avatarA, btnAvatarA));
        avatarPanel.add(buildAvatarCard("Avatar B", avatarB, btnAvatarB));
        avatarPanel.add(buildAvatarCard("Avatar C", avatarC, btnAvatarC));

        JLabel wardrobeTitle = new JLabel(
                "Wardrobe", SwingConstants.CENTER);

        wardrobeTitle.setFont(new Font("SansSerif", Font.BOLD, 28));

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 10));
        header.setBackground(Y2KStyle.SILVER);

        header.add(wardrobeTitle);
        header.add(currentAvatarLabel);

        JPanel content = new JPanel(new BorderLayout(0, 15));

        content.setBackground(Y2KStyle.SILVER);

        content.add(header, BorderLayout.NORTH);
        content.add(avatarPanel, BorderLayout.CENTER);

        window.add(content, BorderLayout.CENTER);

        return window;
    }

    private JPanel buildAvatarCard(String name,
                                   ImageIcon image,
                                   JButton equipButton) {

        JPanel card = new JPanel(new BorderLayout(0, 10));

        card.setBackground(Y2KStyle.SILVER);

        card.setBorder(BorderFactory.createCompoundBorder(Y2KStyle.raised(),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel imageLabel = new JLabel(image);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

        JPanel details = new JPanel(new GridLayout(2, 1, 0, 8));
        details.setBackground(Y2KStyle.SILVER);

        details.add(nameLabel);
        details.add(equipButton);

        card.add(imageLabel, BorderLayout.CENTER);
        card.add(details, BorderLayout.SOUTH);

        return card;
    }

    private ImageIcon loadIcon(String path, int width, int height) {
        ImageIcon icon = new ImageIcon(path);

        Image scaledImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

        return new ImageIcon(scaledImage);
    }

    @Override
    public void stateChanged() {

        String currentAvatar = viewModel.getState().getCurrentAvatar().getAvatarName();

        currentAvatarLabel.setText("Currently equipped: " + (currentAvatar == null ? "None" : currentAvatar));

        boolean isAvatarA = "avatarA".equals(currentAvatar);
        boolean isAvatarB = "avatarB".equals(currentAvatar);
        boolean isAvatarC = "avatarC".equals(currentAvatar);

        btnAvatarA.setText(isAvatarA ? "Equipped" : "Equip");
        btnAvatarB.setText(isAvatarB ? "Equipped" : "Equip");
        btnAvatarB.setText(isAvatarC ? "Equipped" : "Equip");

        btnAvatarA.setEnabled(!isAvatarA);
        btnAvatarB.setEnabled(!isAvatarB);
        btnAvatarC.setEnabled(!isAvatarC);
    }
}

