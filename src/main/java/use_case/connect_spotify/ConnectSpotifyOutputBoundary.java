package use_case.connect_spotify;

public interface ConnectSpotifyOutputBoundary {

    void prepareSuccessView(
            ConnectSpotifyOutputData outputData);

    void prepareFailView(
            String username, String errorMessage);
}