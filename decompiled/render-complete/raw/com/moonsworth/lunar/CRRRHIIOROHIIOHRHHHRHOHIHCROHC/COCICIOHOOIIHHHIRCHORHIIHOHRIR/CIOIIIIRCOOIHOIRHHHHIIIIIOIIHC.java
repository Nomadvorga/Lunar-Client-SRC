/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR;

import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    SURVIVAL(0, "survival"),
    CREATIVE(1, "creative"),
    ADVENTURE(2, "adventure"),
    SPECTATOR(3, "spectator");

    public static final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC[] VALUES;
    private final int id;
    private final String name;

    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n2, String string2) {
        this.id = n2;
        this.name = string2;
    }

    public boolean isAdventure() {
        return this == ADVENTURE || this == SPECTATOR;
    }

    public boolean isCreative() {
        return this == CREATIVE;
    }

    public boolean isSurvivalOrAdventure() {
        return this == SURVIVAL || this == ADVENTURE;
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC getByID(int n) {
        for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : VALUES) {
            if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.id != n) continue;
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
        return SURVIVAL;
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC getByName(String string) {
        for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : VALUES) {
            if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.name.equals(string)) continue;
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
        return SURVIVAL;
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    static {
        VALUES = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values();
    }
}

