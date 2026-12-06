package interfaceadapter.generateaffirmation;

import usecase.generateaffirmation.GenerateAffirmationOutputBoundary;
import usecase.generateaffirmation.GenerateAffirmationOutputData;

/**
 * The Presenter for the Generate Affirmation Use Case.
 */
public class GenerateAffirmationPresenter implements GenerateAffirmationOutputBoundary {

  private final AffirmationViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Affirmation screen
   */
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