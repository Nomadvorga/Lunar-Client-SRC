/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public enum HHOROIOROHOCRHCRCCCHORRCIORIRI {
    TRUE,
    FALSE,
    DEFAULT;


    private HHOROIOROHOCRHCRCCCHORRCIORIRI() {
    }

    public Boolean asBoolean() {
        if (this == DEFAULT) {
            return null;
        }
        return this == TRUE ? Boolean.TRUE : Boolean.FALSE;
    }

    public boolean asPrimitive() {
        return this == TRUE;
    }

    public static HHOROIOROHOCRHCRCCCHORRCIORIRI fromBoolean(Boolean bl) {
        if (bl == null) {
            return DEFAULT;
        }
        return bl != false ? TRUE : FALSE;
    }

    public static boolean equals(Boolean bl, Boolean bl2) {
        if (bl == null) {
            return bl2 == null;
        }
        return bl.equals(bl2);
    }

    static {
    }
}

