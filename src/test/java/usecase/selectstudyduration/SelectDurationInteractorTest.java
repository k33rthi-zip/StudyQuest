package usecase.selectstudyduration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class SelectDurationInteractorTest {

  private static final class RecordingPresenter implements SelectDurationOutputBoundary {
    private SelectDurationOutputData success;
    private String error;

    public void prepareSuccessView(SelectDurationOutputData data) {
      success = data;
    }

    public void prepareFailView(String message) {
      error = message;
    }
  }

  @Test
  void validDurations() {
    for (int minutes : new int[]{15, 25, 30, 50, 60}) {
      RecordingPresenter presenter = new RecordingPresenter();
      new SelectDurationInteractor(presenter).execute(new SelectDurationInputData(minutes));
      assertNotNull(presenter.success);
      assertEquals(minutes, presenter.success.getSelectedMinutes());
      assertNull(presenter.error);
    }
  }

  @Test
  void invalidDurations() {
    for (int minutes : new int[]{-1, 0, 20, 61}) {
      RecordingPresenter presenter = new RecordingPresenter();
      new SelectDurationInteractor(presenter).execute(new SelectDurationInputData(minutes));
      assertEquals("Please select a valid study duration.", presenter.error);
      assertNull(presenter.success);
    }
  }
}