package snw.mods.rfm.api.game;

import java.util.Collection;

/**
 * Represents a game.
 */
public interface IGame {
    /**
     * Get the players which currently belong to this game.
     * <p>
     * The returned collection is a read-only view of a live set: later changes to the game's player set
     * are visible through it, and modifying it is rejected.
     *
     * @return A read-only view of the players of this game
     */
    Collection<? extends IGamePlayer> getPlayersView();

    /**
     * Get the current state of this game.
     *
     * @return The current state
     */
    IGameState getState();
}
