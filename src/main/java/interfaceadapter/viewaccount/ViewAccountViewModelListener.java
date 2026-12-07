package interfaceadapter.viewaccount;

/**
 * A listener that is told when the Account view model's state changes.
 */
public interface ViewAccountViewModelListener {

  /**
   * Called when the state of the view model has changed.
   */
  void stateChanged();
}