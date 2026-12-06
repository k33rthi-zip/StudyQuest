package use_case.generate_affirmation;

public interface GenerateAffirmationOutputBoundary {
    void prepareSuccessView(GenerateAffirmationOutputData outputData);

    void prepareFailView(String errorMessage);
}
