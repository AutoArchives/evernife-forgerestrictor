package br.com.finalcraft.finalforgerestrictor.minecraft.config.settings;

import br.com.finalcraft.everyconfig.annotation.Comment;
import br.com.finalcraft.everyconfig.annotation.Key;
import br.com.finalcraft.everyconfig.annotation.PostLoad;
import br.com.finalcraft.everyconfig.config.Config;
import br.com.finalcraft.everyconfig.config.section.ConfigSection;
import br.com.finalcraft.finalforgerestrictor.common.restricteditem.RestrictionType;
import br.com.finalcraft.finalforgerestrictor.minecraft.FinalForgeRestrictorBukkitPlugin;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.ConfigManager;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.restricteditem.RestrictedItem;
import br.com.finalcraft.finalforgerestrictor.minecraft.logging.FFRDebugModule;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * The {@code Settings} block of config.yml, bound as a bean and reachable through {@link #get()}, plus
 * the restricted-item registry. The {@code RestrictedItems} lists stay outside the bean and are read
 * key by key, because {@code /fres addHand} and {@code /fres list} rewrite them at runtime.
 */
@Getter
@Setter
public class FFResSettings {

	//defaults until the first tick loads config.yml: the listener is registered one tick earlier
	private static FFResSettings INSTANCE = new FFResSettings();

	public static FFResSettings get() {
		return INSTANCE;
	}

	public static Multimap<Material, RestrictedItem> RESTRICTED_ITEMS = HashMultimap.create();

	@Key("Settings")
	private Settings settings = new Settings();

	@Data
	public static class Settings {

		@Comment("How much time will the player's inventory be confiscated!")
		private int confiscateTicks = 3;

		@Comment("Should FakePlayers be ignored on the cancel-event system?")
		private boolean ignoreFakePlayers = true;

		@Comment({"Should Vanilla to Vanilla interactions be ignored on the cancel-event system?",
				"Usually normal protections plugins already handle these cases so we disable",
				"these checks to improve performance!",
				"",
				"But in some cases, some servers-core might behave differently and you might",
				"want to enable this extra protection!"})
		private boolean ignoreVanillaToVanillaInteractions = true;

		@Comment("Worlds this plugin will protected! The '*' means all Worlds!")
		private List<String> worlds = new ArrayList<>(Arrays.asList("*"));

		// Derived: no getter/setter, because the binder writes back every bean property a getter exposes.
		@Getter(AccessLevel.NONE)
		@Setter(AccessLevel.NONE)
		private transient Set<String> enabledWorlds = new HashSet<>();

		@Getter(AccessLevel.NONE)
		@Setter(AccessLevel.NONE)
		private transient boolean allWorlds = true;

		@PostLoad
		private void indexWorlds() {
			enabledWorlds = new HashSet<>(worlds);
			allWorlds = enabledWorlds.contains("*");
		}

		/** Whether the world named {@code worldName} is protected: listed in {@code worlds}, or every world through {@code *}. */
		public boolean isWorldEnabled(String worldName) {
			return allWorlds || enabledWorlds.contains(worldName);
		}
	}

	/** Binds the {@code Settings} block onto a fresh defaults instance and publishes it as {@link #get()}; seeding stays in memory. */
	static void load(Config config) {
		INSTANCE = config.getOrMergeValue("", new FFResSettings());
	}

	public static void initialize() {
		RESTRICTED_ITEMS.clear();

		load(ConfigManager.getMainConfig());

		loadRestrictedItems(
				RestrictionType.WHITELIST,
				"Items and Blocks that this plugin will ignore!" +
						"\nIf the player is holding an item from this list, this plugin will not confiscate his inventory!" +
						"\nAnd if the player is interacting with a specific Block from this list, this plugin will not cancel the event!"
		);

		loadRestrictedItems(
				RestrictionType.RANGED,
				"Items that cause damage from a long range!" +
						"\nItems like Explosive Crossbrows, explosive wands, etc!"
		);

		loadRestrictedItems(
				RestrictionType.AOE,
				"Items that cause damage around the player!" +
						"\nItems like Hammers, twilight Horns, etc!"
		);

		for (RestrictionType type : RestrictionType.values()) {
			long count = RESTRICTED_ITEMS.values().stream().filter(restrictedItem -> restrictedItem.getType() == type).count();
			FinalForgeRestrictorBukkitPlugin.get().getLog().info("[{}] Loaded {} restricted item(s)!", type.getKey(), count);
		}

		ConfigManager.getMainConfig().saveIfNewSeededDefaults();
		ConfigManager.getMainConfig().saveIfDirty();
	}

	static void loadRestrictedItems(RestrictionType type, String comment){
		int line = 0;
		Config config = ConfigManager.getMainConfig();
		ConfigSection section = config.getConfigSection("RestrictedItems." + type.getKey());
		List<String> serializedItems = section.getOrSetValueIfAbsent("", new ArrayList<String>());
		if (!comment.equals(config.getComment(section.getPath()))) {
			config.setComment(section.getPath(), comment); //the code's text wins over an edited one
		}
		for (String serializedItemWithRange : serializedItems) {
			line++;
			try {
				RestrictedItem newRestrictedItem = RestrictedItem.deserialize(serializedItemWithRange, type);

				//Check if this was already not registered on the other list
				RestrictedItem existing = getRestrictedItem(newRestrictedItem.getItemStack());
				if (existing != null){
					FinalForgeRestrictorBukkitPlugin.get().getLog().warning("There Item [" + serializedItemWithRange + "] is already restricted under the list: " + existing.getType());
					FinalForgeRestrictorBukkitPlugin.get().getLog().warning("Ignoring the new one from the list <" + type + "> at line: " + line);
					continue;
				}

				FFRDebugModule.ITEM_REGISTRATION.debug("({}) Adding restricted item: [{}]", type.getKey(), newRestrictedItem.serialize());
				RESTRICTED_ITEMS.put(newRestrictedItem.getMaterial(), newRestrictedItem);
			}catch (Exception e){
				//spelled out: this ConfigSection has no toString, and the line must still name the file and the list
				File file = section.getConfig().getFile();
				String where = "ConfigSection{configFile=" + (file == null ? null : file.getAbsolutePath()) + ", path='" + section.getPath() + "'}";
				FinalForgeRestrictorBukkitPlugin.get().getLog().warning("Failed to load RestrictedItem from: {}", where);
				FinalForgeRestrictorBukkitPlugin.get().getLog().warning("Line [" + line + "]  -->   " + serializedItemWithRange);
				e.printStackTrace();
			}
		}
	}

	public static boolean isWorldEnabled(World world){
		return INSTANCE.settings.isWorldEnabled(world.getName());
	}

	public static void removeRestrictedItem(ItemStack itemStack){
		Set<RestrictionType> changed = new HashSet<>();
		RESTRICTED_ITEMS.get(itemStack.getType()).removeIf(restrictedItem -> {
			boolean match = restrictedItem.match(itemStack);
			if (match) changed.add(restrictedItem.getType());
			return match;
		});
		if (changed.isEmpty()) return;

		//without the write the item comes back from config.yml on the next reload
		changed.forEach(FFResSettings::writeList);
		ConfigManager.getMainConfig().saveAsync();
	}

	public static @Nullable RestrictedItem getRestrictedItem(ItemStack itemStack){
		for (RestrictedItem restrictedItem : RESTRICTED_ITEMS.get(itemStack.getType())) {
			if (restrictedItem.match(itemStack)){
				return restrictedItem;
			}
		}
		return null;
	}

	public static @Nullable RestrictedItem getRestrictedItem(Block block){
		for (RestrictedItem restrictedItem : RESTRICTED_ITEMS.get(block.getType())) {
			if (restrictedItem.match(block)){
				return restrictedItem;
			}
		}
		return null;
	}

	public static void addRestrictedItem(RestrictedItem restrictedItem){
		RESTRICTED_ITEMS.put(restrictedItem.getMaterial(), restrictedItem);
		writeList(restrictedItem.getType());
		ConfigManager.getMainConfig().saveAsync();
	}

	/**
	 * Writes {@code type}'s list into config.yml from memory - only that type's own list: writing every list into the
	 * one that changed is what used to file items under the wrong restriction, and the boot after that dropped them as
	 * duplicates.
	 */
	static void writeList(RestrictionType type){
		ConfigManager.getMainConfig().setValue("RestrictedItems." + type.getKey(),
				RESTRICTED_ITEMS.values().stream()
						.filter(item -> item.getType() == type)
						.map(RestrictedItem::serialize)
						.collect(Collectors.toList())
		);
	}
}
