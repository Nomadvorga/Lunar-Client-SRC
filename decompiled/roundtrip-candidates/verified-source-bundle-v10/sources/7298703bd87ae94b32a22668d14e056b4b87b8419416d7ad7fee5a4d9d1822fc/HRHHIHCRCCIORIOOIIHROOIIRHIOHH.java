/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

public class HRHHIHCRCCIORIOOIIHROOIIRHIOHH {
    private static final int CRCHOHORHOHHHHHRIRCRROCCIRHHHO = 8192;
    private static final int ORORCIRIRRIIIHOOHIOOHOCCCCCIHH = 16384;
    private static final double ICIHOOHIRRIIRRROOCCCCCCOIIOICC = Math.PI * 2;
    private static final double[] IHCRCIIIICRRHOCCCIRROHHOCOOORO = new double[8192];

    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH() {
        super();
    }

    public static double sin(double d) {
        return HRHHIHCRCCIORIOOIIHROOIIRHIOHH.IOHORHROICOIIHOCIHCRCCIOHHIHRH(d - 1.5707963267948966);
    }

    public static double IOHORHROICOIIHOCIHCRCCIOHHIHRH(double d) {
        int n = (int)(d / (Math.PI * 2) % 1.0 * 16384.0);
        if (n < 0) {
            n += 16384;
        }
        if (n >= 8192) {
            return -IHCRCIIIICRRHOCCCIRROHHOCOOORO[n - 8192];
        }
        return IHCRCIIIICRRHOCCCIRROHHOCOOORO[n];
    }

    public static void CICRIOOHHOHRHIHHRIHHIOHRRICRCI() {
        double d = 0.0;
        double d2 = 0.0;
        for (int i = -200000000; i < 800000000; ++i) {
            double d3 = (double)i / 1.0E8;
            double d4 = Math.sin(d3);
            double d5 = HRHHIHCRCCIORIOOIIHROOIIRHIOHH.sin(d3);
            double d6 = Math.abs(d4 - d5);
            d2 += d6;
            if (d6 > d) {
                d = d6;
            }
        }
        System.err.println("[LC Fast Math] Average error: " + d2 / 1.0E9);
        System.err.println("[LC Fast Math] Maximum error: " + d);
    }

    static {
        for (int i = 0; i < 8192; ++i) {
            HRHHIHCRCCIORIOOIIHROOIIRHIOHH.IHCRCIIIICRRHOCCCIRROHHOCOOORO[i] = Math.cos((double)((float)i / 8192.0f) * Math.PI);
        }
    }
}

