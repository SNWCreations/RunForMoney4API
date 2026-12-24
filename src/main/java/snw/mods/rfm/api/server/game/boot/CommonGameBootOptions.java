package snw.mods.rfm.api.server.game.boot;

import snw.mods.rfm.api.IModConstants;
import snw.mods.rfm.api.util.NamespacedPath;

/**
 * Built-in options that can be configured before a game starts.
 * <p>
 * These fields expose the option keys to API callers. The mod implementation is responsible for
 * registering the options for command use and supplying their descriptions and constraints.
 */
public final class CommonGameBootOptions {
    /** Whether hunters are released without waiting for a release timer. */
    public static final BoolGameBootOption HUNTER_RELEASE_IMMEDIATELY =
            new BoolGameBootOption(NamespacedPath.of(IModConstants.MOD_ID, "hunter_release_immediately"));

    /** How many game seconds to wait before releasing hunters. */
    public static final IntGameBootOption HUNTER_RELEASE_TIME =
            new IntGameBootOption(NamespacedPath.of(IModConstants.MOD_ID, "hunter_release_time"));

    /** The duration of the game timer, in game seconds. */
    public static final IntGameBootOption GAME_TIME =
            new IntGameBootOption(NamespacedPath.of(IModConstants.MOD_ID, "game_time"));

    /**
     * Whether the options configured for this game should also apply to the next one.
     * <p>
     * When set, the boot context survives a successful start, so the next game begins with the same
     * configuration. When unset, every start begins from defaults.
     */
    public static final BoolGameBootOption RETAIN_OPTIONS_FOR_NEXT_GAME =
            new BoolGameBootOption(NamespacedPath.of(IModConstants.MOD_ID, "retain_options_for_next_game"));

    private CommonGameBootOptions() {
    }
}
