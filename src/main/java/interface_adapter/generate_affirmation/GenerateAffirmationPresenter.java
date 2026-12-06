package interface_adapter.generate_affirmation;

import use_case.generate_affirmation.GenerateAffirmationOutputBoundary;
import use_case.generate_affirmation.GenerateAffirmationOutputData;

public class GenerateAffirmationPresenter implements GenerateAffirmationOutputBoundary {

    private final AffirmationViewModel viewModel;

    public GenerateAffirmationPresenter(AffirmationViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(GenerateAffirmationOutputData outputData) {
        final AffirmationState state = viewModel.getState();

        state.setAffirmation(outputData.getAffirmation());
        state.setError("");

        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        final AffirmationState state = viewModel.getState();

        // Keep the last affirmation on screen and only report the problem.
        state.setError(errorMessage);

        viewModel.firePropertyChanged();
    }
}