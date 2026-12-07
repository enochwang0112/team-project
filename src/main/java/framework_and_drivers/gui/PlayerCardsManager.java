package framework_and_drivers.gui;

import framework_and_drivers.ImageLoader;
import interface_adapters.player_cards.PlayerCardsState;
import interface_adapters.player_cards.PlayerCardsViewModel;
import interface_adapters.player_cards.PlayerCardsViewModelListener;

import java.awt.Image;
import javax.swing.ImageIcon;

public class PlayerCardsManager implements PlayerCardsViewModelListener {
    private final PlayerCard userPlayerCard;
    private final PlayerCard opponentPlayerCard;
    private final PlayerCardsViewModel viewModel;

    public PlayerCardsManager(final PlayerCard userPlayerCard,
                              final PlayerCard opponentPlayerCard,
                              final PlayerCardsViewModel viewModel) {
        this.userPlayerCard = userPlayerCard;
        this.opponentPlayerCard = opponentPlayerCard;
        this.viewModel = viewModel;
        viewModel.addListener(this);
        playerCardsChanged();
    }

    /**
     * Redraws both cards from the current player card state.
     */
    @Override
    public void playerCardsChanged() {
        PlayerCardsState state = viewModel.getState();
        updateCard(userPlayerCard, state.getUserPlayerPfp(),
                state.getUserName(), state.getUserElo(), state);
        updateCard(opponentPlayerCard, state.getOpponentPlayerPfp(),
                state.getOpponentName(), state.getOpponentElo(), state);
    }

    /**
     * Fills a card with a player's picture, name and rating.
     *
     * @param card       the card to update
     * @param pictureUrl the player's profile picture URL
     * @param username   the player's username
     * @param rating     the player's rating
     * @param style      the state holding the picture size, background color,
     *                   font and text color
     */
    private void updateCard(
            final PlayerCard card,
            final String pictureUrl,
            final String username,
            final int rating,
            final PlayerCardsState style) {
        Image picture = ImageLoader.loadRemoteImage(pictureUrl)
                .getScaledInstance(-1, style.getSize(), Image.SCALE_DEFAULT);
        card.setPhoto(new ImageIcon(picture));
        card.setUsername(username);
        card.setRating(rating);
        card.setBackgroundColor(style.getBackground());
        card.setTextFont(style.getFont());
        card.setTextColor(style.getForeground());
    }
}
