package use_case.connect_spotify;

public class ConnectSpotifyInteractor
        implements ConnectSpotifyInputBoundary {

    private final ConnectSpotifyDataAccessInterface
            spotifyDataAccessObject;

    private final ConnectSpotifyOutputBoundary presenter;

    public ConnectSpotifyInteractor(
            ConnectSpotifyDataAccessInterface spotifyDataAccessObject,
            ConnectSpotifyOutputBoundary presenter) {

        this.spotifyDataAccessObject = spotifyDataAccessObject;
        this.presenter = presenter;
    }

    @Override
    public void execute(ConnectSpotifyInputData inputData) {

        String username = inputData.getUsername();

        if (username == null || username.isBlank()) {
            presenter.prepareFailView(
                    username,
                    "You must be logged in.");
            return;
        }

        try {
            if (!spotifyDataAccessObject.isConnected(username)) {
                spotifyDataAccessObject.connectSpotify(username);
            }

            if (!spotifyDataAccessObject.isConnected(username)) {
                presenter.prepareFailView(
                        username,
                        "Spotify connection was not completed.");
                return;
            }

            ConnectSpotifyOutputData outputData =
                    new ConnectSpotifyOutputData(username, true);

            presenter.prepareSuccessView(outputData);

        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();

            presenter.prepareFailView(
                    username,
                    "Spotify connection was interrupted.");

        } catch (Exception exception) {

            presenter.prepareFailView(
                    username,
                    "Unable to connect Spotify. Please try again.");
        }
    }

    @Override
    public void refreshConnectionStatus(
            ConnectSpotifyInputData inputData) {

        String username = inputData.getUsername();

        if (username == null || username.isBlank()) {
            presenter.prepareFailView(
                    username,
                    "You must be logged in.");
            return;
        }

        boolean connected =
                spotifyDataAccessObject.isConnected(username);

        ConnectSpotifyOutputData outputData =
                new ConnectSpotifyOutputData(username, connected);

        presenter.prepareSuccessView(outputData);
    }
}