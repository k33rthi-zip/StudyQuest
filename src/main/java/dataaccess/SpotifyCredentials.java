package dataaccess;

import java.time.Instant;

/**
 * The tokens Spotify gives the app after a login, and when they expire.
 */
public class SpotifyCredentials {

  private final String accessToken;
  private final String refreshToken;
  private final Instant expiresAt;

  /**
   * Constructs a SpotifyCredentials.
   *
   * @param accessToken  the token used to call the Spotify API
   * @param refreshToken the token used to get a new access token
   * @param expiresIn    the number of seconds until the access token expires
   */
  public SpotifyCredentials(String accessToken,
                            String refreshToken,
                            int expiresIn) {
    this.accessToken = accessToken;
    this.refreshToken = refreshToken;
    this.expiresAt = Instant.now().plusSeconds(expiresIn);
  }

  public String getAccessToken() {
    return accessToken;
  }

  public String getRefreshToken() {
    return refreshToken;
  }

  /**
   * Checks whether the access token has expired, or will within 30 seconds.
   *
   * @return true if the access token should be refreshed, false otherwise
   */
  public boolean isExpired() {
    return !Instant.now().plusSeconds(30).isBefore(expiresAt);
  }
}