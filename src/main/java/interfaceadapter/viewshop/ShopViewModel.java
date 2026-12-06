package interfaceadapter.viewshop;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Shop View.
 */
public class ShopViewModel {
  public static final String VIEW_NAME = "view_shop";

  private ShopState state = new ShopState();

  private final List<ShopViewModelListener> listeners =
      new ArrayList<>();

  public ShopState getState() {
    return state;
  }

  public void setState(ShopState state) {
    this.state = state;
  }

  /**
   * Registers a listener to be told when the state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(ShopViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Tells every listener that the state has changed.
   */
  public void firePropertyChanged() {
    for (ShopViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}