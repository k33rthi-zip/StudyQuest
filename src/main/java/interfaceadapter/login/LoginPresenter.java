package interfaceadapter.login;

import usecase.login.LoginOutputBoundary;
import usecase.login.LoginOutputData;

/**
 * The Presenter for the Login Use Case.
 */
public class LoginPresenter implements LoginOutputBoundary {

  private final LoginViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Login screen
   */
  public LoginPresenter(LoginViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(LoginOutputData outputData) {
    LoginState state = viewModel.getState();

    state.setUsername(outputData.getUsername());
    state.setError("");
    state.setLoginSuccessful(true);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    LoginState state = viewModel.getState();

    state.setUsername("");
    state.setError(errorMessage);
    state.setLoginSuccessful(false);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}