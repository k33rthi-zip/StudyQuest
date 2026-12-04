package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.concurrent.ExecutionException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;

import interface_adapter.generate_affirmation.AffirmationState;
import interface_adapter.generate_affirmation.AffirmationViewModel;
import interface_adapter.generate_affirmation.AffirmationViewModelListener;
import interface_adapter.generate_affirmation.GenerateAffirmationController;

public class AffirmationView extends JPanel implements AffirmationViewModelListener {

    private static final String WELCOME_TEXT = "Press the button for an affirmation!";
    private static final Font AFFIRMATION_FONT = new Font("Tahoma", Font.BOLD, 28);

    private final AffirmationViewModel viewModel;

    private final JButton homeButton = Y2KStyle.compactButton("Home");
    private final JButton generateButton = Y2KStyle.button("Generate Affirmation");
    private final JTextPane affirmationText = new JTextPane();
    private final JLabel statusLabel = new JLabel(" ", SwingConstants.CENTER);

    private GenerateAffirmationController controller;
    private Runnable homeAction = () -> {
    };

    public AffirmationView(AffirmationViewModel viewModel) {
        this.viewModel = viewModel;
        this.viewModel.addListener(this);

        setLayout(new BorderLayout());
        add(buildWindow(), BorderLayout.CENTER);

        homeButton.addActionListener(event -> homeAction.run());
        generateButton.addActionListener(event -> requestAffirmation());

        showText(WELCOME_TEXT);
    }
    public void setGenerateAffirmationController(GenerateAffirmationController newController) {
        this.controller = newController;
    }
    public void setHomeAction(Runnable action) {
        this.homeAction = action;
    }

    private JPanel buildWindow() {
        final JPanel window = new JPanel(new BorderLayout());
        window.setBackground(Y2KStyle.SILVER);
        window.setBorder(BorderFactory.createCompoundBorder(Y2KStyle.raised(),
                BorderFactory.createEmptyBorder(3, 3, 3, 3)));
        window.setPreferredSize(new Dimension(960, 680));

        window.add(Y2KStyle.titleBar("Affirmation Space", homeButton), BorderLayout.NORTH);
        window.add(buildBody(), BorderLayout.CENTER);
        return window;
    }

    private JPanel buildBody() {
        affirmationText.setEditable(false);
        affirmationText.setFocusable(false);
        affirmationText.setOpaque(false);
        affirmationText.setFont(AFFIRMATION_FONT);

        // A GridBagLayout keeps the text vertically centred, however many lines it wraps to.
        final JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(Y2KStyle.sunken(),
                BorderFactory.createEmptyBorder(20, 40, 20, 40)));

        final GridBagConstraints constraints = new GridBagConstraints();
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        card.add(affirmationText, constraints);

        final JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonRow.setBackground(Y2KStyle.SILVER);
        buttonRow.add(generateButton);

        statusLabel.setFont(Y2KStyle.STATUS_FONT);
        statusLabel.setForeground(Y2KStyle.ERROR_RED);

        final JPanel controls = new JPanel(new BorderLayout(0, 10));
        controls.setBackground(Y2KStyle.SILVER);
        controls.add(buttonRow, BorderLayout.CENTER);
        controls.add(statusLabel, BorderLayout.SOUTH);

        final JPanel body = new JPanel(new BorderLayout(0, 16));
        body.setBackground(Y2KStyle.SILVER);
        body.setBorder(BorderFactory.createCompoundBorder(Y2KStyle.section("Your Affirmation"),
                BorderFactory.createEmptyBorder(30, 100, 20, 100)));
        body.add(card, BorderLayout.CENTER);
        body.add(controls, BorderLayout.SOUTH);
        return body;
    }

    private void requestAffirmation() {
        if (controller == null) {
            return;
        }

        generateButton.setEnabled(false);
        generateButton.setText("Loading...");
        statusLabel.setText(" ");

        // The API call runs in the background so that the window does not freeze.
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                controller.execute();
                return null;
            }

            @Override
            protected void done() {
                generateButton.setEnabled(true);
                generateButton.setText("Generate Affirmation");

                try {
                    get();
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException ex) {
                    statusLabel.setText("Something went wrong. Please try again.");
                }
            }
        }.execute();
    }

    private void showText(String text) {
        affirmationText.setText(text);

        final SimpleAttributeSet centred = new SimpleAttributeSet();
        StyleConstants.setAlignment(centred, StyleConstants.ALIGN_CENTER);
        affirmationText.getStyledDocument().setParagraphAttributes(
                0, affirmationText.getStyledDocument().getLength(), centred, false);
    }

    @Override
    public void stateChanged() {
        // The presenter calls this from the background thread, but Swing must be updated on its own thread.
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::stateChanged);
            return;
        }

        final AffirmationState state = viewModel.getState();

        if (!state.getAffirmation().isEmpty()) {
            showText(state.getAffirmation());
        }
        statusLabel.setText(state.getError().isEmpty() ? " " : state.getError());
    }
}