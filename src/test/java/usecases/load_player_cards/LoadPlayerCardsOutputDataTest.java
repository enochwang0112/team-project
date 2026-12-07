package usecases.load_player_cards;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LoadPlayerCardsOutputDataTest {
    private static final int USER_ELO = 67;
    private static final int OPPONENT_ELO = 2000;

    @Test
    void gettersReturnConstructorValues() {
        LoadPlayerCardsOutputData data = new LoadPlayerCardsOutputData(
                "user.png", "opp.png", "enoch", "caleb", USER_ELO, OPPONENT_ELO,
                        true);

        assertEquals("user.png", data.getUserPfp());
        assertEquals("opp.png", data.getOpponentPfp());
        assertEquals("enoch", data.getUserName());
        assertEquals("caleb", data.getOpponentName());
        assertEquals(USER_ELO, data.getUserElo());
        assertEquals(OPPONENT_ELO, data.getOpponentElo());
        assertTrue(data.isSuccess());
    }
}
