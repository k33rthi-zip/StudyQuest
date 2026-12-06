package interfaceadapter.login;

/**
 * A listener that is told when the Login view model's state changes.
 */
public interface LoginViewModelListener {

  /**
   * Called when the state of the view model has changed.
   */
  void stateChanged();
}