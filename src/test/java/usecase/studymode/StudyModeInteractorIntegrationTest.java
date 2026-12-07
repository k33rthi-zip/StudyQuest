package usecase.studymode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dataaccess.InMemoryStudySessionDataAccessObject;
import dataaccess.InMemoryViewAccountDataAccessObject;
import entity.StudyCharacter;
import entity.StudySession;
import entity.User;
import entity.Wardrobe;
import interfaceadapter.completestudysession.CompleteSessionController;
import interfaceadapter.completestudysession.CompleteSessionPresenter;
import interfaceadapter.quitstudysession.QuitStudySessionController;
import interfaceadapter.quitstudysession.QuitStudySessionPresenter;
import interfaceadapter.selectstudyduration.SelectDurationController;
import interfaceadapter.selectstudyduration.SelectDurationPresenter;
import interfaceadapter.startstudysession.StartStudySessionController;
import interfaceadapter.startstudysession.StartStudySessionPresenter;
import interfaceadapter.studymode.StudyModeViewModel;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import usecase.completestudysession.CompleteStudySessionInteractor;
import usecase.quitstudysession.QuitStudySessionInteractor;
import usecase.selectstudyduration.SelectDurationInteractor;
import usecase.startstudysession.StartStudySessionInteractor;

class StudyModeInteractorIntegrationTest {

  @Test
  void selectStartQuitAndRestart() {
    StudyModeViewModel model = new StudyModeViewModel();
    InMemoryStudySessionDataAccessObject dao = new InMemoryStudySessionDataAccessObject();
    new SelectDurationController(
        new SelectDurationInteractor(new SelectDurationPresenter(model))).execute(30);
    assertEquals(30, model.getState().getSelectedMinutes());
    StartStudySessionController start = new StartStudySessionController(
        new StartStudySessionInteractor(dao, new StartStudySessionPresenter(model)));
    start.execute("student", 30);
    assertTrue(model.getState().isSessionActive());
    assertTrue(dao.hasActiveSession("student"));
    assertNotNull(model.getState().getEndTime());
    new QuitStudySessionController(
        new QuitStudySessionInteractor(dao, new QuitStudySessionPresenter(model)))
        .execute("student");
    assertFalse(model.getState().isSessionActive());
    assertFalse(dao.hasActiveSession("student"));
    assertEquals(0, dao.getSession("student").earnCoin());
    start.execute("student", 15);
    assertTrue(model.getState().isSessionActive());
    assertEquals(15, dao.getSession("student").getPlannedMinutes());
  }

  @Test
  void completionUpdatesRealUserAndViewModel() {
    StudyModeViewModel model = new StudyModeViewModel();
    InMemoryStudySessionDataAccessObject dao = new InMemoryStudySessionDataAccessObject();
    User user = new User(
        "student",
        "password",
        new StudyCharacter(100, new Wardrobe()),
        new ArrayList<>());
    InMemoryViewAccountDataAccessObject users = new InMemoryViewAccountDataAccessObject(user);
    dao.saveSession("student", new StudySession(25) {
      @Override
      public boolean isFinished() {
        return true;
      }
    });
    model.getState().setSessionActive(true);
    new CompleteSessionController(
        new CompleteStudySessionInteractor(dao, users, new CompleteSessionPresenter(model)))
        .execute("student");
    assertEquals(105, user.getCharacter().getCoins());
    assertEquals(105, model.getState().getCoins());
    assertFalse(model.getState().isSessionActive());
    assertNotNull(model.getState().getCompletionMessage());
  }
}