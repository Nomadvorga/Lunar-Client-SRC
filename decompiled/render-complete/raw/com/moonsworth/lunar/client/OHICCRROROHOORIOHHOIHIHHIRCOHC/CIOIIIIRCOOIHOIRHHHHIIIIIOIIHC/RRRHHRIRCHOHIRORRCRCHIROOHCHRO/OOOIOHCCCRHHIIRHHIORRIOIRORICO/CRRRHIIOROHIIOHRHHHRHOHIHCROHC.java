/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.util.HashSet;
import java.util.Set;
import lombok.Generated;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    HUB("Hub", "hub"),
    GOLD_MINE("Gold Mine", "mining_1"),
    DEEP_CAVERNS("Deep Caverns", "mining_2"),
    END("The End", "combat_3"),
    CRIMSON_ISLES("Crimson Isle", "crimson_isle"),
    DUNGEON("Dungeon", "dungeon"),
    DWARVEN_MINES("Dwarven Mines", "mining_3"),
    CRYSTAL_HOLLOWS("Crystal Hollows", "crystal_hollows"),
    FARMING_ISLANDS("The Farming Islands", "farming_1"),
    DUNGEON_HUB("Dungeon Hub", "dungeon_hub"),
    SPIDERS_DEN("Spider's Den", "combat_1"),
    PARK("The Park", "foraging_1"),
    RIFT("The Rift", "rift"),
    ISLAND("Private Island", "dynamic"),
    GARDEN("Garden", "garden"),
    JERRY("Jerry's Workshop", "winter"),
    KUUDRA("Kuudra", "kuudra"),
    MINESHAFT("Mineshaft", "mineshaft"),
    BACKWATER_BAYOU("Backwater Bayou", "fishing_1"),
    GALATEA("Galatea", "foraging_2"),
    LOTUS_ATOLL("Lotus Atoll", "lotus_atoll"),
    UNKNOWN("Unknown", ""),
    NONE("None", "");

    private final String mapValue;
    private final String mode;

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC getByMapValue(String string) {
        if (string == null) {
            return NONE;
        }
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getMapValue().equals(string)) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        return NONE;
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC getByMode(String string) {
        if (string == null) {
            return NONE;
        }
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getMode().equals(string)) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        return NONE;
    }

    @Override
    public String id() {
        return this.mapValue;
    }

    public static Set<String> ids() {
        HashSet<String> hashSet = new HashSet<String>();
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            hashSet.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.id());
        }
        return hashSet;
    }

    public boolean containsPowderSources() {
        return this == DWARVEN_MINES || this == CRYSTAL_HOLLOWS || this == MINESHAFT;
    }

    public boolean containsWhisperSources() {
        return this == GALATEA;
    }

    public boolean isMiningIsland() {
        return this == DWARVEN_MINES || this == CRYSTAL_HOLLOWS || this == MINESHAFT || this == DEEP_CAVERNS || this == GOLD_MINE;
    }

    public boolean containsGemstones() {
        return this.containsPowderSources() || this == CRIMSON_ISLES;
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, String string3) {
        this.mapValue = string2;
        this.mode = string3;
    }

    @Generated
    public String getMapValue() {
        return this.mapValue;
    }

    @Generated
    public String getMode() {
        return this.mode;
    }

    static {
    }
}

