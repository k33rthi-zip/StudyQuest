package use_case.stop_study_music;

import java.io.IOException;

public class StopStudyMusicInteractor
        implements StopStudyMusicInputBoundary {

    private final StopStudyMusicDataAccessInterface spotifyDAO;

    private final StopStudyMusicOutputBoundary presenter;

    public StopStudyMusicInteractor(
            StopStudyMusicDataAccessInterface spotifyDAO,
            StopStudyMusicOutputBoundary presenter) {

        this.spotifyDAO = spotifyDAO;
        this.presenter = presenter;
    }

    @Override
    public void execute(StopStudyMusicInputData inputData) {

        String username = inputData.getUsername();

        if (username == null || username.isBlank()) {
            presenter.prepareFailView("Invalid user.");
            return;
        }

        if (!spotifyDAO.isConnected(username)) {
            presenter.prepareFailView(
                    "Please connect Spotify through your profile.");
            return;
        }

        try {
            spotifyDAO.pausePlayback(username);

            StopStudyMusicOutputData outputData =
                    new StopStudyMusicOutputData(false);

            presenter.prepareSuccessView(outputData);

        } catch (IOException e) {
            presenter.prepareFailView(e.getMessage());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            presenter.prepareFailView(
                    "Spotify pause request was interrupted.");
        }
    }
}