package framework_and_drivers.storage;

import entities.ChessGame;
import usecases.storage_interfaces.IActiveGameStorage;
import usecases.storage_interfaces.IGameArchiveStorage;
import usecases.storage_interfaces.IUserStorage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SessionMemory
        implements IGameArchiveStorage, IActiveGameStorage, IUserStorage {

    private HashMap<String, List<ChessGame>> gameArchive = new HashMap<>();
    private ChessGame activeGame = new ChessGame();
    private int currentMove = 0;
    private String username = "White";
    private String month = "1970/01";

    @Override
    public List<ChessGame> getGames(final String month) {
        List<ChessGame> games = this.gameArchive.get(month);
        if (games != null) {
            return games;
        }
        return new ArrayList<ChessGame>();
    }

    @Override
    public void setGames(final HashMap<String, List<ChessGame>> games) {
        this.gameArchive = games;
    }

    @Override
    public String getMonth() {
        return month;
    }

    @Override
    public void setMonth(final String month) {
        this.month = month;
    }

    @Override
    public ChessGame getActiveGame() {
        return this.activeGame;
    }

    @Override
    public void setActiveGame(final ChessGame game) {
        this.activeGame = game;
    }

    public int getCurrentMove() {
        return this.currentMove;
    }

    public void setCurrentMove(final int currentMove) {
        this.currentMove = currentMove;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public void setUsername(final String username) {
        this.username = username;
    }
}
