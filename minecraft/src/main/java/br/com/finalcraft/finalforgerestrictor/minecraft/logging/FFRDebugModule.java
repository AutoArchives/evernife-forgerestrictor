package br.com.finalcraft.finalforgerestrictor.minecraft.logging;

import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.logger.debug.IDebugModule;
import br.com.finalcraft.finalforgerestrictor.minecraft.FinalForgeRestrictorBukkitPlugin;

public enum FFRDebugModule implements IDebugModule {
    ITEM_REGISTRATION("Log each item Registration!", true),

    //Protection Handlers
    GRIEF_PREVENTION_PLUS("Debug related to GriefPreventionPlus!", true),
    GRIEF_PREVENTION("Debug related to GriefPrevention!", true),
    WORLD_GUARD("Debug related to WorldGuard!", true),
    PLOT_SQUARED("Debug related to PlotSquared!", true),
    IRIDIUM_SKY_BLOCK("Debug related to IridiumSkyBlock!", true),
    SUPERIOR_SKY_BLOCK("Debug related to SuperiorSkyBlock!", true),
    FACTIONS("Debug related to Factions!", true),
    ;

    private final String comment;
    private final boolean enabledByDefault;
    private boolean enabled = true;

    FFRDebugModule(String comment, boolean enabledByDefault) {
        this.comment = comment;
        this.enabledByDefault = enabledByDefault;
    }

    @Override
    public String getComment() {
        return comment;
    }

    @Override
    public boolean isEnabledByDefault() {
        return enabledByDefault;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public ECPluginData getPluginData() {
        FinalForgeRestrictorBukkitPlugin plugin = FinalForgeRestrictorBukkitPlugin.get();
        return plugin == null ? null : plugin.getPluginData();
    }
}
