package snw.mods.rfm.api.client.game;

import snw.mods.rfm.api.game.IGame;
import snw.mods.rfm.api.server.game.IServerGame;

import java.util.Collection;

/**
 * Represents a view to the running game on server for the client. <br>
 * The data there is read-only. To do some changes to the game, call APIs on {@link IServerGame}.
 */
public interface IClientGame extends IGame {
    @Override
    Collection<? extends IClientGamePlayer> getPlayersView();
}
