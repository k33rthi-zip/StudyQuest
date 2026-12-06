package usecase.selectstudyduration;

import java.util.Set;

/**
 * Interactor for the Select Study Duration use case.
 */
public class SelectDurationInteractor implements SelectDurationInputBoundary {
  private static final Set<Integer> ALLOWED_DURATIONS =
      Set.of(15, 25, 30, 50, 60);

  private final SelectDurationOutputBoundary presenter;

  /**
   * Constructs a SelectDurationInteractor.
   *
   * @param presenter the output boundary used to present the result
   */
  public SelectDurationInteractor(
      SelectDurationOutputBoundary presenter) {
    this.presenter = presenter;
  }

  @Override
  public void execute(SelectDurationInputData inputData) {

    int selectedMinutes = inputData.getSelectedMinutes();

    if (!ALLOWED_DURATIONS.contains(selectedMinutes)) {
      presenter.prepareFailView(
          "Please select a valid study duration."
      );
      return;
    }

    SelectDurationOutputData outputData =
        new SelectDurationOutputData(selectedMinutes);

    presenter.prepareSuccessView(outputData);
  }

}