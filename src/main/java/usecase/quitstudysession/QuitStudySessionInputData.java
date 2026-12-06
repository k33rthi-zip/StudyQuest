package usecase.quitstudysession;

/**
 * Input data for the Quit Study Session use case.
 */
public class QuitStudySessionInputData {

  private final String username;

  /**
   * Constructs a QuitStudySessionInputData.
   *
   * @param username the username of the user quitting the session
   */
  public QuitStudySessionInputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}