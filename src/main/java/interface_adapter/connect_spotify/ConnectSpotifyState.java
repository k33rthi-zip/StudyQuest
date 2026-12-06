package interface_adapter.connect_spotify;

public class ConnectSpotifyState {

    private final String username;
    private final boolean connected;
    private final String error;

    public ConnectSpotifyState() {
        this("", false, "");
    }

    public ConnectSpotifyState(
            String username,
            boolean connected,
            String error) {

        this.username = username;
        this.connected = connected;
        this.error = error;
    }

    public String getUsername() {
        return username;
    }

    public boolean isConnected() {
        return connected;
    }

    public String getError() {
        return error;
    }
}