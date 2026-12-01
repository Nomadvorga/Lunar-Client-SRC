/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import lombok.Generated;

public final class COCOIIIHIRCIHIRRROHHRIRIHHOOCR {
    public static float HRCICCIHHCRCROOIHHCIIHRHOIHOOI(float f, float f2, float f3) {
        return f < f2 ? f2 : (f > f3 ? f3 : f);
    }

    public static double HHHIHHHCCHIORIOORIHOICHOORCOOR(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d, d3));
    }

    public static float IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    public static int CICIOCIOOCROCIORCRHOHHRRIOOHHI(int n, int n2, int n3) {
        return Math.max(n2, Math.min(n, n3));
    }

    public static int CHHOCHRCRRORIOIHOOCCCHIHRIHROC(double d) {
        int n = (int)d;
        return d > (double)n ? n + 1 : n;
    }

    public static int ORHCIRRHIIIOHOCOOIOIRORIOCCICR(double d) {
        int n = (int)d;
        return d < (double)n ? n - 1 : n;
    }

    public static int CRIHCRIRROOHHOHCCHOCIICHHIRRHR(double d) {
        int n = (int)d;
        return d < (double)n ? n - 1 : n;
    }

    public static double RCRCIRCCHIIHOCCRRICHICCCRHRHIH(double d, double d2, double d3) {
        return Math.min(Math.max(d, d2), d3);
    }

    public static float OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    public static float IHRRIHORRHOCOIOROOCIHROHHCOIRH(float f) {
        f %= 360.0f;
        if (f >= 180.0f) {
            f -= 360.0f;
        }
        if (f < -180.0f) {
            f += 360.0f;
        }
        return f;
    }

    public static double OHICCRROROHOORIOHHOIHIHHIRCOHC(double d) {
        d %= 360.0;
        if (d >= 180.0) {
            d -= 360.0;
        }
        if (d < -180.0) {
            d += 360.0;
        }
        return d;
    }

    public static float lerp(float f, float f2, float f3) {
        return f3 >= 1.0f ? f2 : (f3 <= 0.0f ? f : f + (f2 - f) * f3);
    }

    public static double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double d, double d2, float f) {
        return f >= 1.0f ? d2 : (f <= 0.0f ? d : d + (d2 - d) * (double)f);
    }

    public static float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, float f2, float f3, float f4, float f5) {
        return (f - f2) / (f3 - f2) * (f5 - f4) + f4;
    }

    public static double HRIIORRRCCIIHRRIOHOHHIHROCIOHI(double d, double d2, double d3, double d4) {
        double d5 = d - d3;
        double d6 = d2 - d4;
        return d5 * d5 + d6 * d6;
    }

    public static boolean CCHRCIIOCOOCHICHORRHRRORCHOIOH(double d, double d2, double d3) {
        return Math.abs(d - d2) < d3;
    }

    @Generated
    private COCOIIIHIRCIHIRRROHHRIRIHHOOCR() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

