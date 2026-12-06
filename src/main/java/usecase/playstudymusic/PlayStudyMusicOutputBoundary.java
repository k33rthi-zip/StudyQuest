package usecase.playstudymusic;

/**
 * Output boundary for the Play Study Music use case.
 */
public interface PlayStudyMusicOutputBoundary {

  /**
   * Prepares the success view for the Play Study Music use case.
   *
   * @param outputData the output data describing the result
   */
  void prepareSuccessView(
      PlayStudyMusicOutputData outputData);

  /**
   * Prepares the failure view for the Play Study Music use case.
   *
   * @param error the explanation of the failure
   */
  void prepareFailView(String error);
}