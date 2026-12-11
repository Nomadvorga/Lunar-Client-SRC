package dev.renderhud.inventorypack.settings;

import dev.lunarmodules.modules.inventorymod.InventoryMod;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class InventoryProfileColorsTest {
    @Test void wholeProfileLoadsReplaceSparseColorAndChromaState() {
        var inventory = new InventoryMod(28);
        inventory.initialize();
        InventoryProfileColors.install(inventory);
        var color = inventory.locking.color;
        var identity = color.chroma;
        int defaults = color.defaults();
        color.set(0xff112233);
        color.chroma.set(true);
        color.speed.set(73);
        inventory.load(Map.of("version", 26));
        assertEquals(defaults, color.get());
        assertFalse(color.chroma.get());
        assertEquals(40, color.speed.get());
        assertSame(identity, color.chroma);

        color.set(0xff334455);
        inventory.load(Map.of("version", 26, "SLOT_LOCKING", Map.of("options",
                Map.of("slotLockingColorOption", Map.of("chroma", true)))));
        assertEquals(defaults, color.get());
        assertTrue(color.chroma.get());
        Map<String, Object> saved = inventory.save();
        inventory.load(Map.of("version", 26));
        inventory.load(saved);
        assertEquals(saved, inventory.save());
        assertTrue(color.chroma.get());
    }
}
