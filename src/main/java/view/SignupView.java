package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;

import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupState;
import interface_adapter.signup.SignupViewModel;
import interface_adapter.signup.SignupViewModelListener;

public class SignupView extends JPanel
        implements SignupViewModelListener {

    private final SignupViewModel viewModel;

    private final JTextField usernameField = new JTextField(20);
    private final JPasswordField passwordField = new JPasswordField(20);
    private final JPasswordField repeatPasswordField =
            new JPasswordField(20);

    private final JButton signupButton =
            Y2KStyle.button("Sign Up");
    private final JButton backButton =
            Y2KStyle.button("Back to Login");

    private final JLabel statusLabel =
            Y2KStyle.label("Create your StudyQuest account.");

    private SignupController signupController;

    private Runnable backToLoginAction = () -> { };
    private Runnable signupSuccessAction = () -> { };

    public SignupView(SignupViewModel viewModel) {
        this.viewModel = viewModel;
        this.viewModel.addListener(this);

        setLayout(new BorderLayout(0, 8));
        setBackground(Y2KStyle.SILVER);

        add(Y2KStyle.titleBar("StudyQuest - Sign Up", backButton),
                BorderLayout.NORTH);

        Y2KStyle.styleInput(usernameField);
        Y2KStyle.styleInput(passwordField);
        Y2KStyle.styleInput(repeatPasswordField);

        JPanel inputPanel =
                new JPanel(new GridLayout(3, 2, 12, 10));
        inputPanel.setBackground(Y2KStyle.SILVER);

        inputPanel.add(Y2KStyle.label("Username:"));
        inputPanel.add(usernameField);

        inputPanel.add(Y2KStyle.label("Password:"));
        inputPanel.add(passwordField);

        inputPanel.add(Y2KStyle.label("Confirm Password:"));
        inputPanel.add(repeatPasswordField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Y2KStyle.SILVER);
        buttonPanel.add(signupButton);

        JPanel formPanel = new JPanel(new BorderLayout(0, 12));
        formPanel.setBackground(Y2KStyle.SILVER);
        formPanel.setBorder(Y2KStyle.section("Create Account"));

        formPanel.add(inputPanel, BorderLayout.NORTH);
        formPanel.add(Y2KStyle.label(
                        "Password must contain at least 8 characters."),
                BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel(new BorderLayout(0, 8));
        bottomPanel.setBackground(Y2KStyle.SILVER);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        formPanel.add(bottomPanel, BorderLayout.SOUTH);

        JPanel body = new JPanel(new FlowLayout(FlowLayout.CENTER));
        body.setBackground(Y2KStyle.SILVER);
        body.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        body.add(formPanel);

        add(body, BorderLayout.CENTER);
//        add(statusLabel, BorderLayout.SOUTH);

        signupButton.addActionListener(event -> {
            if (signupController != null) {
                signupController.execute(
                        usernameField.getText(),
                        new String(passwordField.getPassword()),
                        new String(repeatPasswordField.getPassword())
                );
            }
        });

        backButton.addActionListener(event -> {
            passwordField.setText("");
            repeatPasswordField.setText("");
            backToLoginAction.run();
        });
    }

    public void setSignupController(SignupController controller) {
        this.signupController = controller;
    }

    public void setBackToLoginAction(Runnable action) {
        this.backToLoginAction = action;
    }

    public void setSignupSuccessAction(Runnable action) {
        this.signupSuccessAction = action;
    }

    @Override
    public void stateChanged() {
        SignupState state = viewModel.getState();

        if (state.isSignupSuccessful()) {
            statusLabel.setText("Account created successfully.");
            statusLabel.setForeground(Color.BLACK);

            usernameField.setText("");
            passwordField.setText("");
            repeatPasswordField.setText("");

            signupSuccessAction.run();
        }
        else {
            statusLabel.setText(state.getError());
            statusLabel.setForeground(Y2KStyle.ERROR_RED);
        }
    }
}
