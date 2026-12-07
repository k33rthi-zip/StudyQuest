package usecase.stopstudymusic;

/**
 * Output boundary for the Stop Study Music use case.
 */
public interface StopStudyMusicOutputBoundary {

  /**
   * Prepares the success view for the Stop Study Music use case.
   *
   * @param outputData the output data describing the result
   */
  void prepareSuccessView(
      StopStudyMusicOutputData outputData);

  /**
   * Prepares the failure view for the Stop Study Music use case.
   *
   * @param error the explanation of the failure
   */
  void prepareFailView(String error);
}