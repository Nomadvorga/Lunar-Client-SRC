package dev.renderhud.inventorypack;

import net.minecraft.SharedConstants;

/** Explicit mapping into the recovered client's version domain, never a semantic-version parse. */
public record InventoryPackEnvironment(String minecraftVersion, int versionOrdinal, int maximumVersionOrdinal) {
    /**
     * Authority: decompiled/genesis/versions.conf, v1_21_4 at lines 3308-3311:
     * ordinal: 28, exact-version: "1.21.4". Its last declared version has ordinal 40.
     * The recovered genesis version loader reads the .ordinal property verbatim.
     * Original Shiny Pots bytecode independently labels MC_VERSION >= 28 as 1.21.4+.
     * Pass this recovered ordinal directly to portable version gates.
     */
    public static final int MINECRAFT_1_21_4 = 28;
    public static final int MAXIMUM_DECLARED_ORDINAL = 40;

    public static InventoryPackEnvironment capture() {
        String version = SharedConstants.getGameVersion().getName();
        if (!"1.21.4".equals(version)) {
            throw new IllegalStateException("Inventory/Pack has no recovered version mapping for Minecraft " + version);
        }
        return new InventoryPackEnvironment(version, MINECRAFT_1_21_4, MAXIMUM_DECLARED_ORDINAL);
    }
}
