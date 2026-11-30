package data_access;
import java.net.URI;
import java.net.URLEncoder;
import java.awt.Desktop;
import java.io.IOException;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.net.http.HttpClient;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.net.InetSocketAddress;
import java.net.URLDecoder;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class SpotifyAuthService {

    private final HttpClient httpClient;
    private final SecureRandom secureRandom;

    public SpotifyAuthService() {
        this.httpClient = HttpClient.newHttpClient();
        this.secureRandom = new SecureRandom();
    }

    private String generateRandomString() {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    private String generateCodeChallenge(String codeVerifier) {
        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    codeVerifier.getBytes(StandardCharsets.US_ASCII));

            return Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(hash);

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(
                    "Unable to generate PKCE code challenge", e);
        }
    }
    private String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
    private String buildAuthorizationUrl(String codeChallenge,
                                         String state) {

        return SpotifyConfig.AUTH_URL
                + "?client_id=" + encode(SpotifyConfig.CLIENT_ID)
                + "&response_type=code"
                + "&redirect_uri=" + encode(SpotifyConfig.REDIRECT_URI)
                + "&scope=" + encode(SpotifyConfig.SCOPES)
                + "&code_challenge_method=S256"
                + "&code_challenge=" + encode(codeChallenge)
                + "&state=" + encode(state);
    }
    private void openBrowser(String authorizationUrl)
            throws IOException {

        if (!Desktop.isDesktopSupported()
                || !Desktop.getDesktop().isSupported(
                Desktop.Action.BROWSE)) {

            throw new IOException(
                    "Unable to open the default browser.");
        }

        Desktop.getDesktop().browse(
                URI.create(authorizationUrl));
    }
    private Map<String, String> parseQuery(String query) {

        Map<String, String> parameters = new HashMap<>();

        if (query == null) {
            return parameters;
        }

        for (String parameter : query.split("&")) {

            String[] pair = parameter.split("=", 2);

            if (pair.length == 2) {
                parameters.put(
                        URLDecoder.decode(
                                pair[0], StandardCharsets.UTF_8),
                        URLDecoder.decode(
                                pair[1], StandardCharsets.UTF_8)
                );
            }
        }

        return parameters;
    }
    private void sendBrowserResponse(HttpExchange exchange,
                                     String message,
                                     int statusCode)
            throws IOException {

        byte[] response =
                message.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", "text/plain; charset=UTF-8");

        exchange.sendResponseHeaders(
                statusCode, response.length);

        try (var output = exchange.getResponseBody()) {
            output.write(response);
        }
    }
    private String requestAuthorizationCode(
            String authorizationUrl,
            String expectedState) throws Exception {

        CompletableFuture<String> authorizationCode =
                new CompletableFuture<>();

        HttpServer server = HttpServer.create(
                new InetSocketAddress("127.0.0.1", 8888), 0);

        server.createContext("/callback", exchange -> {

            try {
                Map<String, String> parameters =
                        parseQuery(exchange.getRequestURI()
                                .getRawQuery());

                String returnedState = parameters.get("state");

                if (!expectedState.equals(returnedState)) {

                    sendBrowserResponse(exchange,
                            "Invalid authorization state.", 400);

                    return;
                }

                if (parameters.containsKey("error")) {

                    sendBrowserResponse(exchange,
                            "Spotify authorization was denied.", 400);

                    authorizationCode.completeExceptionally(
                            new IOException(
                                    "Spotify authorization denied."));

                    return;
                }

                String code = parameters.get("code");

                if (code == null || code.isBlank()) {

                    sendBrowserResponse(exchange,
                            "Authorization code missing.", 400);

                    return;
                }

                sendBrowserResponse(exchange,
                        "Spotify authorization received! "
                                + "You can return to StudyQuest.", 200);

                authorizationCode.complete(code);

            } catch (Exception e) {
                authorizationCode.completeExceptionally(e);

            } finally {
                exchange.close();
            }
        });

        server.start();

        try {
            openBrowser(authorizationUrl);

            return authorizationCode.get(
                    120, TimeUnit.SECONDS);

        } finally {
            server.stop(0);
        }
    }
    private JsonObject requestTokens(String requestBody)
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(SpotifyConfig.TOKEN_URL))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type",
                        "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers
                        .ofString(requestBody))
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Spotify token request failed. Status: "
                            + response.statusCode());
        }

        return JsonParser.parseString(response.body())
                .getAsJsonObject();
    }
    private SpotifyCredentials exchangeAuthorizationCode(
            String code,
            String codeVerifier)
            throws IOException, InterruptedException {

        String requestBody =
                "grant_type=authorization_code"
                        + "&client_id=" + encode(SpotifyConfig.CLIENT_ID)
                        + "&code=" + encode(code)
                        + "&redirect_uri=" + encode(SpotifyConfig.REDIRECT_URI)
                        + "&code_verifier=" + encode(codeVerifier);

        JsonObject response = requestTokens(requestBody);

        return new SpotifyCredentials(
                response.get("access_token").getAsString(),
                response.get("refresh_token").getAsString(),
                response.get("expires_in").getAsInt()
        );
    }
    public SpotifyCredentials refreshAccessToken(
            SpotifyCredentials credentials)
            throws IOException, InterruptedException {

        String requestBody =
                "grant_type=refresh_token"
                        + "&refresh_token="
                        + encode(credentials.getRefreshToken())
                        + "&client_id="
                        + encode(SpotifyConfig.CLIENT_ID);

        JsonObject response = requestTokens(requestBody);

        String refreshToken = credentials.getRefreshToken();

        if (response.has("refresh_token")
                && !response.get("refresh_token").isJsonNull()) {

            refreshToken = response.get("refresh_token")
                    .getAsString();
        }

        return new SpotifyCredentials(
                response.get("access_token").getAsString(),
                refreshToken,
                response.get("expires_in").getAsInt()
        );
    }
    public SpotifyCredentials authenticate() throws Exception {

        String codeVerifier = generateRandomString();

        String codeChallenge =
                generateCodeChallenge(codeVerifier);

        String state = generateRandomString();

        String authorizationUrl =
                buildAuthorizationUrl(codeChallenge, state);

        String authorizationCode =
                requestAuthorizationCode(
                        authorizationUrl, state);

        return exchangeAuthorizationCode(
                authorizationCode, codeVerifier);
    }
}