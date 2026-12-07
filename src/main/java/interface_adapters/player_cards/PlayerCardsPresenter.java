package interface_adapters.player_cards;

import usecases.load_player_cards.LoadPlayerCardsOutputBoundary;
import usecases.load_player_cards.LoadPlayerCardsOutputData;

public final class PlayerCardsPresenter
        implements LoadPlayerCardsOutputBoundary {
    private PlayerCardsViewModel viewModel;

    public PlayerCardsPresenter(final PlayerCardsViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void loadPlayerCards(final LoadPlayerCardsOutputData outputData) {
        if (outputData.isSuccess()) {
            PlayerCardsState newState = new PlayerCardsState(
                    outputData.getUserPfp(),
                    outputData.getOpponentPfp(),
                    outputData.getUserName(),
                    outputData.getOpponentName(),
                    outputData.getUserElo(),
                    outputData.getOpponentElo()
            );
            // Keep the current display settings
            newState.setSize(viewModel.getState().getSize());
            newState.setBackground(viewModel.getState().getBackground());

            viewModel.setState(newState);
            viewModel.notifyStateChanged();
        }
    }
}
