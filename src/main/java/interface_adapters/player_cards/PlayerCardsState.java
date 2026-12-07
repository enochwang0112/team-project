package interface_adapters.player_cards;

import interface_adapters.DefaultViewstate;

import java.awt.Color;

public class PlayerCardsState extends DefaultViewstate {
    private static final int DEFAULT_SIZE = 60;
    private static final Color DEFAULT_BACKGROUND = new Color(72, 80, 84);

    private String userPlayerPfp = "";
    private String opponentPlayerPfp = "";
    private String userName = "No game loaded";
    private String opponentName = "No game loaded";
    private int userElo = 0;
    private int opponentElo = 0;
    private int size = DEFAULT_SIZE;
    private Color background = DEFAULT_BACKGROUND;

    public PlayerCardsState(
            final String userPlayerPfp,
            final String opponentPlayerPfp,
            final String userName,
            final String opponentName,
            final int userElo,
            final int opponentElo) {
        this.userPlayerPfp = userPlayerPfp;
        this.opponentPlayerPfp = opponentPlayerPfp;
        this.userName = userName;
        this.opponentName = opponentName;
        this.userElo = userElo;
        this.opponentElo = opponentElo;
    }

    /**
     * Creates an empty state, used before any game is loaded.
     */
    public PlayerCardsState() {

    }

    /**
     * Changes every value from another state into this one.
     * @param state the state to copy from
     */
    public void setState(final PlayerCardsState state) {
        this.userPlayerPfp = state.getUserPlayerPfp();
        this.opponentPlayerPfp = state.getOpponentPlayerPfp();
        this.userName = state.getUserName();
        this.opponentName = state.getOpponentName();
        this.userElo = state.getUserElo();
        this.opponentElo = state.getOpponentElo();
        this.size = state.getSize();
        this.background = state.getBackground();
    }

    /**
     * Returns the user's profile picture URL.
     * @return the user's profile picture URL
     */
    public String getUserPlayerPfp() {
        return userPlayerPfp;
    }

    /**
     * Sets the user's profile picture URL.
     * @param userPlayerPfp the user's profile picture URL
     */
    public void setUserPlayerPfp(final String userPlayerPfp) {
        this.userPlayerPfp = userPlayerPfp;
    }

    /**
     * Returns the opponent's profile picture URL.
     * @return the opponent's profile picture URL
     */
    public String getOpponentPlayerPfp() {
        return opponentPlayerPfp;
    }

    /**
     * Sets the opponent's profile picture URL.
     * @param opponentPlayerPfp the opponent's profile picture URL
     */
    public void setOpponentPlayerPfp(final String opponentPlayerPfp) {
        this.opponentPlayerPfp = opponentPlayerPfp;
    }

    /**
     * Returns the user's username.
     * @return the user's username
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Sets the user's username.
     * @param userName the user's username
     */
    public void setUserName(final String userName) {
        this.userName = userName;
    }

    /**
     * Returns the opponent's username.
     * @return the opponent's username
     */
    public String getOpponentName() {
        return opponentName;
    }

    /**
     * Sets the opponent's username.
     * @param opponentName the opponent's username
     */
    public void setOpponentName(final String opponentName) {
        this.opponentName = opponentName;
    }

    /**
     * Returns the user's rating.
     * @return the user's rating
     */
    public int getUserElo() {
        return userElo;
    }

    /**
     * Sets the user's rating.
     * @param userElo the user's rating
     */
    public void setUserElo(final int userElo) {
        this.userElo = userElo;
    }

    /**
     * Returns the opponent's rating.
     * @return the opponent's rating
     */
    public int getOpponentElo() {
        return opponentElo;
    }

    /**
     * Sets the opponent's rating.
     * @param opponentElo the opponent's rating
     */
    public void setOpponentElo(final int opponentElo) {
        this.opponentElo = opponentElo;
    }

    /**
     * Returns the height of the profile pictures in pixels.
     * @return the picture size in pixels
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the height of the profile pictures in pixels.
     * @param size the picture size in pixels
     */
    public void setSize(final int size) {
        this.size = size;
    }

    /**
     * Returns the background color of the player cards.
     * @return the cards' background color
     */
    public Color getBackground() {
        return background;
    }

    /**
     * Sets the background color of the player cards.
     * @param background the cards' background color
     */
    public void setBackground(final Color background) {
        this.background = background;
    }
}
