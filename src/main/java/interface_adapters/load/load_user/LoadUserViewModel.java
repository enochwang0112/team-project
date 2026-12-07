package interface_adapters.load.load_user;

import java.util.ArrayList;

public final class LoadUserViewModel {
    private final ArrayList<LoadUserViewModelListener> listeners =
            new ArrayList<>();

    private LoadUserState state = new LoadUserState();

    public void addListener(final LoadUserViewModelListener listener) {
        listeners.add(listener);
    }

    public LoadUserState getState() {
        return this.state;
    }

    public void setState(final LoadUserState state) {
        this.state = state;
    }

    public void notifyStateChanged() {
        for (LoadUserViewModelListener listener : listeners) {
            listener.userLoaded();
        }
    }
}
