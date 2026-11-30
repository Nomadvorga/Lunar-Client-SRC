/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO;

import java.util.function.Supplier;
import lombok.Generated;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Enum<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> {
    private final String id;
    private final boolean dynamic;
    private Supplier<Object> replacement;
    private static final /* synthetic */ CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] $VALUES;

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] values() {
        return (CRRRHIIOROHIIOHRHHHRHOHIHCROHC[])$VALUES.clone();
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC valueOf(String string) {
        return Enum.valueOf(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, string);
    }

    public static String getReplacement(String string) {
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.id.equals(string)) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.replacement.get().toString();
        }
        return null;
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC getVariable(String string) {
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.id.equals(string)) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        return null;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public boolean isDynamic() {
        return this.dynamic;
    }

    @Generated
    public Supplier<Object> getReplacement() {
        return this.replacement;
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, boolean bl) {
        this.id = string2;
        this.dynamic = bl;
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, boolean bl, Supplier<Object> supplier) {
        this.id = string2;
        this.dynamic = bl;
        this.replacement = supplier;
    }

    private static /* synthetic */ CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] $values() {
        return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC[0];
    }

    static {
        $VALUES = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.$values();
    }
}

