package br.com.finalcraft.finalforgerestrictor.minecraft.api;

import br.com.finalcraft.finalforgerestrictor.minecraft.confiscation.ConfiscationManager;
import org.bukkit.entity.Player;

/**
 * Entry point for other plugins. Confiscating an inventory takes everything the player carries and
 * gives it back after a delay; a fake player, an empty inventory or one already confiscated is left
 * alone.
 */
public class FResAPI {

    /** Confiscates for the {@code confiscateTicks} set in the config. */
    public static void confiscateInventory(Player player) {
        ConfiscationManager.confiscateInventory(player);
    }

    /** Confiscates for {@code ticks} server ticks; below 1 does nothing. */
    public static void confiscateInventory(Player player, int ticks) {
        ConfiscationManager.confiscateInventory(player, ticks);
    }

}
