package interfaceadapter.signup;

import usecase.signup.SignupOutputBoundary;
import usecase.signup.SignupOutputData;

/**
 * The Presenter for the Signup Use Case.
 */
public class SignupPresenter implements SignupOutputBoundary {

  private final SignupViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Signup screen
   */
  public SignupPresenter(SignupViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(SignupOutputData outputData) {
    SignupState state = viewModel.getState();

    state.setUsername(outputData.getUsername());
    state.setError("");
    state.setSignupSuccessful(true);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    SignupState state = viewModel.getState();

    state.setUsername("");
    state.setError(errorMessage);
    state.setSignupSuccessful(false);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}