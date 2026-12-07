package interfaceadapter.viewaccount;

import usecase.viewaccount.ViewAccountOutputBoundary;
import usecase.viewaccount.ViewAccountOutputData;

/**
 * The Presenter for the View Account Use Case.
 */
public class ViewAccountPresenter implements ViewAccountOutputBoundary {

  private final ViewAccountViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Account screen
   */
  public ViewAccountPresenter(ViewAccountViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(ViewAccountOutputData outputData) {
    ViewAccountState state = viewModel.getState();

    state.setUsername(outputData.getUsername());
    state.setCoins(outputData.getCoins());
    state.setError("");

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    ViewAccountState state = viewModel.getState();

    state.setUsername("");
    state.setCoins(0);
    state.setError(errorMessage);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}