package snw.mods.rfm.api.platform;

import snw.mods.rfm.api.server.game.IServerGameTeamRegistry;
import snw.mods.rfm.api.server.game.boot.IGameLauncher;

/**
 * Services provided by the mod on server-side.
 */
public interface IServerModService {
    /**
     * Get the service which runs the standard game boot flow.
     *
     * @return The game launcher for this server
     */
    IGameLauncher getGameLauncher();

    /**
     * Get the game team registry.
     *
     * @return The game team registry
     */
    IServerGameTeamRegistry getGameTeamRegistry();
}
