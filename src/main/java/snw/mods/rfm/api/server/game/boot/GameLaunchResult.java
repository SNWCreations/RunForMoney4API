package snw.mods.rfm.api.server.game.boot;

import snw.mods.rfm.api.server.game.IServerGame;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * The outcome of a standard game launch attempt.
 *
 * @param status The outcome category
 * @param game The started game when {@link Status#STARTED}, otherwise empty
 * @param refusedPlayers Names of players that could not be added to the new game
 */
public record GameLaunchResult(Status status, Optional<IServerGame> game, List<String> refusedPlayers) {
    public GameLaunchResult {
        Objects.requireNonNull(status, "status");
        game = Objects.requireNonNull(game, "game");
        refusedPlayers = List.copyOf(refusedPlayers);
        if ((status == Status.STARTED) != game.isPresent()) {
            throw new IllegalArgumentException("A game is present exactly when the launch status is STARTED");
        }
        if (status != Status.STARTED && !refusedPlayers.isEmpty()) {
            throw new IllegalArgumentException("Refused players are only reported for a started game");
        }
    }

    /**
     * The category of a launch result.
     */
    public enum Status {
        /** The game started successfully. */
        STARTED,
        /** Another game is already active on the server. */
        GAME_ALREADY_RUNNING,
        /** A game-start event listener rejected the launch. */
        REJECTED
    }
}
