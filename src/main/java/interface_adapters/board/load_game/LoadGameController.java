package interface_adapters.board.load_game;

import usecases.load_game.LoadGameInputBoundary;

public class LoadGameController {
    private final LoadGameInputBoundary gameLoadInteractor;

    public LoadGameController(final LoadGameInputBoundary gameLoadInteractor) {
        this.gameLoadInteractor = gameLoadInteractor;
    }

    /**
     * Opens the game at the selected index in the list.
     * @param gameNum index of the selected game
     */
    public void accept(final int gameNum) {
        gameLoadInteractor.execute(gameNum);
    }
}
