package usecase.generateaffirmation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import interfaceadapter.generateaffirmation.AffirmationState;
import interfaceadapter.generateaffirmation.AffirmationViewModel;
import interfaceadapter.generateaffirmation.GenerateAffirmationController;
import interfaceadapter.generateaffirmation.GenerateAffirmationPresenter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Generate Affirmation use case.
 * Each class is tested on its own: the interactor, the presenter, the controller and the view
 * model. The data access object is always a stand-in, so no internet or API is involved.
 */
class GenerateAffirmationInteractorTest {

  /** Records what the interactor told the presenter. */
  private static final class RecordingPresenter implements GenerateAffirmationOutputBoundary {
    private final List<String> successes = new ArrayList<>();
    private final List<String> failures = new ArrayList<>();

    @Override
    public void prepareSuccessView(GenerateAffirmationOutputData outputData) {
      successes.add(outputData.getAffirmation());
    }

    @Override
    public void prepareFailView(String errorMessage) {
      failures.add(errorMessage);
    }
  }

  // ---------------------------------------------------------------- interactor

  @Test
  void interactor_success_affirmationIsPassedToThePresenter() {
    RecordingPresenter presenter = new RecordingPresenter();
    GenerateAffirmationInputBoundary interactor = new GenerateAffirmationInteractor(
        () -> "You are doing great, keep it up!", presenter);

    interactor.execute();

    assertEquals(1, presenter.successes.size());
    assertEquals("You are doing great, keep it up!", presenter.successes.get(0));
    assertTrue(presenter.failures.isEmpty());
  }

