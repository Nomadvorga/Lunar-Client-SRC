/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR;

import java.util.Arrays;
import java.util.Comparator;
import javax.annotation.Nullable;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    PEACEFUL(0, "peaceful"),
    EASY(1, "easy"),
    NORMAL(2, "normal"),
    HARD(3, "hard");

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] BY_ID;
    public int id;
    public String key;

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n2, String string2) {
        this.id = n2;
        this.key = string2;
    }

    public int getId() {
        return this.id;
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC byId(int n) {
        return BY_ID[n % BY_ID.length];
    }

    @Nullable
    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC byName(String string) {
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.key.equals(string)) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        return null;
    }

    public String getKey() {
        return this.key;
    }

    static {
        BY_ID = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC[])Arrays.stream(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()).sorted(Comparator.comparingInt(CRRRHIIOROHIIOHRHHHRHOHIHCROHC::getId)).toArray(CRRRHIIOROHIIOHRHHHRHOHIHCROHC[]::new);
    }
}

