package interface_adapters.load.load_user;

import interface_adapters.DefaultViewstate;

public final class LoadUserState extends DefaultViewstate {
    private boolean failFlag;
    private boolean sameUser;
    private String username = "";
    private String message = "";
    private final String usernameInfo = "Chess.com Username";
    private final String loadButtonText = "Load Archives";

    public boolean isFailFlag() {
        return failFlag;
    }

    public void setFailFlag(final boolean failFlag) {
        this.failFlag = failFlag;
    }

    public boolean isSameUser() {
        return sameUser;
    }

    public void setSameUser(final boolean sameUser) {
        this.sameUser = sameUser;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(final String username) {
        this.username = username;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public String getUsernameInfo() {
        return usernameInfo;
    }

    public String getLoadButtonText() {
        return loadButtonText;
    }
}
