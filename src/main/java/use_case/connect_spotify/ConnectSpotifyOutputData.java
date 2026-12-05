package use_case.connect_spotify;

public class ConnectSpotifyOutputData {

    private final String username;
    private final boolean connected;

    public ConnectSpotifyOutputData(
            String username, boolean connected) {

        this.username = username;
        this.connected = connected;
    }

    public String getUsername() {
        return username;
    }

    public boolean isConnected() {
        return connected;
    }
}