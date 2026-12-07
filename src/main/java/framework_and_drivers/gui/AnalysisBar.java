package framework_and_drivers.gui;

import interface_adapters.game_eval.GameEvalViewModel;
import interface_adapters.game_eval.GameEvalViewModelListener;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import java.awt.Color;
import java.awt.Dimension;

public final class AnalysisBar extends JSplitPane
        implements GameEvalViewModelListener {
    /** Evaluation (in pawns) at which the bar is completely filled. */
    private static final double MAX_EVAL = 10.0;
    /** Fraction of the bar shown as black before any evaluation. */
    private static final double INITIAL_SPLIT = 0.5;

    private GameEvalViewModel viewModel;

    /**
     * Represents which player has the advantage during the current game state.
     *
     * @param viewModel view model holding the evaluation to show
     */
    public AnalysisBar(final GameEvalViewModel viewModel) {
        super(JSplitPane.VERTICAL_SPLIT);
        this.viewModel = viewModel;
        viewModel.addListener(this);

        setPreferredSize(
                new Dimension(viewModel.getState().getWidth(),
                viewModel.getState().getHeight()));

        JPanel blackPanel = new JPanel();
        blackPanel.setBackground(Color.BLACK);

        JPanel whitePanel = new JPanel();
        whitePanel.setBackground(Color.WHITE);

        setTopComponent(blackPanel);
        setBottomComponent(whitePanel);
        setDividerSize(0);
        setEnabled(false);
        setDividerLocation(
                (int) (INITIAL_SPLIT * viewModel.getState().getHeight()));
    }

    /**
     * Sets the split between black and white represented as a double between 0
     * and 1.
     * @param percent Percentage of black in the bar.
     */
    public void setPercent(final double percent) {
        double split = Math.max(0, Math.min(1, percent));
        setDividerLocation(split);
    }

    @Override
    public void evalChanged() {
        double eval = viewModel.getState().getEval();
        double percent = (MAX_EVAL - eval) / (2 * MAX_EVAL);
        setPercent(percent);
    }
}
