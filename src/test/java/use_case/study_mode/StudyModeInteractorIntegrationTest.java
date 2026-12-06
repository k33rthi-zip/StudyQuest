package use_case.study_mode;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import data_access.InMemoryStudySessionDataAccessObject;
import data_access.InMemoryViewAccountDataAccessObject;
import entity.*;
import java.util.ArrayList;
import interface_adapter.study_mode.StudyModeViewModel;
import interface_adapter.select_study_duration.*;
import interface_adapter.start_study_session.*;
import interface_adapter.quit_study_session.*;
import interface_adapter.complete_study_session.*;
import use_case.select_study_duration.*;
import use_case.start_study_session.*;
import use_case.quit_study_session.*;
import use_case.complete_study_session.*;
class StudyModeInteractorIntegrationTest {
    @Test
    void selectStartQuitAndRestart() {
        StudyModeViewModel model = new StudyModeViewModel();
        InMemoryStudySessionDataAccessObject dao = new InMemoryStudySessionDataAccessObject();
        new SelectDurationController(new SelectDurationInteractor(new SelectDurationPresenter(model))).execute(30);
        assertEquals(30, model.getState().getSelectedMinutes());
        StartStudySessionController start = new StartStudySessionController(new StartStudySessionInteractor(dao, new StartStudySessionPresenter(model)));
        start.execute("student", 30);
        assertTrue(model.getState().isSessionActive());
        assertTrue(dao.hasActiveSession("student"));
        assertNotNull(model.getState().getEndTime());
        new QuitStudySessionController(new QuitStudySessionInteractor(dao, new QuitStudySessionPresenter(model))).execute("student");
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
        User user = new User("student", "password", new StudyCharacter(100, new Wardrobe()), new ArrayList<>());
        InMemoryViewAccountDataAccessObject users = new InMemoryViewAccountDataAccessObject(user);
        dao.saveSession("student", new StudySession(25) {
            @Override public boolean isFinished() { return true; }
        });
        model.getState().setSessionActive(true);
        new CompleteSessionController(new CompleteStudySessionInteractor(dao, users, new CompleteSessionPresenter(model))).execute("student");
        assertEquals(105, user.getCharacter().getCoins());
        assertEquals(105, model.getState().getCoins());
        assertFalse(model.getState().isSessionActive());
        assertNotNull(model.getState().getCompletionMessage());
    }

}
