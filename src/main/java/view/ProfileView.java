package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import interface_adapter.view_account.ViewAccountState;
import interface_adapter.view_account.ViewAccountViewModel;
import interface_adapter.view_account.ViewAccountViewModelListener;

import javax.swing.SwingWorker;
import java.util.concurrent.ExecutionException;
import interface_adapter.connect_spotify.ConnectSpotifyController;
import interface_adapter.connect_spotify.ConnectSpotifyState;
import interface_adapter.connect_spotify.ConnectSpotifyViewModel;

public class ProfileView extends JPanel
        implements ViewAccountViewModelListener {

    private final ViewAccountViewModel viewModel;
    private ConnectSpotifyViewModel spotifyViewModel;

    private ConnectSpotifyController connectSpotifyController;

    private final JButton connectSpotifyButton =
            Y2KStyle.button("Connect Spotify");

    private final JLabel spotifyStatusLabel =
            Y2KStyle.label("Not connected");

    private boolean spotifyBusy = false;

    private final JLabel usernameValue = Y2KStyle.label("-");
    private final JLabel coinsValue = Y2KStyle.label("-");
    private final JLabel statusLabel = Y2KStyle.label("Profile not loaded.");

    private final JButton backButton =
            Y2KStyle.button("Back to Dashboard >");

    private Runnable backToDashboardAction = () -> { };

    public ProfileView(ViewAccountViewModel viewModel) {
        this.viewModel = viewModel;
        this.viewModel.addListener(this);

        setLayout(new BorderLayout(0, 8));
        setBackground(Y2KStyle.SILVER);

        add(Y2KStyle.titleBar("StudyQuest - Profile", backButton),
                BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridLayout(3, 2, 12, 10));
        infoPanel.setBackground(Y2KStyle.SILVER);
        infoPanel.setBorder(Y2KStyle.section("Account Information"));
        infoPanel.add(Y2KStyle.label("Username:"));
        infoPanel.add(usernameValue);
        infoPanel.add(Y2KStyle.label("Coins:"));
        infoPanel.add(coinsValue);

        JPanel spotifyPanel = new JPanel(
                new GridLayout(2, 1, 0, 4));

        spotifyPanel.setOpaque(false);

        spotifyPanel.add(connectSpotifyButton);
        spotifyPanel.add(spotifyStatusLabel);

        infoPanel.add(Y2KStyle.label("Spotify:"));
        infoPanel.add(spotifyPanel);

        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Y2KStyle.SILVER);
        body.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        body.add(infoPanel, BorderLayout.NORTH);

        add(body, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        backButton.addActionListener(event ->
                backToDashboardAction.run());

        connectSpotifyButton.setEnabled(false);

        connectSpotifyButton.addActionListener(
                event -> connectSpotify());
    }

    public void setBackToDashboardAction(Runnable action) {
        this.backToDashboardAction = action;
    }
    public void setSpotifyConnection(
            ConnectSpotifyController controller,
            ConnectSpotifyViewModel spotifyViewModel) {

        this.connectSpotifyController = controller;
        this.spotifyViewModel = spotifyViewModel;

        this.spotifyViewModel.addListener(
                this::renderSpotifyState);
    }
    private String getCurrentProfileUsername() {

        ViewAccountState state = viewModel.getState();

        if (!state.getError().isEmpty()) {
            return null;
        }

        String username = state.getUsername();

        if (username == null || username.isBlank()) {
            return null;
        }

        return username;
    }
    private void connectSpotify() {

        String username = getCurrentProfileUsername();

        if (spotifyBusy
                || username == null
                || connectSpotifyController == null) {
            return;
        }

        spotifyBusy = true;

        connectSpotifyButton.setEnabled(false);
        connectSpotifyButton.setText("Connecting...");
        spotifyStatusLabel.setText(
                "Please authorize Spotify in your browser.");

        backButton.setEnabled(false);

        SwingWorker<Void, Void> worker =
                new SwingWorker<Void, Void>() {

                    @Override
                    protected Void doInBackground() {

                        connectSpotifyController.execute(username);

                        return null;
                    }

                    @Override
                    protected void done() {

                        spotifyBusy = false;
                        backButton.setEnabled(true);

                        try {
                            get();
                            renderSpotifyState();

                        } catch (InterruptedException exception) {

                            Thread.currentThread().interrupt();
                            showSpotifyWorkerError();

                        } catch (ExecutionException exception) {

                            showSpotifyWorkerError();
                        }
                    }
                };

        worker.execute();
    }
    private void showSpotifyWorkerError() {

        connectSpotifyButton.setText("Connect Spotify");

        connectSpotifyButton.setEnabled(
                getCurrentProfileUsername() != null);

        spotifyStatusLabel.setText(
                "Unable to connect. Please try again.");
    }
    private void renderSpotifyState() {

        if (spotifyViewModel == null) {
            return;
        }

        ConnectSpotifyState state =
                spotifyViewModel.getState();

        String username = getCurrentProfileUsername();

        if (username == null
                || !username.equals(state.getUsername())) {
            return;
        }

        if (!state.getError().isEmpty()) {

            spotifyStatusLabel.setText(state.getError());

            connectSpotifyButton.setText("Connect Spotify");
            connectSpotifyButton.setEnabled(!spotifyBusy);

        } else if (state.isConnected()) {

            spotifyStatusLabel.setText("Connected");

            connectSpotifyButton.setText("Spotify Connected");
            connectSpotifyButton.setEnabled(false);

        } else {

            spotifyStatusLabel.setText("Not connected");

            connectSpotifyButton.setText("Connect Spotify");
            connectSpotifyButton.setEnabled(!spotifyBusy);
        }
    }
    private void refreshSpotifyStatus() {

        if (spotifyBusy) {
            return;
        }

        String username = getCurrentProfileUsername();

        connectSpotifyButton.setText("Connect Spotify");
        connectSpotifyButton.setEnabled(false);

        if (username == null
                || connectSpotifyController == null) {

            spotifyStatusLabel.setText("Not connected");
            return;
        }

        spotifyStatusLabel.setText("Checking connection...");

        connectSpotifyController
                .refreshConnectionStatus(username);
    }

    @Override
    public void stateChanged() {
        ViewAccountState state = viewModel.getState();

        if (!state.getError().isEmpty()) {
            usernameValue.setText("-");
            coinsValue.setText("-");
            statusLabel.setText(state.getError());
            statusLabel.setForeground(Y2KStyle.ERROR_RED);
        }
        else {
            usernameValue.setText(state.getUsername());
            coinsValue.setText(Integer.toString(state.getCoins()));
            statusLabel.setText("Profile loaded.");
            statusLabel.setForeground(Color.BLACK);
        }
        refreshSpotifyStatus();
    }

}
