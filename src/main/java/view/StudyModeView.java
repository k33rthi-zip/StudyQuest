package view;

import interface_adapter.complete_study_session.CompleteSessionController;
import interface_adapter.play_study_music.PlayStudyMusicController;
import interface_adapter.quit_study_session.QuitStudySessionController;
import interface_adapter.select_study_duration.SelectDurationController;
import interface_adapter.start_study_session.StartStudySessionController;
import interface_adapter.stop_study_music.StopStudyMusicController;
import interface_adapter.study_mode.StudyModeState;
import interface_adapter.study_mode.StudyModeViewModel;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.time.Duration;
import java.time.Instant;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.*;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingWorker;
import javax.swing.Timer;

public class StudyModeView extends JPanel implements PropertyChangeListener {
    private final StudyModeViewModel viewModel;
    private final SelectDurationController selectDurationController;
    private final StartStudySessionController startStudySessionController;
    private final CompleteSessionController completeSessionController;
    private final QuitStudySessionController quitStudySessionController;
    private static final Color CREAM = new Color(245,232,208);
    private static final Color BROWN = new Color(99,75,60);
    private static final Color SAGE = new Color(112,130,91);
    private static final Color PAPER = new Color(255,249,237);
    private static final Color OAT = new Color(232,219,195);
    private final int[] durations = {15,25,30,50,60};
    private final JButton[] durationButtons = new JButton[5];
    private final JLabel rewardLabel = new JLabel();
    private final JLabel focusLabel = new JLabel("Ready to focus");
    private final TimerRing ring = new TimerRing();
    private final JLabel timerLabel;
    private final JButton startButton;
    private final JButton quitButton;
    private final JLabel coinLabel = new JLabel("Coins: 0");
    private final JButton homeButton = new SoftButton("Back to Dashboard", CREAM, BROWN);
    private Runnable backToDashboardAction = () -> {
    };
    private final Timer countdownTimer;
    private String username;
    private final PlayStudyMusicController playStudyMusicController;
    private final StopStudyMusicController stopStudyMusicController;
    private final JButton playMusicButton = new SoftButton("Play", SAGE, Color.WHITE);
    private final JButton stopMusicButton = new SoftButton("Stop", BROWN, Color.WHITE);
    private final JLabel spotifyStatusLabel = new JLabel("Spotify not connected");

