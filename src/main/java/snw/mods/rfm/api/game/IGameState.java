package snw.mods.rfm.api.game;

import snw.mods.rfm.api.platform.IClientModService;
import snw.mods.rfm.api.util.NamespacedPath;

import java.util.function.Function;

/**
 * The state of a game, as far as callers need to know it.
 *
 * @see GameState
 */
public interface IGameState {
    /**
     * Check whether the game is alive, i.e. started and not stopped yet.
     * <p>
     * A frozen game is alive as well; see {@link GameState}.
     *
     * @return True if the game was started and was not stopped
     */
    boolean isRunning();

    /**
     * Convert this state to a {@link NamespacedPath} instance. <br>
     * Usually used for serialization, deserialization will be done by using resolvers
     *  registered through {@link IClientModService#registerGameStateResolver(String, Function)} method.
     *
     * @return The {@link NamespacedPath} instance representation of this instance
     */
    NamespacedPath toNamespacedPath();
}
