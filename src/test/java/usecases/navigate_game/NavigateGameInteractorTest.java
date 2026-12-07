package usecases.navigate_game;

import entities.ChessGame;
import framework_and_drivers.storage.SessionMemory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NavigateGameInteractorTest {
    private static final int WHITE_RATING = 1200;
    private static final int BLACK_RATING = 1250;

    private static final String START =
            "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1";
    private static final String AFTER_E4 =
            "rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR b KQkq - 0 1";
    private static final String AFTER_E5 =
            "rnbqkbnr/pppp1ppp/8/4p3/4P3/8/PPPP1PPP/RNBQKBNR w KQkq - 0 2";

    private SessionMemory storage;
    private NavigateGameInteractor interactor;
    private List<NavigateGameOutputData> outputs;

    @BeforeEach
    void setUp() {
        storage = new SessionMemory();
        storage.setActiveGame(
                new ChessGame(
                new ArrayList<>(List.of(START, AFTER_E4, AFTER_E5)),
                "2026/11", "Alice", "Bob", WHITE_RATING, BLACK_RATING));
        storage.setUsername("bOB");
        outputs = new ArrayList<>();
        interactor = new NavigateGameInteractor(outputs::add, storage, storage);
    }

    @Test
    void nextMovePublishesSelectedPosition() {
        interactor.nextMove();

        assertEquals(1, storage.getCurrentMove());
        assertEquals(1, outputs.size());
        NavigateGameOutputData output = outputs.get(0);
        assertTrue(output.isSuccess());
        assertEquals(AFTER_E4, output.getFenBoardState());
        assertTrue(output.isUserBlack());
        assertFalse(output.isUserWhite());
    }

    @Test
    void previousMoveReturnsToEarlierPosition() {
        storage.setCurrentMove(2);

        interactor.prevMove();

        assertEquals(1, storage.getCurrentMove());
        assertTrue(outputs.get(0).isSuccess());
        assertEquals(AFTER_E4, outputs.get(0).getFenBoardState());
    }

    @Test
    void previousMoveAtStartReportsFailure() {
        interactor.prevMove();

        assertEquals(0, storage.getCurrentMove());
        assertEquals(1, outputs.size());
        assertFalse(outputs.get(0).isSuccess());
    }

    @Test
    void nextMoveAtEndReportsFailure() {
        storage.setCurrentMove(2);

        interactor.nextMove();

        assertEquals(2, storage.getCurrentMove());
        assertEquals(1, outputs.size());
        assertFalse(outputs.get(0).isSuccess());
    }

    @Test
    void setMoveAcceptsFinalPositionAndMatchesWhitePlayer() {
        storage.setUsername("ALICE");

        interactor.setMove(2);

        assertEquals(2, storage.getCurrentMove());
        NavigateGameOutputData output = outputs.get(0);
        assertTrue(output.isSuccess());
        assertEquals(AFTER_E5, output.getFenBoardState());
        assertTrue(output.isUserWhite());
        assertFalse(output.isUserBlack());
    }
}
