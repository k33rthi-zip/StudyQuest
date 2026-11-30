package use_case.connect_spotify;

public interface ConnectSpotifyDataAccessInterface {

    void connectSpotify(String username) throws Exception;

    boolean isConnected(String username);
}