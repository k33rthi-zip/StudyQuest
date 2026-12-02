package use_case.generate_affirmation;
import java.io.IOException;

public interface GenerateAffirmationDataAccessInterface {
    /**
     * Gets one random affirmation.
     * @return the affirmation text
     * @throws IOException if the affirmation service cannot be reached or sends an invalid reply
     * @throws InterruptedException if the request is interrupted
     */
    String getRandomAffirmation() throws IOException, InterruptedException;
}
