package snw.mods.rfm.api.server.game.boot;

/**
 * Starts a game using the server's standard boot flow and configured teams.
 * <p>
 * Every method is expected to be called on the server thread.
 */
public interface IGameLauncher {
    /**
     * Start a game using the current boot options and players registered with server teams.
     * <p>
     * A game already running, or a start rejected by a game-start listener, is reported in the result.
     * Unexpected failures in the start sequence are propagated as runtime exceptions. The launcher
     * applies the server's boot-option retention policy only after a successful start.
     *
     * @return The result of the launch attempt
     * @throws IllegalStateException Thrown when called outside the server thread
     * @throws RuntimeException Thrown if the game start sequence fails
     */
    GameLaunchResult launch();

    /**
     * Start a game using the provided boot context. <br>
     * The supplied context is caller-managed if it is not equal to {@link #getDefaultBootContext() default boot context}. <br>
     * This method never resets or replaces the server's default boot context, even when the supplied object
     * is the one returned by {@link #getDefaultBootContext()}.
     *
     * @param context The context to use for this launch
     * @return The launch result
     * @throws NullPointerException Thrown if the context is null
     * @throws IllegalStateException Thrown when called outside the server thread
     * @throws RuntimeException Thrown if the game start sequence fails
     */
    GameLaunchResult launch(GameBootContext context);

    /**
     * Get the mutable boot context object used by {@link #launch() the default boot path}.
     * <p>
     * Changes to this context affects later calls to {@link #launch()}. The object is not replaced unless a
     * successful default launch applies the boot-option retention policy, or the server starts a new world.
     * If it is replaced, a previously retained reference no longer affects later default launches; call this
     * method again to get the current context.
     *
     * @return The default boot context object
     */
    GameBootContext getDefaultBootContext();

    /**
     * Create an independent boot context instance for a caller-managed launch.
     * <p>
     * Pass the returned object to {@link #launch(GameBootContext)} to start with custom options without
     * changing the server's default boot context.
     *
     * @return A new boot context object
     */
    GameBootContext makeBootContext();
}
