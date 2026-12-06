package usecase.completestudysession;

import entity.StudySession;

/**
 * The data access interface for the Complete Study Session Use Case.
 */
public interface CompleteStudySessionDataAccessInterface {

  /**
   * Gets the study session of a student.
   *
   * @param username the username of the student
   * @return the student's study session
   */
  StudySession getSession(String username);
}