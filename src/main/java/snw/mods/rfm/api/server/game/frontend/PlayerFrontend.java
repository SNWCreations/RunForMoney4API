package snw.mods.rfm.api.server.game.frontend;

import org.jetbrains.annotations.Nullable;
import snw.mods.rfm.api.server.game.IServerGamePlayer;
import snw.mods.rfm.api.server.game.eliminate.Elimination;

/**
 * Presentation hooks used by a server game.
 */
public interface PlayerFrontend {
    /**
     * Show the game's boot title to a player after the game start was accepted.
     *
     * @param player the player who should receive the title
     */
    void sendGameBootTitle(IServerGamePlayer player);

    /**
     * Show the subtitle used when hunters are released immediately at game start.
     *
     * @param player the player who should receive the subtitle
     */
    void sendGameImmediateStartSubtitle(IServerGamePlayer player);

    /**
     * Show the subtitle announcing a delayed hunter release.
     *
     * @param player           the player who should receive the subtitle
     * @param hunterReleaseTime the configured release time, in seconds
     */
    void sendHunterReleaseTimeSubtitle(IServerGamePlayer player, int hunterReleaseTime);

    /**
     * Show the messages associated with the end of a game.
     *
     * @param player the player who should receive the messages
     */
    void sendGameOverMessages(IServerGamePlayer player);

    /**
     * Show a review request for a pending elimination to a reviewer.
     *
     * @param player      the player who should receive the review request
     * @param elimination the elimination waiting for review
     */
    void sendEliminateReviewMessages(IServerGamePlayer player, Elimination elimination);

    /**
     * Notify the frontend that an elimination entered the review sequence.
     *
     * @param player     the player being eliminated
     * @param eliminator the player who caused the elimination, or {@code null} when there is none
     */
    void onPlayerJoinedEliminateSequence(IServerGamePlayer player, @Nullable IServerGamePlayer eliminator);

    /**
     * Notify the frontend of progress from the traditional hunter release timer.
     *
     * @param secondsBeforeRelease the number of seconds remaining before release
     */
    void onHunterReleaseProgress(int secondsBeforeRelease);

    /**
     * Notify the frontend that hunters have been released.
     */
    void onHunterRelease();
}
