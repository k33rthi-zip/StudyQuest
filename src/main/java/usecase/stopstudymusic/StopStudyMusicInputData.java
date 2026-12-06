package usecase.stopstudymusic;

/**
 * Input data for the Stop Study Music use case.
 */
public class StopStudyMusicInputData {

  private final String username;

  /**
   * Constructs a StopStudyMusicInputData.
   *
   * @param username the username of the user who wants to stop the study music
   */
  public StopStudyMusicInputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}