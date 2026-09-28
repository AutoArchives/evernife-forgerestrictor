package br.com.finalcraft.finalforgerestrictor.minecraft.confiscation;

import br.com.finalcraft.evernifecore.EverNifeCore;
import br.com.finalcraft.evernifecore.logger.ECLogger;
import br.com.finalcraft.evernifecore.minecraft.util.FCItemUtils;
import br.com.finalcraft.finalforgerestrictor.minecraft.FinalForgeRestrictorBukkitPlugin;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class ConfiscatedInventory {

	private Player player;
	private ItemStack[] confiscatedItems;
	private boolean hasBeenRestored;

	public ConfiscatedInventory(Player player) {
		this.player = player;
		this.confiscatedItems = player.getInventory().getContents().clone();
		player.getInventory().clear();
		player.setItemInHand(new ItemStack(Material.AIR));
	}

	public void restoreInventory() {
		if (!this.hasBeenRestored) {
			if (this.player.isOnline()) {
				this.player.getInventory().setContents(this.confiscatedItems);
				this.hasBeenRestored = true;
			} else {
				FinalForgeRestrictorBukkitPlugin plugin = FinalForgeRestrictorBukkitPlugin.get();
				//the restore is scheduled on the core, so it can run after this plugin shut down
				ECLogger log = plugin != null ? plugin.getLog() : EverNifeCore.getLog();
				log.warning("Couldn't restore " + this.player.getName() + "'s confiscated inventory, content: " + this.inventoryContent());
			}
		}
	}

	private String inventoryContent() {
		StringBuilder stringBuilder = new StringBuilder();
		for (ItemStack itemStack : this.confiscatedItems) {
			if (itemStack != null && itemStack.getType() != Material.AIR) {
				stringBuilder.append("\n  - " + FCItemUtils.getMinecraftIdentifier(itemStack));
			}
		}
		return stringBuilder.toString();
	}

}
