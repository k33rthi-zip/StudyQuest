package view;

import interfaceadapter.login.LoginController;
import interfaceadapter.login.LoginState;
import interfaceadapter.login.LoginViewModel;
import interfaceadapter.login.LoginViewModelListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * The view for the Login page.
 */
public class LoginView extends JPanel
    implements LoginViewModelListener {

  private final LoginViewModel viewModel;

  private final JTextField usernameField =
      new JTextField(20);

  private final JPasswordField passwordField =
      new JPasswordField(20);

  private final JButton loginButton =
      Y2kStyle.button("Log In");

  private final JButton signupButton =
      Y2kStyle.button("Sign Up");

  private final JLabel statusLabel =
      Y2kStyle.label("Welcome to StudyQuest.");

  private LoginController loginController;

  private Runnable signupAction = () -> {
  };
  private Runnable loginSuccessAction = () -> {
  };

  /**
   * Constructs the Login page view.
   *
   * @param viewModel the view model this view listens to
   */
  public LoginView(LoginViewModel viewModel) {
    this.viewModel = viewModel;
    this.viewModel.addListener(this);

    setLayout(new BorderLayout(0, 8));
    setBackground(Y2kStyle.SILVER);

    add(Y2kStyle.titleBar("StudyQuest - Login", signupButton),
        BorderLayout.NORTH);

    Y2kStyle.styleInput(usernameField);
    Y2kStyle.styleInput(passwordField);

    JPanel inputPanel =
        new JPanel(new GridLayout(2, 2, 12, 10));

    inputPanel.setBackground(Y2kStyle.SILVER);

    inputPanel.add(Y2kStyle.label("Username:"));
    inputPanel.add(usernameField);

    inputPanel.add(Y2kStyle.label("Password:"));
    inputPanel.add(passwordField);

    JPanel buttonPanel = new JPanel(new FlowLayout());
    buttonPanel.setBackground(Y2kStyle.SILVER);
    buttonPanel.add(loginButton);

    JPanel bottomPanel =
        new JPanel(new BorderLayout(0, 8));

    bottomPanel.setBackground(Y2kStyle.SILVER);
    bottomPanel.add(buttonPanel, BorderLayout.NORTH);
    bottomPanel.add(statusLabel, BorderLayout.SOUTH);

    JPanel formPanel =
        new JPanel(new BorderLayout(0, 12));

    formPanel.setBackground(Y2kStyle.SILVER);
    formPanel.setBorder(Y2kStyle.section("Log In"));

    formPanel.add(inputPanel, BorderLayout.NORTH);
    formPanel.add(bottomPanel, BorderLayout.SOUTH);

    JPanel body =
        new JPanel(new FlowLayout(FlowLayout.CENTER));

    body.setBackground(Y2kStyle.SILVER);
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

  /**
   * Clears the form and resets the status message.
   */
  public void resetForm() {
    viewModel.setState(new LoginState());

    usernameField.setText("");
    passwordField.setText("");

    statusLabel.setText("Welcome to StudyQuest.");
    statusLabel.setForeground(Color.BLACK);
  }

  /**
   * Resets the form and shows the account-created message with the new username filled in.
   *
   * @param username the username of the newly created account
   */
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
    } else {
      statusLabel.setText(state.getError());
      statusLabel.setForeground(Y2kStyle.ERROR_RED);

      passwordField.setText("");
    }
  }
}