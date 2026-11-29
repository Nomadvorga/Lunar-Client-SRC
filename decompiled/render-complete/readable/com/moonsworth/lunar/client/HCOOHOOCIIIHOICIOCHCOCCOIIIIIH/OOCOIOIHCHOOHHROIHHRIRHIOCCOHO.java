/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record {
    private final UUID OIICHHORICHRCCRORRIIHCRCORIOIC;
    private final String OIIHHHCROHHHOOOCCIOHORCHHIIHOI;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID, String string) {
        super();
        this.OIICHHORICHRCCRORRIIHCRCORIOIC = uUID;
        this.OIIHHHCROHHHOOOCCIOHORCHHIIHOI = string;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "uuid;username", "OIICHHORICHRCCRORRIIHCRCORIOIC", "OIIHHHCROHHHOOOCCIOHORCHHIIHOI"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "uuid;username", "OIICHHORICHRCCRORRIIHCRCORIOIC", "OIIHHHCROHHHOOOCCIOHORCHHIIHOI"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "uuid;username", "OIICHHORICHRCCRORRIIHCRCORIOIC", "OIIHHHCROHHHOOOCCIOHORCHHIIHOI"}, this, object);
    }

    public UUID uuid() {
        return this.OIICHHORICHRCCRORRIIHCRCORIOIC;
    }

    public String username() {
        return this.OIIHHHCROHHHOOOCCIOHORCHHIIHOI;
    }
}

