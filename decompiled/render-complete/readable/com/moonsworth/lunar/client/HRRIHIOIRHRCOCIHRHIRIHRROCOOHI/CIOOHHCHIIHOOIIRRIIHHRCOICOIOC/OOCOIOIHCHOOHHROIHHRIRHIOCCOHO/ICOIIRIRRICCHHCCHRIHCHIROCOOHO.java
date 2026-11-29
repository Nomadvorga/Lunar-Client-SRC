/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public static int clamp(int n, int n2, int n3) {
        return n < n2 ? n2 : (n > n3 ? n3 : n);
    }

    public static float clamp(float f, float f2, float f3) {
        return f < f2 ? f2 : (f > f3 ? f3 : f);
    }

    public static double clamp(double d, double d2, double d3) {
        return d < d2 ? d2 : (d > d3 ? d3 : d);
    }

    public static int cycler(int n, int n2, int n3) {
        return n < n2 ? n3 : (n > n3 ? n2 : n);
    }

    public static float cycler(float f, float f2, float f3) {
        return f < f2 ? f3 : (f > f3 ? f2 : f);
    }

    public static double cycler(double d, double d2, double d3) {
        return d < d2 ? d3 : (d > d3 ? d2 : d);
    }
}

