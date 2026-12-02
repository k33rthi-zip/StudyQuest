package use_case.generate_affirmation;

import java.io.IOException;

public class GenerateAffirmationInteractor implements GenerateAffirmationInputBoundary{
    public static final String FAILURE_MESSAGE =
            "Couldn't get an affirmation. Check your internet and try again!";

    private final GenerateAffirmationDataAccessInterface affirmationDataAccess;
    private final GenerateAffirmationOutputBoundary outputBoundary;

    public GenerateAffirmationInteractor(
            GenerateAffirmationDataAccessInterface affirmationDataAccess,
            GenerateAffirmationOutputBoundary outputBoundary) {
        this.affirmationDataAccess = affirmationDataAccess;
        this.outputBoundary = outputBoundary;
    }

    @Override
    public void execute() {
        try {
            final String affirmation = affirmationDataAccess.getRandomAffirmation();
            outputBoundary.prepareSuccessView(new GenerateAffirmationOutputData(affirmation));
        }
        catch (IOException ex) {
            outputBoundary.prepareFailView(FAILURE_MESSAGE);
        }
        catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            outputBoundary.prepareFailView(FAILURE_MESSAGE);
        }
    }
}
