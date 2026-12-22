package snw.mods.rfm.api.server.game.task.common;

import org.jetbrains.annotations.Range;
import snw.mods.rfm.api.event.Event;
import snw.mods.rfm.api.util.EventProvider;
import snw.mods.rfm.api.util.TriState;

/**
 * A countdown measured in game seconds.
 * <p>
 * The timer advances only while the game is running and not frozen, so freezing the game pauses it. Every
 * elapsed game second produces exactly one notification. Forward time reports
 * {@code N-1, N-2, ..., 1} and fires {@link Events#onTimeUp()} for the final second; reverse time
 * reports increasing remaining values. Both happen on the server thread.
 * <p>
 * The events are reachable through {@link #events()}; the {@link Events} type lets a specific timer declare
 * its own event group without changing the rest of this contract.
 *
 * @param <E> The event group of this timer
 */
public interface ISecondTimer<E extends ISecondTimer.Events> extends EventProvider<E> {
    /**
     * Get how many game seconds are left.
     *
     * @return The remaining seconds, never negative
     */
    @Range(from = 0, to = Integer.MAX_VALUE) int getRemainingSeconds();

    /**
     * Set how many game seconds are left for this timer.
     *
     * @param seconds The remaining seconds, never negative
     * @throws IllegalArgumentException Thrown if given argument is negative
     */
    void setRemainingSeconds(@Range(from = 0, to = Integer.MAX_VALUE) int seconds) throws IllegalArgumentException;

    /**
     * Check whether this timer reached zero.
     *
     * @return True if the countdown finished
     */
    boolean isDone();

    /**
     * Check whether the speed used by the most recent tick runs this timer in reverse.
     *
     * @return True when the cached speed used by the most recent tick makes remaining time increase
     */
    boolean isReversed();

    /**
     * Get the freeze state of this timer.
     *
     * @return The freeze state. {@link TriState#DEFAULT} if this timer follows the freeze state from the game running it,
     *  {@link TriState#TRUE} or {@link TriState#FALSE} only used when the freeze state of this timer ignores the game freeze state
     */
    TriState isFrozen();

    /**
     * Set the freeze state of this timer.
     *
     * @param state The freeze state
     * @see #isFrozen()
     */
    void setFrozen(TriState state);

    /**
     * The events of a second timer.
     */
    interface Events {
        /**
         * Get the event fired when the countdown reached zero.
         *
         * @return The time-up event
         */
        Event<TimeUp> onTimeUp();

        /**
         * Get the event fired for every elapsed game second, except the final one.
         *
         * @return The second-passed event
         */
        Event<SecondPassed> onSecondPassed();

        /**
         * The listener of {@link #onTimeUp()}.
         */
        interface TimeUp {
            /**
             * Handle the timer reaching zero.
             */
            void handle();
        }

        /**
         * The listener of {@link #onSecondPassed()}.
         */
        interface SecondPassed {
            /**
             * Handle one elapsed game second.
             *
             * @param remainingSeconds The seconds left after that second elapsed, always positive
             */
            void handle(int remainingSeconds);
        }
    }
}
