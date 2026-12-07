package interface_adapters.load.month_list;

import usecases.load_games_list.LoadGamesListInputBoundary;

public final class MonthListController {
    private final LoadGamesListInputBoundary loadGamesListInteractor;

    public MonthListController(
            final LoadGamesListInputBoundary loadGamesListInteractor) {
        this.loadGamesListInteractor = loadGamesListInteractor;
    }

    public void accept(final String month) {
        loadGamesListInteractor.execute(month);
    }
}
