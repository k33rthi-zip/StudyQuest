package usecase.completestudysession;

/**
 * The input data for the Complete Study Session Use Case.
 */
public class CompleteStudySessionInputData {

  private final String username;

  /**
   * Creates the input data.
   *
   * @param username the username of the student who finished the session
   */
  public CompleteStudySessionInputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}