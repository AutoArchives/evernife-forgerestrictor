package br.com.finalcraft.finalforgerestrictor.minecraft.protectionhandler;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The world PvP rule the GriefPrevention and GriefPreventionPlus handlers ask before their claim checks. The handlers
 * themselves need those plugins' jars at runtime, so the rule is tested on its own.
 */
class WorldPvpRuleTest {

    @Test
    void aHitOnAMobIsNeverDeniedByTheWorldRule() {
        assertFalse(ProtectionHandler.deniedByWorldPvp(false, false), "a mob in a world without PvP");
        assertFalse(ProtectionHandler.deniedByWorldPvp(false, true));
    }

    @Test
    void aHitOnAPlayerFollowsTheWorldRule() {
        assertTrue(ProtectionHandler.deniedByWorldPvp(true, false), "PvP is off in this world");
        assertFalse(ProtectionHandler.deniedByWorldPvp(true, true));
    }
}
