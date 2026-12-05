package use_case.connect_spotify;

public class ConnectSpotifyInputData {

    private final String username;

    public ConnectSpotifyInputData(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
