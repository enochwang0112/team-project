package interface_adapters.player_cards;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;

import org.junit.jupiter.api.Test;

/** Tests for {@link PlayerCardsState}. */
class PlayerCardsStateTest {
    private static final int USER_ELO = 67;
    private static final int OPPONENT_ELO = 2000;
    private static final int PICTURE_SIZE = 80;

    @Test
    void constructorAndDisplaySettersSetEveryValue() {
        PlayerCardsState state =
                new PlayerCardsState("a.png", "b.png", "enoch", "caleb",
                        USER_ELO, OPPONENT_ELO);
        state.setSize(PICTURE_SIZE);
        state.setBackground(Color.BLACK);

        assertEquals("a.png", state.getUserPlayerPfp());
        assertEquals("b.png", state.getOpponentPlayerPfp());
        assertEquals("enoch", state.getUserName());
        assertEquals("caleb", state.getOpponentName());
        assertEquals(USER_ELO, state.getUserElo());
        assertEquals(OPPONENT_ELO, state.getOpponentElo());
        assertEquals(PICTURE_SIZE, state.getSize());
        assertEquals(Color.BLACK, state.getBackground());
    }

    @Test
    void settersUpdateValues() {
        PlayerCardsState state = new PlayerCardsState();

        state.setUserPlayerPfp("a.png");
        state.setOpponentPlayerPfp("b.png");
        state.setUserName("enoch");
        state.setOpponentName("caleb");
        state.setUserElo(USER_ELO);
        state.setOpponentElo(OPPONENT_ELO);
        state.setSize(PICTURE_SIZE);
        state.setBackground(Color.BLACK);

        assertEquals("a.png", state.getUserPlayerPfp());
        assertEquals("b.png", state.getOpponentPlayerPfp());
        assertEquals("enoch", state.getUserName());
        assertEquals("caleb", state.getOpponentName());
        assertEquals(USER_ELO, state.getUserElo());
        assertEquals(OPPONENT_ELO, state.getOpponentElo());
        assertEquals(PICTURE_SIZE, state.getSize());
        assertEquals(Color.BLACK, state.getBackground());
    }

    @Test
    void setStateCopiesEveryValue() {
        PlayerCardsState source =
                new PlayerCardsState("a.png", "b.png", "enoch", "caleb",
                        USER_ELO, OPPONENT_ELO);
        source.setSize(PICTURE_SIZE);
        source.setBackground(Color.BLACK);
        PlayerCardsState target = new PlayerCardsState();

        target.setState(source);

        assertEquals("a.png", target.getUserPlayerPfp());
        assertEquals("b.png", target.getOpponentPlayerPfp());
        assertEquals("enoch", target.getUserName());
        assertEquals("caleb", target.getOpponentName());
        assertEquals(USER_ELO, target.getUserElo());
        assertEquals(OPPONENT_ELO, target.getOpponentElo());
        assertEquals(PICTURE_SIZE, target.getSize());
        assertEquals(Color.BLACK, target.getBackground());
    }
}
