/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static double CRIHCRIRROOHHOHCCHOCIICHHIRRHR(double d, double d2) {
        double d3 = Math.abs(d2 - d);
        if (d3 > 180.0) {
            d += d < d2 ? 360.0 : -360.0;
        }
        return d;
    }

    public static double OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(double d) {
        return (d % 360.0 + 360.0) % 360.0;
    }
}

