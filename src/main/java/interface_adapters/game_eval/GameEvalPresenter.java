package interface_adapters.game_eval;

import usecases.evaluate_position.EvaluatePositionOutputBoundary;
import usecases.evaluate_position.EvaluatePositionOutputData;

public class GameEvalPresenter implements EvaluatePositionOutputBoundary {
    private GameEvalViewModel viewModel;

    public GameEvalPresenter(final GameEvalViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void setEvaluation(final EvaluatePositionOutputData outputData) {
        if (outputData.isSuccess()) {
            viewModel.getState().setEval(outputData.getEvaluation());
            viewModel.notifyStateChanged();
        }
    }
}

