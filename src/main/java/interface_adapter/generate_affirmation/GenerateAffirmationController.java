package interface_adapter.generate_affirmation;

import use_case.generate_affirmation.GenerateAffirmationInputBoundary;

public class GenerateAffirmationController {

    private final GenerateAffirmationInputBoundary interactor;

    public GenerateAffirmationController(GenerateAffirmationInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute() {
        interactor.execute();
    }
}
