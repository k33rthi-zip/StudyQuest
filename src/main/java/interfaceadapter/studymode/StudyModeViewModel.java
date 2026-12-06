package interfaceadapter.studymode;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * The View Model for the Study Mode screen.
 */
public class StudyModeViewModel {

  private StudyModeState state = new StudyModeState();
  public static final String VIEW_NAME = "study mode";

  private final PropertyChangeSupport support =
      new PropertyChangeSupport(this);

  public StudyModeState getState() {
    return state;
  }

  public void setState(StudyModeState state) {
    this.state = state;
  }

  /**
   * Tells every listener that the state has changed.
   */
  public void firePropertyChanged() {
    support.firePropertyChange("state", null, state);
  }

  /**
   * Registers a listener to be told when the state changes.
   *
   * @param listener the listener to add
   */
  public void addPropertyChangeListener(PropertyChangeListener listener) {
    support.addPropertyChangeListener(listener);
  }
}