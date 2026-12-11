package br.com.finalcraft.finalforgerestrictor.minecraft.config.settings;

import br.com.finalcraft.evernifecore.config.ConfigFactory;
import br.com.finalcraft.evernifecore.testing.junit.ECoreTest;
import br.com.finalcraft.everyconfig.config.Config;
import br.com.finalcraft.finalforgerestrictor.common.restricteditem.RestrictionType;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.ConfigManager;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.restricteditem.RestrictedItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.CleanupMode;
import org.junit.jupiter.api.io.TempDir;

import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * A config.yml in the layout the key-by-key reader wrote before the settings bean must read the same
 * through the bean, and saving it back must keep every key where it was - the runtime-written
 * RestrictedItems lists and the ProtectionIntegration toggles included.
 */
@ECoreTest
class FFResSettingsInstalledConfigTest {

    @Test
    void installedFileReadsTheSameAndKeepsItsKeys(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("config.yml");
        try (InputStream fixture = getClass().getResourceAsStream("/fixtures/config-3.0.1-before-settings-bean.yml")) {
            Files.copy(fixture, file);
        }
        Config config = ConfigFactory.open(file);

        FFResSettings.load(config);
        config.saveIfNewSeededDefaults();

        FFResSettings.Settings settings = FFResSettings.get().getSettings();
        assertEquals(40, settings.getConfiscateTicks());
        assertFalse(settings.isIgnoreFakePlayers());
        assertFalse(settings.isIgnoreVanillaToVanillaInteractions());
        assertEquals(Arrays.asList("world", "DIM-1"), settings.getWorlds());
        assertTrue(settings.isWorldEnabled("DIM-1"));
        assertFalse(settings.isWorldEnabled("DIM1"));

        Config reopened = ConfigFactory.open(file);
        assertEquals(40, reopened.getInt("Settings.confiscateTicks"));
        assertFalse(reopened.getBoolean("Settings.ignoreFakePlayers"));
        assertFalse(reopened.getBoolean("Settings.ignoreVanillaToVanillaInteractions"));
        assertEquals(Arrays.asList("world", "DIM-1"), reopened.getStringList("Settings.worlds"));
        assertEquals(Collections.singletonList("CHEST"), reopened.getStringList("RestrictedItems.Whitelist"));
        assertEquals(Collections.singletonList("30 | BOW"), reopened.getStringList("RestrictedItems.Ranged"));
        assertEquals(Collections.singletonList("10 | DIAMOND_PICKAXE:5"), reopened.getStringList("RestrictedItems.AoE"));
        assertFalse(reopened.getBoolean("ProtectionIntegration.WorldGuard", true));
        assertFalse(reopened.contains("settings"));

        String written = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
        assertFalse(written.contains("enabledWorlds"), written); //derived, never written back
        assertFalse(written.contains("allWorlds"), written);
    }

    @Test
    void anEditedListCommentGoesBackToTheCodesText(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("config.yml");
        Files.write(file, "RestrictedItems:\n  # edited by hand\n  Ranged: []\n".getBytes(StandardCharsets.UTF_8));
        Config config = ConfigFactory.open(file);
        Field mainConfig = ConfigManager.class.getDeclaredField("mainConfig");
        mainConfig.setAccessible(true);
        mainConfig.set(null, config);

        FFResSettings.loadRestrictedItems(RestrictionType.RANGED, "Items that cause damage from a long range!");
        config.saveIfDirty();

        assertEquals("Items that cause damage from a long range!", ConfigFactory.open(file).getComment("RestrictedItems.Ranged"));
    }

    @Test
    //the async save may still hold config.yml when JUnit cleans up on Windows
    void removingAnItemTakesItOutOfItsListInTheConfig(@TempDir(cleanup = CleanupMode.NEVER) Path tempDir) throws Exception {
        Path file = tempDir.resolve("config.yml");
        Files.write(file, "RestrictedItems:\n  Ranged:\n  - 30 | BOW\n  - 30 | DIAMOND_PICKAXE\n  AoE:\n  - 10 | BOW:5\n".getBytes(StandardCharsets.UTF_8));
        Config config = ConfigFactory.open(file);
        Field mainConfig = ConfigManager.class.getDeclaredField("mainConfig");
        mainConfig.setAccessible(true);
        mainConfig.set(null, config);
        FFResSettings.RESTRICTED_ITEMS.clear();
        try {
            FFResSettings.RESTRICTED_ITEMS.put(Material.BOW, new RestrictedItem(null, Material.BOW, null, 30, RestrictionType.RANGED));
            FFResSettings.RESTRICTED_ITEMS.put(Material.DIAMOND_PICKAXE, new RestrictedItem(null, Material.DIAMOND_PICKAXE, null, 30, RestrictionType.RANGED));

            FFResSettings.removeRestrictedItem(new ItemStack(Material.BOW));

            assertEquals(Collections.singletonList("30 | DIAMOND_PICKAXE"), config.getStringList("RestrictedItems.Ranged"));
            assertEquals(Collections.singletonList("10 | BOW:5"), config.getStringList("RestrictedItems.AoE"), "another list stays as it was");
        } finally {
            FFResSettings.RESTRICTED_ITEMS.clear();
        }
    }

    @Test
    void missingFileSeedsTheDefaults(@TempDir Path tempDir) {
        Path file = tempDir.resolve("config.yml");
        Config config = ConfigFactory.open(file);

        FFResSettings.load(config);
        config.saveIfNewSeededDefaults();

        Config reopened = ConfigFactory.open(file);
        assertEquals(3, reopened.getInt("Settings.confiscateTicks"));
        assertTrue(reopened.getBoolean("Settings.ignoreFakePlayers"));
        assertTrue(reopened.getBoolean("Settings.ignoreVanillaToVanillaInteractions"));
        assertEquals(Collections.singletonList("*"), reopened.getStringList("Settings.worlds"));
        assertTrue(FFResSettings.get().getSettings().isWorldEnabled("any_world"));
    }
}
