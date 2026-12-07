package usecase.startstudysession;

import entity.StudySession;
import java.util.Set;

/**
 * Interactor for the Start Study Session use case.
 */
public class StartStudySessionInteractor
    implements StartStudySessionInputBoundary {

  private static final Set<Integer> ALLOWED_DURATIONS =
      Set.of(15, 25, 30, 50, 60);

  private final StartStudySessionDataAccessInterface dataAccess;
  private final StartStudySessionOutputBoundary presenter;

  /**
   * Constructs a StartStudySessionInteractor.
   *
   * @param dataAccess the data access object used to check and save study sessions
   * @param presenter the output boundary used to present the result
   */
  public StartStudySessionInteractor(
      StartStudySessionDataAccessInterface dataAccess,
      StartStudySessionOutputBoundary presenter) {

    this.dataAccess = dataAccess;
    this.presenter = presenter;
  }

  @Override
  public void execute(StartStudySessionInputData inputData) {

    String username = inputData.getUsername();
    int plannedMinutes = inputData.getPlannedMinutes();

    if (username == null || username.isBlank()) {
      presenter.prepareFailView(
          "You must be logged in to study."
      );
      return;
    }

    if (!ALLOWED_DURATIONS.contains(plannedMinutes)) {
      presenter.prepareFailView(
          "Invalid study duration."
      );
      return;
    }

    if (dataAccess.hasActiveSession(username)) {
      presenter.prepareFailView(
          "You already have an active study session."
      );
      return;
    }

    StudySession session = new StudySession(plannedMinutes);

    dataAccess.saveSession(username, session);

    StartStudySessionOutputData outputData =
        new StartStudySessionOutputData(
            session.getPlannedMinutes(),
            session.getRemainingSeconds(),
            session.getStartTime().plusSeconds(
                session.getPlannedMinutes() * 60L
            )
        );

    presenter.prepareSuccessView(outputData);
  }
}