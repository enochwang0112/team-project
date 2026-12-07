package interface_adapters.board.load_game;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import usecases.load_game.LoadGameInputBoundary;

class LoadGameControllerTest {
    private static final int GAME_NUMBER = 3;

    static class FakeLoadGame implements LoadGameInputBoundary {
        private final List<Integer> received = new ArrayList<>();

        @Override
        public void execute(final int gameNum) {
            received.add(gameNum);
        }
    }

    @Test
    void acceptPassesGameNumberToUseCase() {
        FakeLoadGame useCase = new FakeLoadGame();
        LoadGameController controller = new LoadGameController(useCase);

        controller.accept(GAME_NUMBER);

        assertEquals(List.of(GAME_NUMBER), useCase.received);
    }

    @Test
    void eachSelectionCallsUseCaseOnce() {
        FakeLoadGame useCase = new FakeLoadGame();
        LoadGameController controller = new LoadGameController(useCase);

        controller.accept(0);
        controller.accept(2);

        assertEquals(List.of(0, 2), useCase.received);
    }
}
