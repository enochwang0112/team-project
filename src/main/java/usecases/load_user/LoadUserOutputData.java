package usecases.load_user;

public final class LoadUserOutputData {
    private final String message;
    private final String username;
    private final boolean success;
    private final boolean sameUser;

    public LoadUserOutputData(final String message, final String username,
            final boolean success, final boolean sameUser) {
        this.message = message;
        this.username = username;
        this.success = success;
        this.sameUser = sameUser;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }

    public boolean isSameUser() {
        return sameUser;
    }

    public String getUsername() {
        return username;
    }
}
