package usecases.load_player_cards;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LoadPlayerCardsInputDataTest {
    private static final int WHITE_ELO = 67;
    private static final int BLACK_ELO = 2000;

    @Test
    void gettersReturnConstructorValues() {
        LoadPlayerCardsInputData data =
                new LoadPlayerCardsInputData("enoch", "caleb", WHITE_ELO,
                BLACK_ELO);

        assertEquals("enoch", data.getWhiteName());
        assertEquals("caleb", data.getBlackName());
        assertEquals(WHITE_ELO, data.getWhiteElo());
        assertEquals(BLACK_ELO, data.getBlackElo());
    }
}
