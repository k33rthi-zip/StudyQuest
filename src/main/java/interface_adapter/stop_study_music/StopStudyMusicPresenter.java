package interface_adapter.stop_study_music;

import interface_adapter.study_mode.StudyModeState;
import interface_adapter.study_mode.StudyModeViewModel;

import use_case.stop_study_music.StopStudyMusicOutputBoundary;
import use_case.stop_study_music.StopStudyMusicOutputData;

import javax.swing.SwingUtilities;

public class StopStudyMusicPresenter
        implements StopStudyMusicOutputBoundary {

    private final StudyModeViewModel viewModel;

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