package br.com.finalcraft.finalforgerestrictor.minecraft;

import br.com.finalcraft.evernifecore.EverNifeCore;
import br.com.finalcraft.evernifecore.ecplugin.ECBootstrap;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.ecplugin.annotations.ECPlugin;
import br.com.finalcraft.evernifecore.listeners.base.ECListener;
import br.com.finalcraft.evernifecore.minecraft.ecplugin.ECBukkitPlugin;
import br.com.finalcraft.finalforgerestrictor.minecraft.command.CommandRegisterer;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.ConfigManager;
import br.com.finalcraft.finalforgerestrictor.minecraft.integration.worldguard.WorldGuardIntegration;
import br.com.finalcraft.finalforgerestrictor.minecraft.listener.PlayerListener;
import br.com.finalcraft.finalforgerestrictor.minecraft.logging.FFRDebugModule;

/**
 * The whole plugin is Bukkit: the domain is the item in a player's hand, the block it reaches and
 * the seven Bukkit protection plugins that own the ground it reaches into. There is no second entry
 * point, so this class implements the lifecycle hooks directly instead of a shared bootstrap
 * interface, and owns the holder that publishes the running instance.
 *
 * <p><b>Requires a server restart</b> to be removed or replaced: the {@code fres-ignore} flag it
 * registers in WorldGuard cannot be unregistered, so it stays in WorldGuard's registry until the
 * server stops. {@code /fres reload} only reloads the config and is safe.</p>
 */
@ECPlugin(
        bstatsID = "17169"
)
public class FinalForgeRestrictorBukkitPlugin extends ECBukkitPlugin {

    private static final ECBootstrap<FinalForgeRestrictorBukkitPlugin> INSTANCE =
            ECBootstrap.of(FinalForgeRestrictorBukkitPlugin.class);

    /** The running plugin, or {@code null} before it is built and once it has shut down. */
    public static FinalForgeRestrictorBukkitPlugin get() {
        return INSTANCE.get();
    }

    @Override
    public void onECPluginEnablePre() {
        getPluginData().defineDebugModules(FFRDebugModule.values());
    }

    @Override
    public void onECPluginEnable() {
        ECPluginData pluginData = getPluginData();

        getLog().info("Registering Commands...");
        CommandRegisterer.registerCommands(pluginData);

        getLog().info("Registering Listeners...");
        ECListener.register(pluginData, PlayerListener.class);
    }

    /**
     * Configuration waits for the first tick because loading it asks the server which of the seven
     * protection plugins are enabled - an answer that is only complete once every plugin has enabled.
     * The WorldGuard flag is planted in the same window, and only here: WorldGuard keeps a flag under
     * its name forever, so a reload must not try to plant it again.
     */
    @Override
    public Runnable runOnFirstTick() {
        return () -> {
            getLog().info("Loading Configuration...");
            ConfigManager.initialize(getPluginData());

            if (EverNifeCore.getPlatform().isPluginEnabled("WorldGuard")) {
                getLog().info("Creating WorldGuard flag: 'fres-ignore'");
                WorldGuardIntegration.initialize();
            }
        };
    }

    @Override
    public void onECPluginShutdown() {
        ConfigManager.shutdown();
    }

    @Override
    public void onECPluginReload() {
        ConfigManager.initialize(getPluginData());
    }

}
