package interface_adapter.play_study_music;

import interface_adapter.study_mode.StudyModeState;
import interface_adapter.study_mode.StudyModeViewModel;

import use_case.play_study_music.PlayStudyMusicOutputBoundary;
import use_case.play_study_music.PlayStudyMusicOutputData;

import javax.swing.SwingUtilities;

public class PlayStudyMusicPresenter
        implements PlayStudyMusicOutputBoundary {

    private final StudyModeViewModel viewModel;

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