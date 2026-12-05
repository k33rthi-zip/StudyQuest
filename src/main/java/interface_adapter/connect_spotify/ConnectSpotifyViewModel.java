package interface_adapter.connect_spotify;

import java.util.ArrayList;
import java.util.List;

public class ConnectSpotifyViewModel {

    private ConnectSpotifyState state =
            new ConnectSpotifyState();

    private final List<ConnectSpotifyViewModelListener>
            listeners = new ArrayList<>();

    public ConnectSpotifyState getState() {
        return state;
    }

    public void setState(ConnectSpotifyState state) {
        this.state = state;
    }

    public void addListener(
            ConnectSpotifyViewModelListener listener) {

        listeners.add(listener);
    }

    public void firePropertyChanged() {

        for (ConnectSpotifyViewModelListener listener
                : listeners) {

            listener.stateChanged();
        }
    }
}