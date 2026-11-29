/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

public enum COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
    MAINHAND,
    OFFHAND,
    FEET,
    LEGS,
    CHEST,
    HEAD;

    private static final COOCOOOHIOOOOCHRIRIRORHOHIOCHR[] armor;

    private COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR[] armorValues() {
        return armor;
    }

    static {
        armor = new COOCOOOHIOOOOCHRIRIRORHOHIOCHR[]{FEET, LEGS, CHEST, HEAD};
    }
}

