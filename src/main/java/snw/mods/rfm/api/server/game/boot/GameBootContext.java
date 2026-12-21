package snw.mods.rfm.api.server.game.boot;

import snw.mods.rfm.api.util.property.PropertyBoard;

/**
 * The options a game is asked to start with.
 * <p>
 * A boot context holds the options used by the standard game launch process. It is produced before the game
 * starts and may be retained by the server for a later launch.
 */
public interface GameBootContext {
    /**
     * Get the property board holding the options of this game boot process.
     * <p>
     * The board only accepts keys of the {@link GameBootDomain}, so options cannot be mixed with
     * runtime state of a running game.
     *
     * @return The property board of this context
     */
    PropertyBoard<GameBootDomain> getPropertyBoard();
}
