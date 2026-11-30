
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

    private final ImageIcon avatarA =
            loadIcon("images/avatarA.png", 150, 150);

    private final ImageIcon avatarB =
            loadIcon("images/avatarB.png", 150, 150);

    private final JButton btnAvatarA =
            new JButton("Equip Avatar A", avatarA);

    private final JButton btnAvatarB =
            new JButton("Equip Avatar B", avatarB);

    private Runnable homeAction = () -> {};
    private Runnable equipAvatarAAction = () -> {};
    private Runnable equipAvatarBAction = () -> {};

    public ShopView(ShopViewModel viewModel) {
        this.viewModel = viewModel;

        setLayout(new BorderLayout(0, 8));
        setBackground(Y2KStyle.SILVER);

        add(buildWindow(), BorderLayout.CENTER);

        homeButton.addActionListener(
                event -> homeAction.run());

        btnAvatarA.addActionListener(
                event -> equipAvatarAAction.run());

        btnAvatarB.addActionListener(
                event -> equipAvatarBAction.run());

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

        // Panel containing the avatar buttons
        JPanel avatarPanel = new JPanel(new GridLayout(1, 2, 15, 15));

        avatarPanel.setBackground(Y2KStyle.SILVER);

        avatarPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        btnAvatarA.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAvatarA.setHorizontalTextPosition(SwingConstants.CENTER);

        btnAvatarB.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAvatarB.setHorizontalTextPosition(SwingConstants.CENTER);

        avatarPanel.add(btnAvatarA);
        avatarPanel.add(btnAvatarB);

        window.add(avatarPanel, BorderLayout.CENTER);

        return window;
    }

    private ImageIcon loadIcon(String path, int width, int height) {
        ImageIcon icon = new ImageIcon(path);

        Image scaledImage = icon.getImage().getScaledInstance(
                width, height, Image.SCALE_SMOOTH);

        return new ImageIcon(scaledImage);
    }

    @Override
    public void stateChanged() {
        // Update the UI when the ShopViewModel changes.
    }
}

