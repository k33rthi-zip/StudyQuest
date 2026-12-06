package interfaceadapter.login;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Login screen.
 */
public class LoginViewModel {

  public static final String VIEW_NAME = "login";

  private LoginState state = new LoginState();

  private final List<LoginViewModelListener> listeners =
      new ArrayList<>();

  public LoginState getState() {
    return state;
  }

  public void setState(LoginState state) {
    this.state = state;
  }

  /**
   * Registers a listener to be told when the state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(LoginViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Tells every listener that the state has changed.
   */
  public void firePropertyChanged() {
    for (LoginViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}