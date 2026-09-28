package br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler;

import br.com.finalcraft.evernifecore.EverNifeCore;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginManager;
import br.com.finalcraft.evernifecore.locale.FCLocaleManager;
import br.com.finalcraft.finalforgerestrictor.minecraft.FinalForgeRestrictorBukkitPlugin;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.ConfigManager;
import br.com.finalcraft.finalforgerestrictor.minecraft.logging.FFRDebugModule;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.integration.*;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ProtectionPlugins {

	public static GriefPreventionPlusHandler GriefPreventionPlus;
	public static GriefPreventionHandler GriefPrevention;
	public static WorldGuardHandler WorldGuard;
	public static PlotSquaredHandler PlotSquared;
	public static IridiumSkyBlockHandler IridiumSkyBlock;
	public static SuperiorSkyBlockHandler SuperiorSkyBlock;
	public static FactionsHandler Factions;
	private static final List<ProtectionHandler> ALL_ENABLED_HANDLERS = new ArrayList<>();

	public static void initialize(ECPluginData pluginData){
		uninstall();

		FinalForgeRestrictorBukkitPlugin.get().getLog().info("Initializing ProtectionHandlers...");

		GriefPreventionPlus = addProtectionHandler("GriefPreventionPlus", () -> new GriefPreventionPlusHandler(FFRDebugModule.GRIEF_PREVENTION_PLUS));
		GriefPrevention 	= addProtectionHandler("GriefPrevention", () -> new GriefPreventionHandler(FFRDebugModule.GRIEF_PREVENTION));
		WorldGuard 			= addProtectionHandler("WorldGuard", () -> new WorldGuardHandler(FFRDebugModule.WORLD_GUARD));
		PlotSquared 		= addProtectionHandler("PlotSquared", () -> new PlotSquaredHandler(FFRDebugModule.PLOT_SQUARED));
		IridiumSkyBlock 	= addProtectionHandler("IridiumSkyblock", () -> new IridiumSkyBlockHandler(FFRDebugModule.IRIDIUM_SKY_BLOCK));
		SuperiorSkyBlock 	= addProtectionHandler("SuperiorSkyblock2", () -> new SuperiorSkyBlockHandler(FFRDebugModule.SUPERIOR_SKY_BLOCK));
		Factions 			= addProtectionHandler("Factions", () -> new FactionsHandler(FFRDebugModule.FACTIONS));

		ConfigManager.getMainConfig().setComment("ProtectionIntegration", "List of plugins FinalForgeRestrictor will look up to enchance protection!");
		if (ConfigManager.getMainConfig().hasNewSeededDefaults()){
			ConfigManager.getMainConfig().save();
			ConfigManager.getMainConfig().clearNewSeededDefaults();
		}

		if (ALL_ENABLED_HANDLERS.size() == 0){
			FinalForgeRestrictorBukkitPlugin.get().getLog().warning("There are no suported protection plugins installed/enabled! FinalForgeRestrictor will not be able to enchance protection!");
		}
	}

	/**
	 * Drops every handler this plugin built. Called on shutdown and at the top of each
	 * {@link #initialize(ECPluginData)}, so a reload never leaves a handler of the previous run
	 * answering for a plugin that is no longer there.
	 */
	public static void uninstall(){
		ALL_ENABLED_HANDLERS.clear();
		GriefPreventionPlus = null;
		GriefPrevention = null;
		WorldGuard = null;
		PlotSquared = null;
		IridiumSkyBlock = null;
		SuperiorSkyBlock = null;
		Factions = null;
	}

	/**
	 * Builds and enables the handler when {@code pluginName} is enabled on the server and not turned
	 * off under {@code ProtectionIntegration} in the config, then loads the handler's
	 * {@code @FCLocale} messages into the plugin that ships its class - so a handler added by a
	 * third-party plugin gets its own messages too.
	 *
	 * <p>The supplier is what keeps this optional: the JVM only links the handler's third-party types
	 * when the lambda runs, so a server without the plugin never tries to resolve them - and the
	 * Throwable catch holds the NoClassDefFoundError of a version that no longer carries them.</p>
	 */
	public static <H extends ProtectionHandler> @Nullable H addProtectionHandler(String pluginName, Supplier<H> supplier){
		if (EverNifeCore.getPlatform().isPluginEnabled(pluginName) && ConfigManager.getMainConfig().getOrSetValueIfAbsent("ProtectionIntegration." + pluginName, true)){
			try {
				H handler = supplier.get();
				ALL_ENABLED_HANDLERS.add(handler);

				FCLocaleManager.loadLocale(ECPluginManager.getProvidingPlugin(handler.getClass()), true, handler.getClass());

				FinalForgeRestrictorBukkitPlugin.get().getLog().info(" - ProtectionHandler loaded: " + pluginName);

				return handler;
			}catch (Throwable t){
				FinalForgeRestrictorBukkitPlugin.get().getLog().severe("Failed to load ProtectionHandler: " + pluginName);
				t.printStackTrace();
			}
		}
		return null;
	}


	public static List<ProtectionHandler> getHandlers() {
		return ALL_ENABLED_HANDLERS;
	}

}
