package use_case.play_study_music;

import java.io.IOException;

public class PlayStudyMusicInteractor
        implements PlayStudyMusicInputBoundary {

    private final PlayStudyMusicDataAccessInterface spotifyDAO;

    private final PlayStudyMusicOutputBoundary presenter;

    private final String playlistUri;

    public PlayStudyMusicInteractor(
            PlayStudyMusicDataAccessInterface spotifyDAO,
            PlayStudyMusicOutputBoundary presenter,
            String playlistUri) {

        this.spotifyDAO = spotifyDAO;
        this.presenter = presenter;
        this.playlistUri = playlistUri;
    }

    @Override
    public void execute(PlayStudyMusicInputData inputData) {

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
            spotifyDAO.playPlaylist(username, playlistUri);

            PlayStudyMusicOutputData outputData =
                    new PlayStudyMusicOutputData(true);

            presenter.prepareSuccessView(outputData);

        } catch (IOException e) {
            presenter.prepareFailView(e.getMessage());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            presenter.prepareFailView(
                    "Spotify playback request was interrupted.");
        }
    }
}