package interface_adapter.generate_affirmation;

import java.util.ArrayList;
import java.util.List;

public class AffirmationViewModel {

    public static final String VIEW_NAME = "affirmation";

    private final AffirmationState state = new AffirmationState();

    private final List<AffirmationViewModelListener> listeners = new ArrayList<>();

    public AffirmationState getState() {
        return state;
    }

    public void addListener(AffirmationViewModelListener listener) {
        listeners.add(listener);
    }

    public void firePropertyChanged() {
        for (AffirmationViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
