package snw.mods.rfm.api.server.game;

import snw.mods.rfm.api.game.Identity;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;

/**
 * Registry of the teams currently available on the server.
 * <p>
 * Teams are indexed by their internal name and can also be grouped by the {@link Identity} they
 * represent. The collections and map returned by this interface are read-only views of the registry;
 * changes to the registry are visible through them, but attempts to modify them are rejected.
 */
public interface IServerGameTeamRegistry {
    /**
     * Find a team by its internal name.
     *
     * @param internalName The internal name of the team
     * @return The matching team, or an empty optional if no team has that name
     */
    Optional<? extends IServerGameTeam> getByInternalName(String internalName);

    /**
     * Get the teams that represent the given identity.
     *
     * @param identity The identity represented by the teams
     * @return A read-only view of the teams representing {@code identity}
     */
    Collection<? extends IServerGameTeam> getByIdentity(Identity identity);

    /**
     * Get all teams indexed by their internal name.
     *
     * @return A read-only view mapping each team's internal name to that team
     */
    Map<String, ? extends IServerGameTeam> getViewByInternalName();

    /**
     * Get every team in the registry.
     *
     * @return A read-only view of all registered teams
     */
    Collection<? extends IServerGameTeam> getAllTeams();
}
