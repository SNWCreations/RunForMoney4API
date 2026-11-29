package snw.mods.rfm.api.event.client;

import snw.mods.rfm.api.client.game.IClientGame;
import snw.mods.rfm.api.event.Event;

/**
 * Events covering client-side view of a game.
 */
public interface IClientGameEvents {
    /**
     * Called when received details of a new game from server.
     */
    Event<GameStarted> GAME_STARTED = Event.makeLoop();
    /**
     * Called when received stop command for the active game from server.
     */
    Event<GameStopped> GAME_STOPPED = Event.makeLoop();

    /**
     * @see #GAME_STARTED
     */
    interface GameStarted {
        void handle(IClientGame game);
    }

    /**
     * @see #GAME_STOPPED
     */
    interface GameStopped {
        void handle(IClientGame game);
    }
}
