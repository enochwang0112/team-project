package interface_adapters.load.month_list;

import java.util.ArrayList;

public final class MonthListViewModel {
    private final ArrayList<MonthListViewModelListener> listeners =
            new ArrayList<>();

    private MonthListState state = new MonthListState();

    public void addListener(final MonthListViewModelListener listener) {
        listeners.add(listener);
    }

    public MonthListState getState() {
        return this.state;
    }

    public void setState(final MonthListState state) {
        this.state = state;
    }

    public void notifyStateChanged() {
        for (MonthListViewModelListener listener : listeners) {
            listener.monthListChanged();
        }
    }
}
