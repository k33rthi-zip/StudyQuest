package data_access;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import use_case.generate_affirmation.GenerateAffirmationDataAccessInterface;

/**
 * getting random affirmations from https://www.affirmations.dev
 * API doesn't need a key; replies with a JSON line
 */
public class AffirmationDataAccessObject implements GenerateAffirmationDataAccessInterface{

    private static final String API_URL = "https://www.affirmations.dev/";
    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    private final HttpClient httpClient;
    private final URI apiUri;

    public AffirmationDataAccessObject() {
        this(API_URL);
    }

    /**
     * using a different address for the API so that tests can run without internet.
     * @param apiUrl the address to send requests to
     */
    public AffirmationDataAccessObject(String apiUrl) {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(TIMEOUT)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        this.apiUri = URI.create(apiUrl);
    }

    @Override
    public String getRandomAffirmation() throws IOException, InterruptedException {
        final HttpRequest request = HttpRequest.newBuilder()
                .uri(apiUri)
                .timeout(TIMEOUT)
                .header("Accept", "application/json")
                .GET()
                .build();

        final HttpResponse<String> response = httpClient.send(
                request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Affirmation request failed. Status: " + response.statusCode());
        }

        return parseAffirmation(response.body());
    }

    private static String parseAffirmation(String body) throws IOException {
        try {
            final JsonElement root = JsonParser.parseString(body);

            if (root.isJsonObject()) {
                final JsonElement value = root.getAsJsonObject().get("affirmation");

                if (value != null && value.isJsonPrimitive() && !value.getAsString().isBlank()) {
                    return value.getAsString().trim();
                }
            }
        }
        catch (JsonParseException ex) {
            throw new IOException("The affirmation service sent an unreadable reply.", ex);
        }

        throw new IOException("The affirmation service sent no affirmation.");
    }
}