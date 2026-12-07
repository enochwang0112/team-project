package usecases.load_user;

public final class LoadUserInputData {
    private final String username;

    public LoadUserInputData(final String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

}
