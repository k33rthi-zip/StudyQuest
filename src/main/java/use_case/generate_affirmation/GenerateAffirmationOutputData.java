package use_case.generate_affirmation;

public class GenerateAffirmationOutputData {
    private final String affirmation;
    public GenerateAffirmationOutputData(String affirmation) {
        this.affirmation = affirmation;
    }

    public String getAffirmation() {
        return affirmation;
    }
}
