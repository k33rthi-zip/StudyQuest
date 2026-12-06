package interfaceadapter.signup;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Signup screen.
 */
public class SignupViewModel {

  public static final String VIEW_NAME = "signup";

  private SignupState state = new SignupState();

  private final List<SignupViewModelListener> listeners =
      new ArrayList<>();

  public SignupState getState() {
    return state;
  }

  public void setState(SignupState state) {
    this.state = state;
  }

  /**
   * Registers a listener to be told when the state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(SignupViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Tells every listener that the state has changed.
   */
  public void firePropertyChanged() {
    for (SignupViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}