  @Test
  void interactor_ioException_presenterGetsTheFailureMessage() {
    RecordingPresenter presenter = new RecordingPresenter();
    GenerateAffirmationInputBoundary interactor = new GenerateAffirmationInteractor(
        () -> {
          throw new IOException("no internet");
        }, presenter);

    interactor.execute();

    assertEquals(1, presenter.failures.size());
    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, presenter.failures.get(0));
    assertTrue(presenter.successes.isEmpty());
  }

  @Test
  void interactor_interrupted_presenterGetsFailureAndInterruptFlagIsRestored() {
    RecordingPresenter presenter = new RecordingPresenter();
    GenerateAffirmationInputBoundary interactor = new GenerateAffirmationInteractor(
        () -> {
          throw new InterruptedException("stopped");
        }, presenter);

    interactor.execute();

    assertEquals(1, presenter.failures.size());
    assertEquals(GenerateAffirmationInteractor.FAILURE_MESSAGE, presenter.failures.get(0));
    assertTrue(presenter.successes.isEmpty());
    // Thread.interrupted() reads the flag AND clears it, so later tests are not affected.
    assertTrue(Thread.interrupted(), "the interrupt flag should be set again");
  }

  @Test
  void interactor_eachExecuteAsksTheDataAccessObjectAgain() {
    RecordingPresenter presenter = new RecordingPresenter();
    AtomicInteger calls = new AtomicInteger();
    GenerateAffirmationInputBoundary interactor = new GenerateAffirmationInteractor(
        () -> "Affirmation " + calls.incrementAndGet(), presenter);

    interactor.execute();
    interactor.execute();

    assertEquals(2, calls.get());
    assertEquals(List.of("Affirmation 1", "Affirmation 2"), presenter.successes);
  }

  @Test
  void interactor_failureThenSuccess_secondRunStillWorks() {
    RecordingPresenter presenter = new RecordingPresenter();
    AtomicInteger calls = new AtomicInteger();
    GenerateAffirmationInputBoundary interactor = new GenerateAffirmationInteractor(
        () -> {
          if (calls.incrementAndGet() == 1) {
            throw new IOException("temporary problem");
          }
          return "Back again!";
        }, presenter);

    interactor.execute();
    interactor.execute();

    assertEquals(1, presenter.failures.size());
    assertEquals(List.of("Back again!"), presenter.successes);
  }

  @Test
  void interactor_failureMessage_tellsTheUserWhatToDo() {
    assertEquals("Couldn't get an affirmation. Check your internet and try again!",
        GenerateAffirmationInteractor.FAILURE_MESSAGE);
  }

  @Test
  void outputData_exposesTheAffirmation() {
    assertEquals("Be proud of yourself.",
        new GenerateAffirmationOutputData("Be proud of yourself.").getAffirmation());
  }

  // ----------------------------------------------------------------- presenter

  @Test
  void presenter_success_setsTheAffirmationClearsTheErrorAndNotifiesTheView() {
    AffirmationViewModel viewModel = new AffirmationViewModel();
    viewModel.getState().setError("old error");
    AtomicInteger notifications = new AtomicInteger();
    viewModel.addListener(notifications::incrementAndGet);
    GenerateAffirmationPresenter presenter = new GenerateAffirmationPresenter(viewModel);

    presenter.prepareSuccessView(new GenerateAffirmationOutputData("You can do hard things."));

    assertEquals("You can do hard things.", viewModel.getState().getAffirmation());
    assertEquals("", viewModel.getState().getError());
    assertEquals(1, notifications.get());
  }

  @Test
  void presenter_fail_setsTheErrorKeepsTheLastAffirmationAndNotifiesTheView() {
    AffirmationViewModel viewModel = new AffirmationViewModel();
    viewModel.getState().setAffirmation("Still on screen");
    AtomicInteger notifications = new AtomicInteger();
    viewModel.addListener(notifications::incrementAndGet);
    GenerateAffirmationPresenter presenter = new GenerateAffirmationPresenter(viewModel);

    presenter.prepareFailView("Something broke");

    assertEquals("Something broke", viewModel.getState().getError());
    assertEquals("Still on screen", viewModel.getState().getAffirmation());
    assertEquals(1, notifications.get());
  }

  @Test
  void presenter_successAfterFailure_clearsTheErrorMessage() {
    AffirmationViewModel viewModel = new AffirmationViewModel();
    GenerateAffirmationPresenter presenter = new GenerateAffirmationPresenter(viewModel);

    presenter.prepareFailView("Something broke");
    presenter.prepareSuccessView(new GenerateAffirmationOutputData("Fresh start."));

    assertEquals("", viewModel.getState().getError());
    assertEquals("Fresh start.", viewModel.getState().getAffirmation());
  }

  @Test
  void presenter_secondSuccess_replacesThePreviousAffirmation() {
    AffirmationViewModel viewModel = new AffirmationViewModel();
    GenerateAffirmationPresenter presenter = new GenerateAffirmationPresenter(viewModel);

    presenter.prepareSuccessView(new GenerateAffirmationOutputData("First"));
    presenter.prepareSuccessView(new GenerateAffirmationOutputData("Second"));

    assertEquals("Second", viewModel.getState().getAffirmation());
  }

  // ---------------------------------------------------------------- controller

  @Test
  void controller_execute_callsTheInteractorOncePerClick() {
    AtomicInteger executions = new AtomicInteger();
    GenerateAffirmationController controller =
        new GenerateAffirmationController(executions::incrementAndGet);

    controller.execute();
    assertEquals(1, executions.get());

    controller.execute();
    assertEquals(2, executions.get());
  }

  // ------------------------------------------------- view model and state

  @Test
  void state_startsWithNoAffirmationAndNoError() {
    AffirmationState state = new AffirmationState();

    assertEquals("", state.getAffirmation());
    assertEquals("", state.getError());
  }

  @Test
  void viewModel_firePropertyChanged_notifiesEveryListener() {
    AffirmationViewModel viewModel = new AffirmationViewModel();
    AtomicInteger first = new AtomicInteger();
    AtomicInteger second = new AtomicInteger();
    viewModel.addListener(first::incrementAndGet);
    viewModel.addListener(second::incrementAndGet);

    viewModel.firePropertyChanged();

    assertEquals(1, first.get());
    assertEquals(1, second.get());
  }

  @Test
  void viewModel_firePropertyChanged_withNoListenersDoesNothing() {
    AffirmationViewModel viewModel = new AffirmationViewModel();

    viewModel.firePropertyChanged();

    assertFalse(viewModel.getState().getAffirmation().length() > 0);
  }
}