package usecase.stopstudymusic;

/**
 * Input boundary for the Stop Study Music use case.
 */
public interface StopStudyMusicInputBoundary {

  /**
   * Executes the Stop Study Music use case.
   *
   * @param inputData the input data for the use case
   */
  void execute(StopStudyMusicInputData inputData);
}