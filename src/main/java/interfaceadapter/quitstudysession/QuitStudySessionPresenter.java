package interfaceadapter.quitstudysession;

import interfaceadapter.studymode.StudyModeState;
import interfaceadapter.studymode.StudyModeViewModel;
import usecase.quitstudysession.QuitStudySessionOutputBoundary;
import usecase.quitstudysession.QuitStudySessionOutputData;

/**
 * The Presenter for the Quit Study Session Use Case.
 */
public class QuitStudySessionPresenter
    implements QuitStudySessionOutputBoundary {

  private final StudyModeViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Study Mode screen
   */
  public QuitStudySessionPresenter(
      StudyModeViewModel viewModel) {

    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(
      QuitStudySessionOutputData outputData) {

    StudyModeState state = viewModel.getState();

    state.setSessionActive(false);
    state.setRemainingSeconds(0);
    state.setEndTime(null);

    state.setError(null);
    state.setCompletionMessage(null);

    state.setQuitMessage(
        "Study session ended.\n"
            + "You studied for "
            + outputData.getMinutesCompleted()
            + " out of "
            + outputData.getPlannedMinutes()
            + " minutes.\n"
            + "No coins were earned."
    );

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String error) {

    StudyModeState state = viewModel.getState();

    state.setQuitMessage(null);
    state.setError(error);

    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}