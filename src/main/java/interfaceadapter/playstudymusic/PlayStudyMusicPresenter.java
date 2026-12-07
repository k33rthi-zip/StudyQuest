package interfaceadapter.playstudymusic;

import interfaceadapter.studymode.StudyModeState;
import interfaceadapter.studymode.StudyModeViewModel;
import javax.swing.SwingUtilities;
import usecase.playstudymusic.PlayStudyMusicOutputBoundary;
import usecase.playstudymusic.PlayStudyMusicOutputData;

/**
 * The Presenter for the Play Study Music Use Case.
 */
public class PlayStudyMusicPresenter
    implements PlayStudyMusicOutputBoundary {

  private final StudyModeViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model of the Study Mode screen
   */
  public PlayStudyMusicPresenter(
      StudyModeViewModel viewModel) {

    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(
      PlayStudyMusicOutputData outputData) {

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