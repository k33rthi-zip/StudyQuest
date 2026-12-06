package interfaceadapter.connectspotify;

import usecase.connectspotify.ConnectSpotifyInputBoundary;
import usecase.connectspotify.ConnectSpotifyInputData;

/**
 * The controller for the Connect Spotify Use Case.
 */
public class ConnectSpotifyController {

  private final ConnectSpotifyInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Connect Spotify input boundary to call
   */
  public ConnectSpotifyController(
      ConnectSpotifyInputBoundary interactor) {

    this.interactor = interactor;
  }

  /**
   * Executes the connect Spotify use case.
   *
   * @param username the username of the student connecting Spotify
   */
  public void execute(String username) {

    ConnectSpotifyInputData inputData =
        new ConnectSpotifyInputData(username);

    interactor.execute(inputData);
  }

  /**
   * Refreshes whether the student's Spotify account is connected.
   *
   * @param username the username of the student whose connection status is checked
   */
  public void refreshConnectionStatus(String username) {

    ConnectSpotifyInputData inputData =
        new ConnectSpotifyInputData(username);

    interactor.refreshConnectionStatus(inputData);
  }
}