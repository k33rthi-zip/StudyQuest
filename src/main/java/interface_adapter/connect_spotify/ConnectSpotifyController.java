package interface_adapter.connect_spotify;

import use_case.connect_spotify.ConnectSpotifyInputBoundary;
import use_case.connect_spotify.ConnectSpotifyInputData;

public class ConnectSpotifyController {

    private final ConnectSpotifyInputBoundary interactor;

    public ConnectSpotifyController(
            ConnectSpotifyInputBoundary interactor) {

        this.interactor = interactor;
    }

    public void execute(String username) {

        ConnectSpotifyInputData inputData =
                new ConnectSpotifyInputData(username);

        interactor.execute(inputData);
    }

    public void refreshConnectionStatus(String username) {

        ConnectSpotifyInputData inputData =
                new ConnectSpotifyInputData(username);

        interactor.refreshConnectionStatus(inputData);
    }
}