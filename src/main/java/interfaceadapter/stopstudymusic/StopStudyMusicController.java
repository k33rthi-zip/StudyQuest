package interfaceadapter.stopstudymusic;

import usecase.stopstudymusic.StopStudyMusicInputBoundary;
import usecase.stopstudymusic.StopStudyMusicInputData;

/**
 * The controller for the Stop Study Music Use Case.
 */
public class StopStudyMusicController {

  private final StopStudyMusicInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Stop Study Music input boundary to call
   */
  public StopStudyMusicController(
      StopStudyMusicInputBoundary interactor) {

    this.interactor = interactor;
  }

  /**
   * Executes the stop study music use case.
   *
   * @param username the username of the student who wants to stop the music
   */
  public void execute(String username) {

    StopStudyMusicInputData inputData =
        new StopStudyMusicInputData(username);

    interactor.execute(inputData);
  }
}