
package view;

import entity.Avatar;
import interface_adapter.equip_avatar.EquipAvatarController;
import interface_adapter.purchase_avatar.PurchaseAvatarController;
import interface_adapter.view_shop.ShopViewModel;
import interface_adapter.view_shop.ShopViewModelListener;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.swing.*;

public class ShopView extends JPanel
        implements ShopViewModelListener {

    public static final String VIEW_NAME = "shop";

    private final ShopViewModel viewModel;

    private final JButton homeButton = Y2KStyle.button("Home");

    private final JLabel currentAvatarLabel = new JLabel("Currently equipped: None", SwingConstants.CENTER);

    private final JLabel coinLabel = new JLabel("Coins: 0", SwingConstants.CENTER);

    private final JLabel errorLabel = new JLabel("", SwingConstants.CENTER);

    private final JPanel avatarPanel = new JPanel();

    private EquipAvatarController equipAvatarController;
    private PurchaseAvatarController purchaseAvatarController;


    private Runnable homeAction = () -> {};

    public ShopView(ShopViewModel viewModel) {
        this.viewModel = viewModel;

        setLayout(new BorderLayout(0, 8));
        setBackground(Y2KStyle.SILVER);

        add(buildWindow(), BorderLayout.CENTER);

        homeButton.addActionListener(
                event -> homeAction.run());


        this.viewModel.addListener(this);
    }

    public void setHomeAction(Runnable action) {
        this.homeAction = action;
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

        avatarPanel.setLayout(new GridLayout(2, 3, 20, 20));
        avatarPanel.setOpaque(false);

        avatarPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel wardrobeTitle = new JLabel(
                "Wardrobe", SwingConstants.CENTER);

        wardrobeTitle.setFont(new Font("SansSerif", Font.BOLD, 28));

        JPanel header = new JPanel(new GridLayout(4, 1, 0, 8));
        header.setBackground(Y2KStyle.SILVER);

        header.add(wardrobeTitle);
        header.add(currentAvatarLabel);
        header.add(coinLabel);
        header.add(errorLabel);

        JPanel content = new JPanel(new BorderLayout(0, 15));

        content.setBackground(Y2KStyle.SILVER);

        content.add(header, BorderLayout.NORTH);
        content.add(avatarPanel, BorderLayout.CENTER);

        window.add(content, BorderLayout.CENTER);

        return window;
    }

    private JPanel buildAvatarCard(Avatar avatar, boolean is_purchased) {
        JPanel card = new JPanel(new BorderLayout(10, 10));

        // Avatar name
        JLabel nameLabel = new JLabel(
                avatar.getAvatarName(),
                SwingConstants.CENTER
        );

        // Avatar image
        ImageIcon icon = loadIcon(avatar.getImgPath(), 175, 175);

        if (!is_purchased) {
            icon = greyOutImage(icon);
        }

        JLabel imageLabel = new JLabel(icon);

        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        if (is_purchased) {

            // Equip button
            JButton equipButton = Y2KStyle.button("Equip");

            Avatar currentAvatar =
                    viewModel.getState().getCurrentAvatar();

            boolean isEquipped = currentAvatar != null
                    && avatar.getAvatarName().equals(
                    currentAvatar.getAvatarName());

            if (isEquipped) {
                equipButton.setText("Equipped");
                equipButton.setEnabled(false);
            }

            equipButton.addActionListener(e -> {
                equipAvatarController.execute(avatar.getAvatarName());
            });

            card.add(equipButton, BorderLayout.SOUTH);

        } else {

            // Purchase button
            JButton purchaseButton = Y2KStyle.button("Purchase");

            purchaseButton.addActionListener(e -> {
                purchaseAvatarController.execute(avatar.getAvatarName());
            });

            card.add(purchaseButton, BorderLayout.SOUTH);
        }

        card.add(nameLabel, BorderLayout.NORTH);
        card.add(imageLabel, BorderLayout.CENTER);

        return card;
    }

    private ImageIcon loadIcon(String path, int width, int height) {
        ImageIcon icon = new ImageIcon(path);

        Image scaledImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

        return new ImageIcon(scaledImage);
    }

    private ImageIcon greyOutImage(ImageIcon icon) {

        int width = icon.getIconWidth();
        int height = icon.getIconHeight();

        BufferedImage image = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g = image.createGraphics();

        g.drawImage(icon.getImage(), 0, 0, null);

        g.setComposite(AlphaComposite.SrcAtop.derive(0.6f));

        g.setColor(Color.GRAY);
        g.fillRect(0, 0, width, height);

        g.dispose();

        return new ImageIcon(image);
    }

    @Override
    public void stateChanged() {
        Avatar currentAvatar = viewModel.getState().getCurrentAvatar();

        currentAvatarLabel.setText(
                "Currently equipped: " +
                        (currentAvatar == null
                                ? "None"
                                : currentAvatar.getAvatarName())
        );

        coinLabel.setText("Coins: " + viewModel.getState().getCoins());

        errorLabel.setText("Error: " + viewModel.getState().getError());

        displayAvatars();
    }

    public void setEquipAvatarController(EquipAvatarController controller) {
        this.equipAvatarController = controller;
    }

    public void setPurchaseAvatarController(PurchaseAvatarController controller) {
        this.purchaseAvatarController = controller;
    }

    private void displayAvatars() {

        avatarPanel.removeAll();

        for (Avatar avatar : viewModel.getState().getPurchasedAvatars()) {

            JPanel avatarCard = buildAvatarCard(avatar, true);

            avatarPanel.add(avatarCard);
        }

        for (Avatar avatar : viewModel.getState().getUnpurchasedAvatars()) {

            JPanel avatarCard = buildAvatarCard(avatar, false);

            avatarPanel.add(avatarCard);
        }

        avatarPanel.revalidate();
        avatarPanel.repaint();
    }
}

