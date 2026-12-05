package use_case.connect_spotify;

public interface ConnectSpotifyInputBoundary {

    void execute(ConnectSpotifyInputData inputData);

    void refreshConnectionStatus(
            ConnectSpotifyInputData inputData);
}