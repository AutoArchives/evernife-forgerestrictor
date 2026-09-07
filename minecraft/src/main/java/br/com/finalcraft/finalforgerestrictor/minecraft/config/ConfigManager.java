package br.com.finalcraft.finalforgerestrictor.minecraft.config;

import br.com.finalcraft.evernifecore.config.ConfigFactory;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.locale.FCLocaleManager;
import br.com.finalcraft.everyconfig.config.Config;
import br.com.finalcraft.finalforgerestrictor.minecraft.command.CMDForgeRestrict;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.settings.FFResSettings;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.ProtectionPlugins;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.integration.FactionsHandler;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.integration.GriefPreventionHandler;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.integration.GriefPreventionPlusHandler;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.integration.PlotSquaredHandler;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.integration.WorldGuardHandler;

public class ConfigManager {

    private static Config mainConfig;

    public static Config getMainConfig(){
        return mainConfig;
    }

    public static void initialize(ECPluginData pluginData){
        mainConfig = ConfigFactory.open(pluginData, "config.yml");

        //every @FCLocale holder outside the command tree: a holder nobody names is never mounted, and
        //its LocaleMessage field stays null, printing [LOCALE_NOT_DEFINED:...] at the player
        FCLocaleManager.loadLocale(pluginData,
                CMDForgeRestrict.class,
                WorldGuardHandler.class,
                GriefPreventionHandler.class,
                GriefPreventionPlusHandler.class,
                FactionsHandler.class,
                PlotSquaredHandler.class
        );

        FFResSettings.initialize();
        ProtectionPlugins.initialize(pluginData);
    }

    public static void shutdown(){
        ProtectionPlugins.uninstall();
    }
}
