package interfaceadapter.playstudymusic;

import usecase.playstudymusic.PlayStudyMusicInputBoundary;
import usecase.playstudymusic.PlayStudyMusicInputData;

/**
 * The controller for the Play Study Music Use Case.
 */
public class PlayStudyMusicController {

  private final PlayStudyMusicInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the Play Study Music input boundary to call
   */
  public PlayStudyMusicController(
      PlayStudyMusicInputBoundary interactor) {

    this.interactor = interactor;
  }

  /**
   * Executes the play study music use case.
   *
   * @param username the username of the student who wants to play music
   */
  public void execute(String username) {

    PlayStudyMusicInputData inputData =
        new PlayStudyMusicInputData(username);

    interactor.execute(inputData);
  }
}