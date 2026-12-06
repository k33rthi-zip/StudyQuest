package interfaceadapter.selectstudyduration;

import interfaceadapter.studymode.StudyModeState;
import interfaceadapter.studymode.StudyModeViewModel;
import usecase.selectstudyduration.SelectDurationOutputBoundary;
import usecase.selectstudyduration.SelectDurationOutputData;

/**
 * The Presenter for the Select Study Duration Use Case.
 */
public class SelectDurationPresenter
    implements SelectDurationOutputBoundary {

  private final StudyModeViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Study Mode screen
   */
  public SelectDurationPresenter(StudyModeViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(SelectDurationOutputData outputData) {
    StudyModeState state = viewModel.getState();

    state.setSelectedMinutes(outputData.getSelectedMinutes());
    state.setError(null);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    StudyModeState state = viewModel.getState();

    state.setError(errorMessage);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}