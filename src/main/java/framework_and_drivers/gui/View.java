package framework_and_drivers.gui;

import interface_adapters.board.BoardViewModel;
import interface_adapters.board.load_game.LoadGameController;
import interface_adapters.board.navigate_game.NavigateController;
import interface_adapters.game_eval.EvaluatePositionController;
import interface_adapters.game_eval.GameEvalViewModel;
import interface_adapters.load.game_list.GamesListViewModel;
import interface_adapters.load.load_user.LoadUserController;
import interface_adapters.load.load_user.LoadUserViewModel;
import interface_adapters.load.month_list.MonthListController;
import interface_adapters.load.month_list.MonthListViewModel;
import interface_adapters.player_cards.PlayerCardsViewModel;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;

public class View {
    private static final int PADDING_VERTICAL = 20;
    private static final int PADDING_HORIZONTAL = 15;
    private static final Color BACKGROUND = new Color(45, 52, 54);

    private final JFrame frame = new JFrame();
    // UI Elements
    private final ChessBoard chessBoard;
    private final PlayerCardsManager playerCardsManager;
    private final AnalysisBar analysisBar;
    private final UserLoader userLoader;
    private final MonthSelector monthSelector;
    private final GameSelector gameSelector;
    private final GameMoveScroller gameMoveScroller;

    /**
     * Builds the window and connects each part of it to its view model.
     *
     * @param boardViewModel       view model for the chessboard
     * @param loadUserViewModel    view model for the username field
     * @param monthListViewModel   view model for the month list
     * @param gamesListViewModel   view model for the game list
     * @param playerCardsViewModel view model for the two player cards
     * @param gameEvalViewModel    view model for the evaluation bar
     */
    public View(final BoardViewModel boardViewModel,
                final LoadUserViewModel loadUserViewModel,
                final MonthListViewModel monthListViewModel,
                final GamesListViewModel gamesListViewModel,
                final PlayerCardsViewModel playerCardsViewModel,
                final GameEvalViewModel gameEvalViewModel) {
        // User input panel
        JPanel inputPanel = new JPanel();
        userLoader = new UserLoader(loadUserViewModel);
        monthSelector = new MonthSelector(monthListViewModel);
        gameSelector = new GameSelector(gamesListViewModel);
        gameMoveScroller = new GameMoveScroller();

        // Game ui elements
        JPanel gamePanel = new JPanel();
        PlayerCard playerCardTop = new PlayerCard();
        PlayerCard playerCardBottom = new PlayerCard();
        playerCardsManager =
                new PlayerCardsManager(playerCardBottom, playerCardTop,
                        playerCardsViewModel);
        chessBoard = new ChessBoard(boardViewModel);
        analysisBar = new AnalysisBar(gameEvalViewModel);

        // Centering within inputPanel
        userLoader.setAlignmentX(Component.CENTER_ALIGNMENT);
        monthSelector.setAlignmentX(Component.CENTER_ALIGNMENT);
        gameSelector.setAlignmentX(Component.CENTER_ALIGNMENT);
        gameMoveScroller.setAlignmentX(Component.CENTER_ALIGNMENT);

        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBackground(BACKGROUND);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(PADDING_VERTICAL,
                PADDING_HORIZONTAL, PADDING_VERTICAL, PADDING_HORIZONTAL));

        gamePanel.setLayout(new BoxLayout(gamePanel, BoxLayout.Y_AXIS));

        inputPanel.add(userLoader);
        inputPanel.add(monthSelector);
        inputPanel.add(gameSelector);
        inputPanel.add(gameMoveScroller);

        gamePanel.add(playerCardTop);
        gamePanel.add(chessBoard);
        gamePanel.add(playerCardBottom);

        frame.add(inputPanel, BorderLayout.WEST);
        frame.add(gamePanel, BorderLayout.CENTER);
        frame.add(analysisBar, BorderLayout.EAST);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    /**
     * Connects the input controls to the controllers they trigger.
     * Must be called before {@link #show()}.
     *
     * @param userLoadController  loads a user's games (Load Archives button)
     * @param monthLoadController loads a month's games (month list)
     * @param gameLoadController  opens a game (Load Game button)
     * @param replayController moves through the game (previous and next
     *     buttons)
     * @param evaluateController  evaluates the position shown on the board
     */
    public void setControllers(
            final LoadUserController userLoadController,
            final LoadGameController gameLoadController,
            final MonthListController monthLoadController,
            final NavigateController replayController,
            final EvaluatePositionController evaluateController) {
        userLoader.setController(userLoadController);
        monthSelector.setController(monthLoadController);
        gameSelector.setController(gameLoadController);
        gameMoveScroller.setController(replayController);
        gameSelector.setEvaluateController(evaluateController);
        gameMoveScroller.setEvaluateController(evaluateController);
    }

    /**
     * Sets the frame to be visible.
     */
    public void show() {
        frame.setVisible(true);
    }
}
