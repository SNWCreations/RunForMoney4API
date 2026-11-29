package snw.mods.rfm.api.platform;

import snw.mods.rfm.api.game.IGameState;
import snw.mods.rfm.api.util.NamespacedPath;

import java.util.function.Function;

/**
 * Client-side services provided by this mod.
 */
public interface IClientModService {
    /**
     * Register a function for converting a {@code NamespacedPath} to a {@link IGameState} object.
     *
     * @param namespace The namespace of all the possible states you could provide under it
     * @param resolver The resolver for mapping the {@link NamespacedPath#path()} to a {@link IGameState}, must provide non-null value
     * @throws IllegalArgumentException Thrown if there is already a resolver registered using the given namespace
     */
    void registerGameStateResolver(String namespace, Function<String, ? extends IGameState> resolver);
}
