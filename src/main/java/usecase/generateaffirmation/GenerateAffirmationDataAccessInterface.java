package usecase.generateaffirmation;

import java.io.IOException;

/**
 * The data access interface for the Generate Affirmation Use Case.
 */
public interface GenerateAffirmationDataAccessInterface {
  /**
   * Gets one random affirmation.
   *
   * @return the affirmation text
   * @throws IOException          if the affirmation service cannot be reached or sends an
   *                              invalid reply
   * @throws InterruptedException if the request is interrupted
   */
  String getRandomAffirmation() throws IOException, InterruptedException;
}