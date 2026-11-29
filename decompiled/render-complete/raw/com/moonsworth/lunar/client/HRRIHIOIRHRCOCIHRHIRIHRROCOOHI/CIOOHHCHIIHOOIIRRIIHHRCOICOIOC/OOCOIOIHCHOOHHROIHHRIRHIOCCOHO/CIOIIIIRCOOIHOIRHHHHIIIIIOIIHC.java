/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    public static float wrapDegrees(float f) {
        if ((f %= 360.0f) >= 180.0f) {
            f -= 360.0f;
        }
        if (f < -180.0f) {
            f += 360.0f;
        }
        return f;
    }

    public static double wrapDegrees(double d) {
        if ((d %= 360.0) >= 180.0) {
            d -= 360.0;
        }
        if (d < -180.0) {
            d += 360.0;
        }
        return d;
    }

    public static int wrapDegrees(int n) {
        if ((n %= 360) >= 180) {
            n -= 360;
        }
        if (n < -180) {
            n += 360;
        }
        return n;
    }
}

