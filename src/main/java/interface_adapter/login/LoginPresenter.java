package interface_adapter.login;

import use_case.login.LoginOutputBoundary;
import use_case.login.LoginOutputData;

public class LoginPresenter implements LoginOutputBoundary {

    private final LoginViewModel viewModel;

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
