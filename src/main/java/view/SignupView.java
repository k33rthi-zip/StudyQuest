package view;

import interfaceadapter.signup.SignupController;
import interfaceadapter.signup.SignupState;
import interfaceadapter.signup.SignupViewModel;
import interfaceadapter.signup.SignupViewModelListener;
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
 * The view for the Signup page.
 */
public class SignupView extends JPanel
    implements SignupViewModelListener {

  private final SignupViewModel viewModel;

  private final JTextField usernameField = new JTextField(20);
  private final JPasswordField passwordField = new JPasswordField(20);
  private final JPasswordField repeatPasswordField =
      new JPasswordField(20);

  private final JButton signupButton =
      Y2kStyle.button("Sign Up");
  private final JButton backButton =
      Y2kStyle.button("Back to Login");

  private final JLabel statusLabel =
      Y2kStyle.label("Create your StudyQuest account.");

  private SignupController signupController;

  private Runnable backToLoginAction = () -> {
  };
  private Runnable signupSuccessAction = () -> {
  };

  /**
   * Constructs the Signup page view.
   *
   * @param viewModel the view model this view listens to
   */
  public SignupView(SignupViewModel viewModel) {
    this.viewModel = viewModel;
    this.viewModel.addListener(this);

    setLayout(new BorderLayout(0, 8));
    setBackground(Y2kStyle.SILVER);

    add(Y2kStyle.titleBar("StudyQuest - Sign Up", backButton),
        BorderLayout.NORTH);

    Y2kStyle.styleInput(usernameField);
    Y2kStyle.styleInput(passwordField);
    Y2kStyle.styleInput(repeatPasswordField);

    JPanel inputPanel =
        new JPanel(new GridLayout(3, 2, 12, 10));
    inputPanel.setBackground(Y2kStyle.SILVER);

    inputPanel.add(Y2kStyle.label("Username:"));
    inputPanel.add(usernameField);

    inputPanel.add(Y2kStyle.label("Password:"));
    inputPanel.add(passwordField);

    inputPanel.add(Y2kStyle.label("Confirm Password:"));
    inputPanel.add(repeatPasswordField);

    JPanel buttonPanel = new JPanel(new FlowLayout());
    buttonPanel.setBackground(Y2kStyle.SILVER);
    buttonPanel.add(signupButton);

    JPanel formPanel = new JPanel(new BorderLayout(0, 12));
    formPanel.setBackground(Y2kStyle.SILVER);
    formPanel.setBorder(Y2kStyle.section("Create Account"));

    formPanel.add(inputPanel, BorderLayout.NORTH);
    formPanel.add(Y2kStyle.label(
            "Password must contain at least 8 characters."),
        BorderLayout.CENTER);
    JPanel bottomPanel = new JPanel(new BorderLayout(0, 8));
    bottomPanel.setBackground(Y2kStyle.SILVER);

    bottomPanel.add(buttonPanel, BorderLayout.NORTH);
    bottomPanel.add(statusLabel, BorderLayout.SOUTH);

    formPanel.add(bottomPanel, BorderLayout.SOUTH);

    JPanel body = new JPanel(new FlowLayout(FlowLayout.CENTER));
    body.setBackground(Y2kStyle.SILVER);
    body.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
    body.add(formPanel);

    add(body, BorderLayout.CENTER);
    // add(statusLabel, BorderLayout.SOUTH);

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
    } else {
      statusLabel.setText(state.getError());
      statusLabel.setForeground(Y2kStyle.ERROR_RED);
    }
  }
}