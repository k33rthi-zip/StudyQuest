package interfaceadapter.viewaccount;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Account screen.
 */
public class ViewAccountViewModel {

  public static final String VIEW_NAME = "view_account";

  private ViewAccountState state = new ViewAccountState();

  private final List<ViewAccountViewModelListener> listeners =
      new ArrayList<>();

  public ViewAccountState getState() {
    return state;
  }

  public void setState(ViewAccountState state) {
    this.state = state;
  }

  /**
   * Registers a listener to be told when the state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(ViewAccountViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Tells every listener that the state has changed.
   */
  public void firePropertyChanged() {
    for (ViewAccountViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}