/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IOOIRIRICCIHRCHRIRIROHIRHICROH;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    SESSION("session"),
    DAY("day"),
    WEEK("week"),
    MONTH("month"),
    YEAR("year"),
    ALL_TIME("allTime");

    final private String id;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
        this.id = string2;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id(), new Object[0]);
    }

    static {
    }
}