    public StudyModeView(StudyModeViewModel viewModel, SelectDurationController selectDurationController, StartStudySessionController startStudySessionController, CompleteSessionController completeStudySessionController, QuitStudySessionController quitStudySessionController, PlayStudyMusicController playStudyMusicController, StopStudyMusicController stopStudyMusicController) {
        this.viewModel = viewModel;
        this.selectDurationController = selectDurationController;
        this.startStudySessionController = startStudySessionController;
        this.completeSessionController = completeStudySessionController;
        this.quitStudySessionController = quitStudySessionController;
        this.playStudyMusicController = playStudyMusicController;
        this.stopStudyMusicController = stopStudyMusicController;
        setLayout(new BorderLayout());
        setBackground(CREAM);
        timerLabel = new JLabel("25:00", SwingConstants.CENTER);
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 44));
        timerLabel.setForeground(BROWN);
        startButton = new SoftButton("Start Session", SAGE, Color.WHITE);
        quitButton = new SoftButton("Quit Session", BROWN, Color.WHITE);
        quitButton.addActionListener(e -> confirmQuit());
        countdownTimer = new Timer(250, e -> updateCountdown());
        startButton.addActionListener(e -> startStudySessionController.execute(
                username, viewModel.getState().getSelectedMinutes()));
        add(buildHeader(), BorderLayout.NORTH);
        JPanel body = new JPanel(new GridBagLayout());
        body.setBackground(CREAM);
        body.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        JLabel title = heading("Your focus space", 28);
        content.add(title);
        content.add(Box.createVerticalStrut(5));
        content.add(heading("One session closer to your goals.", 14));
        content.add(Box.createVerticalStrut(14));
        JPanel focus = new RoundedPanel(PAPER);
        focus.setLayout(new BoxLayout(focus, BoxLayout.Y_AXIS));
        focus.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        focus.add(heading("CHOOSE YOUR SESSION", 13));
        JPanel choices = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        choices.setOpaque(false);
        for (int i = 0; i < durations.length; i++) {
            final int minutes = durations[i];
            JButton button = new SoftButton(minutes + "m", OAT, BROWN);
            durationButtons[i] = button;
            button.addActionListener(e -> selectDurationController.execute(minutes));
            choices.add(button);
        }
        focus.add(choices);
        ring.setLayout(new GridBagLayout());
        JPanel clock = new JPanel();
        clock.setOpaque(false);
        clock.setLayout(new BoxLayout(clock, BoxLayout.Y_AXIS));
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        focusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        focusLabel.setForeground(BROWN);
        clock.add(timerLabel);
        clock.add(focusLabel);
        ring.add(clock);
        focus.add(ring);
        rewardLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rewardLabel.setForeground(new Color(150,110,42));
        rewardLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        focus.add(Box.createVerticalStrut(8));
        focus.add(rewardLabel);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER));
        actions.setOpaque(false);
        actions.add(startButton);
        actions.add(quitButton);
        focus.add(actions);
        content.add(focus);
        content.add(Box.createVerticalStrut(12));
        content.add(buildMusicPanel());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1;
        JPanel centered = new JPanel(new GridBagLayout());
        centered.setOpaque(false);
        content.setPreferredSize(new Dimension(570, content.getPreferredSize().height));
        centered.add(content);
        body.add(centered, constraints);
        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
        viewModel.addPropertyChangeListener(this);
        this.updateView();
    }

    private void confirmQuit() {
        if (this.viewModel.getState().isSessionActive()) {
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?\nYou will not earn any coins for this session.", "Quit Study Session", 0, 2);
            StudyModeState state = this.viewModel.getState();
            if (state.isSessionActive()) {
                if (state.getEndTime() != null && !Instant.now().isBefore(state.getEndTime())) {
                    this.updateCountdown();
                } else {
                    if (choice == 0) {
                        this.quitStudySessionController.execute(this.username);
                    }

                }
            }
        }
    }

    private JPanel buildMusicPanel() {
        JPanel panel = new RoundedPanel(OAT);
        panel.setLayout(new BorderLayout(14, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        JLabel note = heading("\u266B", 36);
        panel.add(note, BorderLayout.WEST);
        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        JLabel title = heading("StudyQuest Radio", 18);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        spotifyStatusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        spotifyStatusLabel.setForeground(BROWN);
        labels.add(title);
        labels.add(Box.createVerticalStrut(5));
        labels.add(spotifyStatusLabel);
        panel.add(labels, BorderLayout.CENTER);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        buttons.setOpaque(false);
        buttons.add(playMusicButton);
        buttons.add(stopMusicButton);
        playMusicButton.addActionListener(e -> executeMusicRequest(true));
        stopMusicButton.addActionListener(e -> executeMusicRequest(false));
        panel.add(buttons, BorderLayout.EAST);
        return panel;
    }

    private void executeMusicRequest(final boolean play) {
        StudyModeState state = this.viewModel.getState();
        if (state.isSpotifyConnected() && !state.isMusicRequestPending()) {
            state.setMusicRequestPending(true);
            this.viewModel.firePropertyChanged();
            final String currentUsername = this.username;
            SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                protected Void doInBackground() {
                    if (play) {
                        StudyModeView.this.playStudyMusicController.execute(currentUsername);
                    } else {
                        StudyModeView.this.stopStudyMusicController.execute(currentUsername);
                    }

                    return null;
                }

                protected void done() {
                    try {
                        this.get();
                    } catch (Exception var3) {
                        StudyModeState currentState = StudyModeView.this.viewModel.getState();
                        currentState.setMusicRequestPending(false);
                        currentState.setError("An unexpected Spotify error occurred.");
                        StudyModeView.this.viewModel.firePropertyChanged();
                    }

                }
            };
            worker.execute();
        }
    }

    private void updateMusicControls() {
        StudyModeState state = this.viewModel.getState();
        boolean connected = state.isSpotifyConnected();
        boolean playing = state.isMusicPlaying();
        boolean pending = state.isMusicRequestPending();
        this.playMusicButton.setEnabled(connected && !playing && !pending);
        this.stopMusicButton.setEnabled(connected && playing && !pending);
        if (!connected) {
            this.spotifyStatusLabel.setText("Connect Spotify through your profile");
        } else if (pending) {
            this.spotifyStatusLabel.setText("Waiting for Spotify...");
        } else if (playing) {
            this.spotifyStatusLabel.setText("Study music playing");
        } else {
            this.spotifyStatusLabel.setText("Spotify connected");
        }

    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(99, 75, 60));
        header.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel appTitle = new JLabel("StudyQuest", 0);
        appTitle.setForeground(new Color(245, 232, 208));
        appTitle.setFont(new Font("Monospaced", 1, 20));
        this.coinLabel.setForeground(new Color(245, 204, 101));
        this.coinLabel.setFont(new Font("Monospaced", 1, 18));
        this.homeButton.addActionListener((event) -> {
            if (!this.viewModel.getState().isSessionActive()) {
                this.backToDashboardAction.run();
            }

        });
        header.add(this.coinLabel, BorderLayout.WEST);
        header.add(appTitle, "Center");
        header.add(this.homeButton, BorderLayout.EAST);
        return header;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setBackToDashboardAction(Runnable action) {
        this.backToDashboardAction = action;
    }

    private void updateCountdown() {
        StudyModeState state = this.viewModel.getState();
        if (state.isSessionActive() && state.getEndTime() != null) {
            Instant now = Instant.now();
            long remainingMillis = Duration.between(now, state.getEndTime()).toMillis();
            long remainingSeconds = Math.max(0L, (remainingMillis + 999L) / 1000L);
            state.setRemainingSeconds(remainingSeconds);
            this.displayTime(remainingSeconds);
            if (!now.isBefore(state.getEndTime())) {
                this.countdownTimer.stop();
                this.completeSessionController.execute(this.username);
            }

        } else {
            this.countdownTimer.stop();
        }
    }

    private void displayTime(long totalSeconds) {
        long minutes = totalSeconds / 60L;
        long seconds = totalSeconds % 60L;
        this.timerLabel.setText(String.format("%02d:%02d", minutes, seconds));
        ring.fraction = Math.max(0, Math.min(1, totalSeconds /
                (60.0 * Math.max(1, viewModel.getState().getSelectedMinutes()))));
        ring.repaint();
    }

    private void updateView() {
        StudyModeState state = this.viewModel.getState();
        boolean active = state.isSessionActive();
        this.updateMusicControls();
        this.coinLabel.setText("Coins: " + state.getCoins());
        this.homeButton.setEnabled(!active && !state.isMusicRequestPending());
        for (int i = 0; i < durations.length; i++) {
            JButton button = durationButtons[i];
            boolean selected = durations[i] == state.getSelectedMinutes();
            button.setBackground(selected ? SAGE : OAT);
            button.setForeground(selected ? Color.WHITE : BROWN);
            button.setEnabled(!active);
        }
        rewardLabel.setText("Earn " + state.getSelectedMinutes() / 5 + " coins on completion");
        focusLabel.setText(active ? "Stay focused" : "Ready to focus");
        this.startButton.setVisible(!active);
        this.quitButton.setVisible(active);
        this.quitButton.setEnabled(active);
        if (active) {
            if (!this.countdownTimer.isRunning() && state.getRemainingSeconds() > 0L) {
                this.updateCountdown();
                if (state.getRemainingSeconds() > 0L) {
                    this.countdownTimer.start();
                }
            }
        } else {
            this.countdownTimer.stop();
            this.displayTime((long)state.getSelectedMinutes() * 60L);
        }

        if (state.getError() != null) {
            String error = state.getError();
            state.setError((String)null);
            JOptionPane.showMessageDialog(this, error, "Study Mode Error", 0);
        }

        if (state.getCompletionMessage() != null) {
            String message = state.getCompletionMessage();
            state.setCompletionMessage((String)null);
            JOptionPane.showMessageDialog(this, rewardMessage(message), "Session Complete", JOptionPane.PLAIN_MESSAGE);
        }

        if (state.getQuitMessage() != null) {
            String message = state.getQuitMessage();
            state.setQuitMessage((String)null);
            JOptionPane.showMessageDialog(this, message, "Session Ended", 1);
        }

        this.revalidate();
        this.repaint();
    }

    public void propertyChange(PropertyChangeEvent event) {
        this.updateView();
    }
    private JPanel rewardMessage(String message) {
        JPanel panel = new RoundedPanel(CREAM);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        panel.add(heading("Session complete!", 24));
        panel.add(Box.createVerticalStrut(12));
        JTextArea details = new JTextArea(message);
        details.setEditable(false);
        details.setOpaque(false);
        details.setForeground(BROWN);
        details.setFont(new Font("SansSerif", Font.PLAIN, 15));
        panel.add(details);
        return panel;
    }

    private static JLabel heading(String text, int size) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, size));
        label.setForeground(BROWN);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private static class RoundedPanel extends JPanel {
        RoundedPanel(Color color) {
            setBackground(color);
            setOpaque(false);
        }
        @Override protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(getBackground());
            g.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            g.dispose();
            super.paintComponent(graphics);
        }
    }

    private static class SoftButton extends JButton {
        SoftButton(String text, Color background, Color foreground) {
            super(text);
            setBackground(background);
            setForeground(foreground);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setContentAreaFilled(false);
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }
        @Override protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color color = !isEnabled() ? OAT : getBackground();
            if (isEnabled() && getModel().isPressed()) color = color.darker();
            g.setColor(color);
            g.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            if (hasFocus()) {
                g.setColor(BROWN);
                g.drawRoundRect(2, 2, getWidth()-5, getHeight()-5, 12, 12);
            }
            g.dispose();
            super.paintComponent(graphics);
        }
    }

    private static class TimerRing extends JPanel {
        private double fraction = 1;
        TimerRing() {
            setOpaque(false);
            setPreferredSize(new Dimension(210, 210));
            setMaximumSize(new Dimension(210, 210));
            setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        @Override protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int d = Math.min(getWidth(), getHeight()) - 20;
            int x = (getWidth() - d) / 2;
            int y = (getHeight() - d) / 2;
            g.setColor(CREAM);
            g.fillOval(x, y, d, d);
            g.setStroke(new BasicStroke(8, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(OAT);
            g.drawOval(x, y, d, d);
            g.setColor(SAGE);
            g.drawArc(x, y, d, d, 90, -(int)Math.round(360 * fraction));
            g.dispose();
        }
    }
}
