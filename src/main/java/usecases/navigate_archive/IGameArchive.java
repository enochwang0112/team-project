package usecases.navigate_archive;

public interface IGameArchive {
    void loadUser(String username);
    void loadMonth(String month);
    void loadGame(int gameIndex);
}
