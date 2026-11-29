package snw.mods.rfm.api.platform;

/**
 * The running Minecraft client, obtained via {@link IModPlatform#getMinecraftClient()} on logical clients.
 */
public interface IMinecraftClient {
    /**
     * Get the service provided the mod.
     *
     * @return The mod service instance
     */
    IClientModService getModService();
}
