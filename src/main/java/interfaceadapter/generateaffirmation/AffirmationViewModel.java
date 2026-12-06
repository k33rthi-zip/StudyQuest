package interfaceadapter.generateaffirmation;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Affirmation screen.
 */
public class AffirmationViewModel {

  public static final String VIEW_NAME = "affirmation";

  private final AffirmationState state = new AffirmationState();

  private final List<AffirmationViewModelListener> listeners = new ArrayList<>();

  public AffirmationState getState() {
    return state;
  }

  /**
   * Registers a listener to be told when the state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(AffirmationViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Tells every listener that the state has changed.
   */
  public void firePropertyChanged() {
    for (AffirmationViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}
