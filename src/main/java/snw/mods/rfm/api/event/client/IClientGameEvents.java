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
     * Called when player of this client left the current game. <br>
     * This does not indicate that the given game is stopped on server. If the game stops after our leave,
     *  {@link GameStopped} will never get called with it.
     */
    Event<SelfLeftGame> SELF_LEFT_GAME = Event.makeLoop();
    /**
     * Called when a new snapshot of current game state is received.
     * This event will be called before {@link GameStarted} when a new game is starting on server.
     */
    Event<GameStateChanged> GAME_STATE_CHANGED = Event.makeLoop();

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

    interface SelfLeftGame {
        void handle(IClientGame game);
    }

    /**
     * @see #GAME_STATE_CHANGED
     */
    interface GameStateChanged {
        void handle(IClientGame game, boolean newGame);
    }
}
