/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static float lerp(float f, float f2, float f3) {
        return f + (f2 - f) * f3;
    }

    public static float lerpYaw(float f, float f2, float f3) {
        f = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f);
        f2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f2);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(f, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(f, f2), f3);
    }

    public static double cubicHermite(double d, double d2, double d3, double d4, double d5) {
        double d6 = -0.5 * d + 1.5 * d2 - 1.5 * d3 + 0.5 * d4;
        double d7 = d - 2.5 * d2 + 2.0 * d3 - 0.5 * d4;
        double d8 = -0.5 * d + 0.5 * d3;
        return ((d6 * d5 + d7) * d5 + d8) * d5 + d2;
    }

    public static double cubicHermiteYaw(float f, float f2, float f3, float f4, float f5) {
        f = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f);
        f2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f2);
        f3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f3);
        f4 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f4);
        f2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(f, f2);
        f3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(f2, f3);
        f4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(f3, f4);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.cubicHermite(f, f2, f3, f4, f5);
    }

    public static float cubic(float f, float f2, float f3, float f4, float f5) {
        float f6 = f4 - f3 - f + f2;
        float f7 = f - f2 - f6;
        float f8 = f3 - f;
        return ((f6 * f5 + f7) * f5 + f8) * f5 + f2;
    }

    public static float cubicYaw(float f, float f2, float f3, float f4, float f5) {
        f = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f);
        f2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f2);
        f3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f3);
        f4 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(f4);
        f2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(f, f2);
        f3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(f2, f3);
        f4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(f3, f4);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.cubic(f, f2, f3, f4, f5);
    }

    public static float bezierX(float f, float f2, float f3, float f4) {
        float f5 = f3;
        float f6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezier(0.0f, f, f2, 1.0f, f3);
        float f7 = Math.copySign(0.1f, f3 - f6);
        while (Math.abs(f3 - f6) > f4) {
            float f8 = f7;
            f6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezier(0.0f, f, f2, 1.0f, f5 += f7);
            if (Math.copySign(f7, f3 - f6) == f8) continue;
            f7 *= -0.25f;
        }
        return f5;
    }

    public static float bezierX(float f, float f2, float f3) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezierX(f, f2, f3, 5.0E-4f);
    }

    public static float bezier(float f, float f2, float f3, float f4, float f5) {
        float f6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(f, f2, f5);
        float f7 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(f2, f3, f5);
        float f8 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(f3, f4, f5);
        float f9 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(f6, f7, f5);
        float f10 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(f7, f8, f5);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(f9, f10, f5);
    }

    public static float normalizeYaw(float f, float f2) {
        float f3 = f - f2;
        if (f3 > 180.0f || f3 < -180.0f) {
            f3 = Math.copySign(360.0f - Math.abs(f3), f3);
            return f + f3;
        }
        return f2;
    }

    public static float envelope(float f, float f2, float f3) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.envelope(f, 0.0f, f3, f2 - f3, f2);
    }

    public static float envelope(float f, float f2, float f3, float f4, float f5) {
        if (f < f2 || f > f5) {
            return 0.0f;
        }
        if (f < f3) {
            return (f - f2) / (f3 - f2);
        }
        if (f > f4) {
            return 1.0f - (f - f4) / (f5 - f4);
        }
        return 1.0f;
    }

    public static double lerp(double d, double d2, double d3) {
        return d + (d2 - d) * d3;
    }

    public static double lerpYaw(double d, double d2, double d3) {
        d = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(d);
        d2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(d2);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(d, d2), d3);
    }

    public static double cubic(double d, double d2, double d3, double d4, double d5) {
        double d6 = d4 - d3 - d + d2;
        double d7 = d - d2 - d6;
        double d8 = d3 - d;
        return ((d6 * d5 + d7) * d5 + d8) * d5 + d2;
    }

    public static double cubicYaw(double d, double d2, double d3, double d4, double d5) {
        d = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(d);
        d2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(d2);
        d3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(d3);
        d4 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.wrapDegrees(d4);
        d2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(d, d2);
        d3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(d2, d3);
        d4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.normalizeYaw(d3, d4);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.cubic(d, d2, d3, d4, d5);
    }

    public static double bezierX(double d, double d2, double d3, double d4) {
        double d5 = d3;
        double d6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezier(0.0, d, d2, 1.0, d3);
        double d7 = Math.copySign((double)0.1f, d3 - d6);
        while (Math.abs(d3 - d6) > d4) {
            double d8 = d7;
            d6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezier(0.0, d, d2, 1.0, d5 += d7);
            if (Math.copySign(d7, d3 - d6) == d8) continue;
            d7 *= -0.25;
        }
        return d5;
    }

    public static double bezierX(double d, double d2, float f) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bezierX(d, d2, (double)f, (double)5.0E-4f);
    }

    public static double bezier(double d, double d2, double d3, double d4, double d5) {
        double d6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d, d2, d5);
        double d7 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d2, d3, d5);
        double d8 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d3, d4, d5);
        double d9 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d6, d7, d5);
        double d10 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d7, d8, d5);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lerp(d9, d10, d5);
    }

    public static double normalizeYaw(double d, double d2) {
        double d3 = d - d2;
        if (d3 > 180.0 || d3 < -180.0) {
            d3 = Math.copySign(360.0 - Math.abs(d3), d3);
            return d + d3;
        }
        return d2;
    }

    public static double envelope(double d, double d2, double d3) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.envelope(d, 0.0, d3, d2 - d3, d2);
    }

    public static double envelope(double d, double d2, double d3, double d4, double d5) {
        if (d < d2 || d > d5) {
            return 0.0;
        }
        if (d < d3) {
            return (d - d2) / (d3 - d2);
        }
        if (d > d4) {
            return 1.0 - (d - d4) / (d5 - d4);
        }
        return 1.0;
    }

    public static byte CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte by, byte by2, float f) {
        f = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.clamp(f, 0.0f, 1.0f);
        float f2 = (float)by + f * (float)(by2 - by);
        return (byte)f2;
    }

    public static byte OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byte by, byte by2, float f) {
        int n = (by2 - by + 16) % 16;
        int n2 = (by - by2 + 16) % 16;
        float f2 = n <= n2 ? (float)by + f * (float)n : (float)by - f * (float)n2;
        f2 = (f2 + 16.0f) % 16.0f;
        return (byte)f2;
    }
}

