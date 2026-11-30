package data_access;

import java.time.Instant;

public class SpotifyCredentials {

    private final String accessToken;
    private final String refreshToken;
    private final Instant expiresAt;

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

    public boolean isExpired() {
        return !Instant.now().plusSeconds(30).isBefore(expiresAt);
    }
}