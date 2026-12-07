package dataaccess;

/**
 * Configuration values for talking to the Spotify API.
 */
public final class SpotifyConfig {

  public static final String CLIENT_ID =
      "71250d219e754ca491229095a1dbdd73";

  public static final String REDIRECT_URI =
      "http://127.0.0.1:8888/callback";

  public static final String AUTH_URL =
      "https://accounts.spotify.com/authorize";

  public static final String TOKEN_URL =
      "https://accounts.spotify.com/api/token";

  public static final String API_URL =
      "https://api.spotify.com/v1";

  public static final String SCOPES =
      "user-read-playback-state "
          + "user-modify-playback-state";

  private SpotifyConfig() {
  }
}