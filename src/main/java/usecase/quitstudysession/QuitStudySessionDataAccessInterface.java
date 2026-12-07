package usecase.quitstudysession;

import entity.StudySession;

/**
 * Data access interface for the Quit Study Session use case.
 */
public interface QuitStudySessionDataAccessInterface {

  /**
   * Returns the study session belonging to the given user.
   *
   * @param username the username of the session's owner
   * @return the user's study session
   */
  StudySession getSession(String username);
}