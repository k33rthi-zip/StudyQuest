package usecase.playstudymusic;

/**
 * Input boundary for the Play Study Music use case.
 */
public interface PlayStudyMusicInputBoundary {

  /**
   * Executes the Play Study Music use case.
   *
   * @param inputData the input data for the use case
   */
  void execute(PlayStudyMusicInputData inputData);
}