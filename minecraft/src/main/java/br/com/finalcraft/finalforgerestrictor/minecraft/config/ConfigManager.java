package br.com.finalcraft.finalforgerestrictor.minecraft.config;

import br.com.finalcraft.evernifecore.config.ConfigFactory;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.locale.FCLocaleManager;
import br.com.finalcraft.everyconfig.config.Config;
import br.com.finalcraft.finalforgerestrictor.minecraft.command.CMDForgeRestrict;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.settings.FFResSettings;
import br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler.ProtectionPlugins;

public class ConfigManager {

    private static Config mainConfig;

    public static Config getMainConfig(){
        return mainConfig;
    }

    public static void initialize(ECPluginData pluginData){
        mainConfig = ConfigFactory.open(pluginData, "config.yml");

        //a holder nobody names is never mounted, and its LocaleMessage field stays null, printing
        //[LOCALE_NOT_DEFINED:...] at the player; each protection handler's own locale is loaded
        //by ProtectionPlugins when that handler is built
        FCLocaleManager.loadLocale(pluginData, CMDForgeRestrict.class);

        FFResSettings.initialize();
        ProtectionPlugins.initialize(pluginData);
    }

    public static void shutdown(){
        ProtectionPlugins.uninstall();
    }
}
