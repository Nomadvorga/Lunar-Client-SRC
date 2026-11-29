/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    TOP("top"),
    BOTTOM("bottom"),
    RIGHT("right"),
    LEFT("left");

    final private String id;

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string2) {
        this.id = string2;
    }

    static {
    }
}

