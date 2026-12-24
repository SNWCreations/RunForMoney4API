package snw.mods.rfm.api.server.game.property;

import snw.mods.rfm.api.IModConstants;
import snw.mods.rfm.api.server.game.task.common.IHunterReleaseTimer;
import snw.mods.rfm.api.server.game.task.common.ISecondTimer;
import snw.mods.rfm.api.server.game.win.WinBehavior;
import snw.mods.rfm.api.util.NamespacedPath;
import snw.mods.rfm.api.util.property.PropertyKey;

/**
 * Built-in property keys and options used by the standard game implementation.
 * <p>
 * These fields expose stable identities to API callers. Registration, defaults and command
 * metadata are provided by the mod implementation.
 */
public final class ServerGameCommonProperties {
    /** Property holding the hunter release timer while a game is running. */
    public static final PropertyKey<GamePlayDomain, IHunterReleaseTimer> HUNTER_RELEASE_TIMER =
            PropertyKey.of("hunter_release_timer");

    /** Property holding the game timer while a game is running. */
    public static final PropertyKey<GamePlayDomain, ISecondTimer<?>> GAME_TIMER =
            PropertyKey.of("game_timer");

    /**
     * How many game seconds pass per real second. This option may be configured on the boot board
     * and overridden on the game play board while the game runs.
     */
    public static final DoubleGameOption TICK_SPEED_MULTIPLIER =
            new DoubleGameOption(NamespacedPath.of(IModConstants.MOD_ID, "tick_speed_multiplier"));

    /** Decides which {@link WinBehavior} is given out when an internal win condition is met. */
    public static final EnumGameOption<WinBehavior> WIN_BEHAVIOR =
            new EnumGameOption<>(NamespacedPath.of(IModConstants.MOD_ID, "game_timer_up_win_behavior"), WinBehavior.class);

    /** How long an elimination waits for confirmation before it is applied automatically. */
    public static final IntGameOption OUT_AUTO_APPROVE_INTERVAL =
            new IntGameOption(NamespacedPath.of(IModConstants.MOD_ID, "out_auto_approve_interval"));

    /** Where eliminated players are sent. */
    public static final PositionGameOption ROOM_FOR_ELIMINATED =
            new PositionGameOption(NamespacedPath.of(IModConstants.MOD_ID, "room_for_eliminated"));

    /** Radius within which teleporting to the eliminated room is skipped. */
    public static final DoubleGameOption RADIUS_OF_SKIPPING_TELEPORTATION_TO_ELIMINATED_ROOM =
            new DoubleGameOption(NamespacedPath.of(
                    IModConstants.MOD_ID, "radius_of_skipping_teleportation_to_eliminated_room"));

    private ServerGameCommonProperties() {
    }
}
