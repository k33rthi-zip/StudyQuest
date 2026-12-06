package usecase.startstudysession;

import entity.StudySession;

/**
 * Data access interface for the Start Study Session use case.
 */
public interface StartStudySessionDataAccessInterface {

  /**
   * Checks whether the given user already has an active study session.
   *
   * @param username the username to check
   * @return true if the user has an active session, false otherwise
   */
  boolean hasActiveSession(String username);

  /**
   * Saves the study session for the given user.
   *
   * @param username the username of the session's owner
   * @param session the study session to save
   */
  void saveSession(String username, StudySession session);
}