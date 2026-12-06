package dataaccess;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import usecase.connectspotify.ConnectSpotifyDataAccessInterface;
import usecase.playstudymusic.PlayStudyMusicDataAccessInterface;
import usecase.stopstudymusic.StopStudyMusicDataAccessInterface;

/**
 * Talks to Spotify to connect a user's account and to play or pause music for them.
 */
public class SpotifyDataAccessObject
    implements PlayStudyMusicDataAccessInterface,
    StopStudyMusicDataAccessInterface,
    ConnectSpotifyDataAccessInterface {

  private final SpotifyAuthService authService;
  private final HttpClient httpClient;
  private final Map<String, SpotifyCredentials> userCredentials;

  /**
   * Constructs a SpotifyDataAccessObject with no connected users.
   */
  public SpotifyDataAccessObject() {
    this.authService = new SpotifyAuthService();
    this.httpClient = HttpClient.newHttpClient();
    this.userCredentials = new ConcurrentHashMap<>();
  }

  /**
   * Logs the given user in to Spotify and remembers their credentials.
   *
   * @param username the user to connect
   * @throws Exception if the username is invalid or the Spotify login fails
   */
  public void connectSpotify(String username) throws Exception {

    if (username == null || username.isBlank()) {
      throw new IllegalArgumentException("Invalid username.");
    }

    SpotifyCredentials credentials =
        authService.authenticate();

    userCredentials.put(username, credentials);
  }

  /**
   * Checks whether the given user has connected their Spotify account.
   *
   * @param username the user to check
   * @return true if the user is connected, false otherwise
   */
  public boolean isConnected(String username) {
    return username != null
        && userCredentials.containsKey(username);
  }

  private synchronized String getValidAccessToken(String username)
      throws IOException, InterruptedException {

    if (!isConnected(username)) {
      throw new IOException(
          "Please connect your Spotify account first.");
    }

    SpotifyCredentials credentials =
        userCredentials.get(username);

    if (credentials.isExpired()) {

      credentials =
          authService.refreshAccessToken(credentials);

      userCredentials.put(username, credentials);
    }

    return credentials.getAccessToken();
  }

  private void sendPlaybackRequest(
      String username,
      String endpoint,
      String requestBody)
      throws IOException, InterruptedException {

    String accessToken = getValidAccessToken(username);

    HttpRequest.Builder builder = HttpRequest.newBuilder()
        .uri(URI.create(SpotifyConfig.API_URL + endpoint))
        .timeout(Duration.ofSeconds(15))
        .header("Authorization", "Bearer " + accessToken);

    if (requestBody == null) {
      builder.PUT(HttpRequest.BodyPublishers.noBody());
    } else {
      builder.header("Content-Type", "application/json")
          .PUT(HttpRequest.BodyPublishers
              .ofString(requestBody));
    }

    HttpResponse<String> response = httpClient.send(
        builder.build(),
        HttpResponse.BodyHandlers.ofString());

    switch (response.statusCode()) {

      case 204:
      case 200:
        return;

      case 401:
        throw new IOException(
            "Spotify authorization expired or is invalid.");

      case 403:
        throw new IOException(
            "Spotify playback requires an authorized "
                + "Premium account with playback permission.");

      case 404:
        throw new IOException(
            "Spotify playback device not found. "
                + "Please open Spotify on your device.");

      case 429:
        throw new IOException(
            "Too many Spotify requests. Try again later.");

      default:
        throw new IOException(
            "Spotify playback request failed. Status: "
                + response.statusCode());
    }
  }

  /**
   * Starts playing the given playlist on the user's Spotify account.
   *
   * @param username    the user whose account will play the playlist
   * @param playlistUri the Spotify URI of the playlist to play
   * @throws IOException          if the Spotify request fails
   * @throws InterruptedException if the request is interrupted
   */
  public void playPlaylist(String username, String playlistUri)
      throws IOException, InterruptedException {

    JsonObject requestBody = new JsonObject();

    requestBody.addProperty("context_uri", playlistUri);

    sendPlaybackRequest(
        username,
        "/me/player/play",
        requestBody.toString());
  }

  @Override
  public void pausePlayback(String username)
      throws IOException, InterruptedException {

    sendPlaybackRequest(
        username,
        "/me/player/pause",
        null);
  }
}