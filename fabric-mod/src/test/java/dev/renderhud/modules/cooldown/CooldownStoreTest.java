package dev.renderhud.modules.cooldown;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CooldownStoreTest {
    @Test
    void messageEntriesReplaceRemoveResetAndExpire() {
        CooldownStore store = new CooldownStore();
        store.display("Test", 1_000, "minecraft:ender_pearl", null, 100);
        assertEquals(1, store.messageEntries(100).size());
        store.display("Test", 2_000, "minecraft:golden_sword", null, 200);
        assertEquals(2_000, store.messageEntries(200).get("Test").durationMillis());
        store.remove("Test");
        assertTrue(store.messageEntries(200).isEmpty());
        store.display("Test", 1_000, "minecraft:ender_pearl", null, 100);
        store.reset();
        assertTrue(store.messageEntries(100).isEmpty());
        store.display("Expired", 100, "minecraft:ender_pearl", null, 0);
        assertTrue(store.messageEntries(100).isEmpty());
    }

    @Test
    void fallbackMapContainsCombatTagAndEnderPearlOnlyWhenSelected() {
        CooldownStore store = new CooldownStore();
        assertTrue(store.active(false, 0).containsKey("CombatTag"));
        assertTrue(store.active(false, 0).containsKey("EnderPearl"));
        assertEquals("minecraft:golden_sword", store.active(false, 0).get("CombatTag").iconId());
        assertEquals("minecraft:ender_pearl", store.active(false, 0).get("EnderPearl").iconId());
        store.display("Server", 10_000, "minecraft:clock", null, 0);
        assertEquals(1, store.active(false, 0).size());
        assertEquals(2, store.active(true, 0).size());
    }
}
