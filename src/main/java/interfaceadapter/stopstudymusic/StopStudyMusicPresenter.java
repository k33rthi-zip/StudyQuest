package interfaceadapter.stopstudymusic;

import interfaceadapter.studymode.StudyModeState;
import interfaceadapter.studymode.StudyModeViewModel;
import javax.swing.SwingUtilities;
import usecase.stopstudymusic.StopStudyMusicOutputBoundary;
import usecase.stopstudymusic.StopStudyMusicOutputData;

/**
 * The Presenter for the Stop Study Music Use Case.
 */
public class StopStudyMusicPresenter
    implements StopStudyMusicOutputBoundary {

  private final StudyModeViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Study Mode screen
   */
  public StopStudyMusicPresenter(
      StudyModeViewModel viewModel) {

    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(
      StopStudyMusicOutputData outputData) {

    SwingUtilities.invokeLater(() -> {

      StudyModeState state = viewModel.getState();

      state.setMusicPlaying(
          outputData.isMusicPlaying());

      state.setMusicRequestPending(false);
      state.setError(null);

      viewModel.setState(state);
      viewModel.firePropertyChanged();
    });
  }

  @Override
  public void prepareFailView(String error) {

    SwingUtilities.invokeLater(() -> {

      StudyModeState state = viewModel.getState();

      state.setMusicRequestPending(false);
      state.setError(error);

      viewModel.setState(state);
      viewModel.firePropertyChanged();
    });
  }
}