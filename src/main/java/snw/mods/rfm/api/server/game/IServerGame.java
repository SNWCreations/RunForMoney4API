package snw.mods.rfm.api.server.game;

import org.jetbrains.annotations.Nullable;
import snw.mods.rfm.api.game.IGame;
import snw.mods.rfm.api.game.IGameState;
import snw.mods.rfm.api.server.game.eliminate.IEliminateSequence;
import snw.mods.rfm.api.server.game.ending.GameEndingContext;
import snw.mods.rfm.api.server.game.frontend.PlayerFrontend;
import snw.mods.rfm.api.server.game.option.IServerGameOptions;
import snw.mods.rfm.api.server.game.property.GameOption;
import snw.mods.rfm.api.server.game.property.GamePlayDomain;
import snw.mods.rfm.api.server.game.task.ITickTaskManager;
import snw.mods.rfm.api.util.property.PropertyBoard;

import java.util.Collection;

/**
 * A game instance, running on the server.
 * <p>
 * A game is created and started by the server's game launcher, then stopped with
 * {@link #stop(GameEndingContext)}. A started game may also be frozen and resumed before it stops. A game
 * that was stopped cannot be started again, and only one game can be bound to the server at a time.
 * <p>
 * Every method is expected to be called on the server thread.
 */
public interface IServerGame extends IGame {

    /**
     * Stop this game, releasing the server and detaching every player from it.
     *
     * @param ctx Why the game is stopping, and the winning result if there is one
     * @throws IllegalStateException Thrown if the game is not running, or was already stopped
     */
    void stop(GameEndingContext ctx);

    /**
     * Get the players which currently belong to this game.
     * <p>
     * The returned collection is a read-only view of a live set: later changes to the game's player set
     * are visible through it, and modifying it is rejected.
     *
     * @return A read-only view of the players of this game
     */
    @Override
    Collection<? extends IServerGamePlayer> getPlayersView();

    /**
     * Get the property board holding the values of the running game.
     * <p>
     * The board accepts the keys of {@link GamePlayDomain} and of its super-domain, so a value configured
     * before the game started can still be read — and changed — while it runs.
     *
     * @return The property board of this game
     */
    PropertyBoard<GamePlayDomain> getPropertyBoard();

    /**
     * Get the sequence holding the eliminations which are waiting for review.
     *
     * @return The elimination sequence of this game
     */
    IEliminateSequence getEliminateSequence();

    /**
     * Get the manager which runs the tick tasks of this game.
     *
     * @return The tick task manager of this game
     */
    ITickTaskManager getTickTaskManager();

    /**
     * Get the access to getters of options we defined. <br>
     * For third-party options, use their exposed {@link GameOption} implementations
     *  to query {@link #getPropertyBoard() the property board}.
     *
     * @return The access to getters of options we defined
     */
    IServerGameOptions getOptions();

    /**
     * Get the presentation hooks used by this game.
     *
     * @return The frontend selected when this game was created
     */
    PlayerFrontend getPlayerFrontend();

    /**
     * Set the frozen status of the game. <br>
     * This will fail if the game is not running, so be sure {@link IGameState#isRunning()} is checked before calling this.
     *
     * @param frozen Frozen status
     * @return True if the status was changed, false otherwise
     * @throws IllegalStateException Thrown if the game is not running
     */
    boolean setFrozen(boolean frozen);

    /**
     * Eliminate the given player in this game.
     *
     * @param player The player being eliminated
     * @param eliminator The eliminator, may be null
     * @param mustImmediate True if the given player should be immediately eliminated
     * @return True if the player (maybe scheduled for, if not immediate and auto approve interval exist) eliminated
     *          after the call, false if player is not eliminatable (already eliminated, or not a runner, etc.)
     */
    boolean eliminate(IServerGamePlayer player, @Nullable IServerGamePlayer eliminator, boolean mustImmediate) throws IllegalArgumentException;
}
