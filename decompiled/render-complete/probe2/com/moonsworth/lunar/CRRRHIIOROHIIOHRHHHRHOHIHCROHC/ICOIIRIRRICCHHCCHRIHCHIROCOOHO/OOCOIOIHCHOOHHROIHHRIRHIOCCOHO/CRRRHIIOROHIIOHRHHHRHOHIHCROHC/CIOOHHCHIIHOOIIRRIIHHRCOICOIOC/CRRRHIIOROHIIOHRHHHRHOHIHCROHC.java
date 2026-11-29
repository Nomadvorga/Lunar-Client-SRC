/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    PICKUP,
    QUICK_MOVE,
    SWAP,
    CLONE,
    THROW,
    QUICK_CRAFT,
    PICKUP_ALL;


    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC fromId(int n) {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()[n];
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC fromVanilla(Enum<?> enum_) {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.fromId(enum_.ordinal());
    }

    public int toId() {
        return this.ordinal();
    }

    public <T extends Enum<T>> T toVanilla(T[] TArray) {
        return TArray[this.ordinal()];
    }

    static {
    }
}

