/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    NONE("none"),
    TAIGA("taiga"),
    EXTREME_HILLS("extreme_hills"),
    JUNGLE("jungle"),
    MESA("mesa"),
    PLAINS("plains"),
    SAVANNA("savanna"),
    ICY("icy"),
    THEEND("the_end"),
    BEACH("beach"),
    FOREST("forest"),
    OCEAN("ocean"),
    DESERT("desert"),
    RIVER("river"),
    SWAMP("swamp"),
    MUSHROOM("mushroom"),
    NETHER("nether"),
    UNDERGROUND("underground"),
    MOUNTAIN("mountain");

    public final String name;
    public static final Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> BY_NAME;

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2) {
        this.name = string2;
    }

    public String getName() {
        return this.name;
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC byName(String string) {
        return BY_NAME.get(string);
    }

    static {
        BY_NAME = Arrays.stream(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()).collect(Collectors.toMap(CRRRHIIOROHIIOHRHHHRHOHIHCROHC::getName, cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC));
    }
}

