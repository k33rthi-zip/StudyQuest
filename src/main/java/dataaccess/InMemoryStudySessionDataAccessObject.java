package dataaccess;

import entity.StudySession;
import java.util.HashMap;
import java.util.Map;
import usecase.completestudysession.CompleteStudySessionDataAccessInterface;
import usecase.quitstudysession.QuitStudySessionDataAccessInterface;
import usecase.startstudysession.StartStudySessionDataAccessInterface;

/**
 * In-memory data access for the study session use cases.
 */
public class InMemoryStudySessionDataAccessObject
    implements StartStudySessionDataAccessInterface,
    CompleteStudySessionDataAccessInterface,
    QuitStudySessionDataAccessInterface {

  private final Map<String, StudySession> sessions =
      new HashMap<>();

  @Override
  public boolean hasActiveSession(String username) {

    StudySession session = sessions.get(username);

    return session != null
        && session.getStatus().equals("In Progress");
  }

  @Override
  public void saveSession(
      String username, StudySession session) {

    sessions.put(username, session);
  }

  @Override
  public StudySession getSession(String username) {
    return sessions.get(username);
  }
}