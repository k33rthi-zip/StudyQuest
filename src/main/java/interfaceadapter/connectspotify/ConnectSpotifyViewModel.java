package interfaceadapter.connectspotify;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Connect Spotify screen.
 */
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

  /**
   * Registers a listener to be told when the state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(
      ConnectSpotifyViewModelListener listener) {

    listeners.add(listener);
  }

  /**
   * Tells every listener that the state has changed.
   */
  public void firePropertyChanged() {

    for (ConnectSpotifyViewModelListener listener
        : listeners) {

      listener.stateChanged();
    }
  }
}