package usecase.playstudymusic;

/**
 * Input data for the Play Study Music use case.
 */
public class PlayStudyMusicInputData {

  private final String username;

  /**
   * Constructs a PlayStudyMusicInputData.
   *
   * @param username the username of the user who wants to play study music
   */
  public PlayStudyMusicInputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}