/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.Generated;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    WOOD(0, "wood"),
    STONE(1, "stone"),
    IRON(2, "iron"),
    GOLD(3, "gold"),
    DIAMOND(4, "diamond"),
    NETHERITE(5, "netherite"),
    COPPER(6, "copper"),
    UNKNOWN(-1, "unknown");

    final static private Map<String, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> registryNameMapping;
    final static private Map<String, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> materialMapping;
    final private int id;
    final private String material;

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO fromRegistryName(String string2) {
        return registryNameMapping.computeIfAbsent(string2, string -> Arrays.stream(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values()).filter(iCOIIRIRRICCHHCCHRIHCHIROCOOHO -> string.contains(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.material)).findFirst().orElse(UNKNOWN));
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO fromMaterial(String string) {
        if (string.equalsIgnoreCase("EMERALD")) {
            return DIAMOND;
        }
        return materialMapping.get(string.toLowerCase(Locale.ROOT));
    }

    public String toString() {
        return this.material;
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    public String getMaterial() {
        return this.material;
    }

    @Generated
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n2, String string2) {
        this.id = n2;
        this.material = string2;
    }

    static {
        registryNameMapping = new ConcurrentHashMap<String, ICOIIRIRRICCHHCCHRIHCHIROCOOHO>();
        materialMapping = Arrays.stream(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values()).collect(Collectors.toMap(ICOIIRIRRICCHHCCHRIHCHIROCOOHO::getMaterial, Function.identity()));
    }
}

