package br.com.finalcraft.finalforgerestrictor.minecraft.integration.worldguard;

import br.com.finalcraft.evernifecore.minecraft.protection.worldguard.WGPlatform;
import br.com.finalcraft.finalforgerestrictor.minecraft.FinalForgeRestrictorBukkitPlugin;
import br.com.finalcraft.finalforgerestrictor.minecraft.integration.worldguard.flags.ForgeResIgnoreFlag;

public class WorldGuardIntegration {

    public static void initialize(){
        WGPlatform.getInstance().registerFlag(ForgeResIgnoreFlag.instance, FinalForgeRestrictorBukkitPlugin.get());
    }

}
