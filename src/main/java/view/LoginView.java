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

import interface_adapter.login.LoginController;
import interface_adapter.login.LoginState;
import interface_adapter.login.LoginViewModel;
import interface_adapter.login.LoginViewModelListener;

public class LoginView extends JPanel
        implements LoginViewModelListener {

    private final LoginViewModel viewModel;

    private final JTextField usernameField =
            new JTextField(20);

    private final JPasswordField passwordField =
            new JPasswordField(20);

    private final JButton loginButton =
            Y2KStyle.button("Log In");

    private final JButton signupButton =
            Y2KStyle.button("Sign Up");

    private final JLabel statusLabel =
            Y2KStyle.label("Welcome to StudyQuest.");

    private LoginController loginController;

    private Runnable signupAction = () -> { };
    private Runnable loginSuccessAction = () -> { };

    public LoginView(LoginViewModel viewModel) {
        this.viewModel = viewModel;
        this.viewModel.addListener(this);

        setLayout(new BorderLayout(0, 8));
        setBackground(Y2KStyle.SILVER);

        add(Y2KStyle.titleBar("StudyQuest - Login", signupButton),
                BorderLayout.NORTH);

        Y2KStyle.styleInput(usernameField);
        Y2KStyle.styleInput(passwordField);

        JPanel inputPanel =
                new JPanel(new GridLayout(2, 2, 12, 10));

        inputPanel.setBackground(Y2KStyle.SILVER);

        inputPanel.add(Y2KStyle.label("Username:"));
        inputPanel.add(usernameField);

        inputPanel.add(Y2KStyle.label("Password:"));
        inputPanel.add(passwordField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Y2KStyle.SILVER);
        buttonPanel.add(loginButton);

        JPanel bottomPanel =
                new JPanel(new BorderLayout(0, 8));

        bottomPanel.setBackground(Y2KStyle.SILVER);
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        JPanel formPanel =
                new JPanel(new BorderLayout(0, 12));

        formPanel.setBackground(Y2KStyle.SILVER);
        formPanel.setBorder(Y2KStyle.section("Log In"));

        formPanel.add(inputPanel, BorderLayout.NORTH);
        formPanel.add(bottomPanel, BorderLayout.SOUTH);

        JPanel body =
                new JPanel(new FlowLayout(FlowLayout.CENTER));

        body.setBackground(Y2KStyle.SILVER);
        body.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 10, 10));

        body.add(formPanel);

        add(body, BorderLayout.CENTER);

        loginButton.addActionListener(event -> {
            if (loginController != null) {
                loginController.execute(
                        usernameField.getText(),
                        new String(passwordField.getPassword())
                );
            }
        });

        signupButton.addActionListener(event -> {
            passwordField.setText("");
            signupAction.run();
        });
    }

    public void setLoginController(LoginController controller) {
        this.loginController = controller;
    }

    public void setSignupAction(Runnable action) {
        this.signupAction = action;
    }

    public void setLoginSuccessAction(Runnable action) {
        this.loginSuccessAction = action;
    }

    public void resetForm() {
        viewModel.setState(new LoginState());

        usernameField.setText("");
        passwordField.setText("");

        statusLabel.setText("Welcome to StudyQuest.");
        statusLabel.setForeground(Color.BLACK);
    }

    public void showSignupSuccess(String username) {
        resetForm();

        usernameField.setText(username);
        statusLabel.setText("Account created. Please log in.");
    }

    @Override
    public void stateChanged() {
        LoginState state = viewModel.getState();

        if (state.isLoginSuccessful()) {
            statusLabel.setText("Login successful.");
            statusLabel.setForeground(Color.BLACK);

            passwordField.setText("");

            loginSuccessAction.run();
        }
        else {
            statusLabel.setText(state.getError());
            statusLabel.setForeground(Y2KStyle.ERROR_RED);

            passwordField.setText("");
        }
    }
}
