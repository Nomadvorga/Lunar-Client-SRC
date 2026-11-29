/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    SECONDS_30("thirtySixtySeconds", 30),
    MINUTE_1("oneTwoMinute", 60),
    MINUTES_2("twoFourMinutes", 120),
    MINUTES_5("fiveTenMinutes", 300);

    final private String id;
    final private long ms;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, int n2) {
        this.id = string2;
        this.ms = (long)n2 * 1000L;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public long getMs() {
        return this.ms;
    }

    static {
    }
}

