package interface_adapter.signup;

import use_case.signup.SignupOutputBoundary;
import use_case.signup.SignupOutputData;

public class SignupPresenter implements SignupOutputBoundary {

    private final SignupViewModel viewModel;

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
