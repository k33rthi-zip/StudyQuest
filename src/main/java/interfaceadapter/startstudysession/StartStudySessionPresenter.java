package interfaceadapter.startstudysession;

import interfaceadapter.studymode.StudyModeState;
import interfaceadapter.studymode.StudyModeViewModel;
import usecase.startstudysession.StartStudySessionOutputBoundary;
import usecase.startstudysession.StartStudySessionOutputData;

/**
 * The Presenter for the Start Study Session Use Case.
 */
public class StartStudySessionPresenter
    implements StartStudySessionOutputBoundary {

  private final StudyModeViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Study Mode screen
   */
  public StartStudySessionPresenter(
      StudyModeViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(
      StartStudySessionOutputData outputData) {

    StudyModeState state = viewModel.getState();

    state.setSelectedMinutes(
        outputData.getPlannedMinutes()
    );

    state.setRemainingSeconds(
        outputData.getRemainingSeconds()
    );

    state.setSessionActive(true);
    state.setError(null);
    state.setEndTime(outputData.getEndTime());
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