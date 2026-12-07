package framework_and_drivers.gui;

import interface_adapters.board.navigate_game.NavigateController;
import interface_adapters.game_eval.EvaluatePositionController;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;

public final class GameMoveScroller extends JPanel {
    private static final int BUTTON_GAP = 10;
    private static final int BUTTON_WIDTH = 90;
    private static final int BUTTON_HEIGHT = 35;
    private static final int MAX_WIDTH = 210;
    private static final Color BACKGROUND = new Color(45, 52, 54);

    private NavigateController controller;
    private EvaluatePositionController evaluateController;

    /**
     * Creates the previous and next buttons and registers their action
     * listeners. The controller must be set before either button is used.
     */
    public GameMoveScroller() {
        super(new GridLayout(1, 2, BUTTON_GAP, 0));
        controller = null;

        setBackground(BACKGROUND);
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setMaximumSize(new Dimension(MAX_WIDTH, BUTTON_HEIGHT));

        JButton previousMoveButton = new JButton("<");
        JButton nextMoveButton = new JButton(">");
        previousMoveButton
                .setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        nextMoveButton
                .setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));

        previousMoveButton.addActionListener(e -> {
            controller.prevMove();
            evaluateController.evaluate();
        });

        nextMoveButton.addActionListener(e -> {
            controller.nextMove();
            evaluateController.evaluate();
        });

        add(previousMoveButton);
        add(nextMoveButton);
    }

    public void setController(final NavigateController controller) {
        this.controller = controller;
    }

    /**
     * Sets the controller that evaluates the position after the board changes.
     *
     * @param evaluateController the Evaluate Position controller
     */
    public void setEvaluateController(
            final EvaluatePositionController evaluateController) {
        this.evaluateController = evaluateController;
    }
}
