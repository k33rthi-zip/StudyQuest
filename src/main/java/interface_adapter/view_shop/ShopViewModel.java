package interface_adapter.view_shop;

import interface_adapter.view_account.ViewAccountState;
import interface_adapter.view_account.ViewAccountViewModelListener;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Shop View.
 */
public class ShopViewModel {
    public static final String VIEW_NAME = "view_shopt";

    private ShopState state = new ShopState();

    private final List<ShopViewModelListener> listeners =
            new ArrayList<>();

    public ShopState getState() {
        return state;
    }

    public void setState(ShopState state) {
        this.state = state;
    }

    public void addListener(ShopViewModelListener listener) {
        listeners.add(listener);
    }

    public void firePropertyChanged() {
        for (ShopViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
