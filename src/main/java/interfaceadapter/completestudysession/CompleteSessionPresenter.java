package interfaceadapter.completestudysession;

import interfaceadapter.studymode.StudyModeState;
import interfaceadapter.studymode.StudyModeViewModel;
import usecase.completestudysession.CompleteStudySessionOutputBoundary;
import usecase.completestudysession.CompleteStudySessionOutputData;

/**
 * The Presenter for the Complete Study Session Use Case.
 */
public class CompleteSessionPresenter
    implements CompleteStudySessionOutputBoundary {

  private final StudyModeViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Study Mode screen
   */
  public CompleteSessionPresenter(
      StudyModeViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(
      CompleteStudySessionOutputData outputData) {

    StudyModeState state = viewModel.getState();

    state.setSessionActive(false);
    state.setRemainingSeconds(0);
    state.setEndTime(null);

    state.setCoins(outputData.getTotalCoins());

    state.setError(null);

    state.setCompletionMessage(
        "Session complete!\n"
            + "You studied for "
            + outputData.getMinutesCompleted()
            + " minutes.\n"
            + "You earned "
            + outputData.getCoinsEarned()
            + " coins!"
    );

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String error) {

    StudyModeState state = viewModel.getState();

    state.setCompletionMessage(null);
    state.setError(error);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}