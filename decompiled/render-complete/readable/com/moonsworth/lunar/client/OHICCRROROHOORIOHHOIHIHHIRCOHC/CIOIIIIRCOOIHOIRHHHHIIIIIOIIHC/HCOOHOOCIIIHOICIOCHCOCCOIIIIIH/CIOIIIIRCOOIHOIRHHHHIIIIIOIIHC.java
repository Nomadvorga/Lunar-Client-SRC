/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    SMALL("small", 1),
    NORMAL("normal", 2),
    LARGE("large", 3),
    AUTO("auto", 4);

    final private String id;
    final private int scale;

    @Override
    public String id() {
        return this.id;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2, int n2) {
        this.id = string2;
        this.scale = n2;
    }

    @Generated
    public int getScale() {
        return this.scale;
    }

    static {
    }
}

