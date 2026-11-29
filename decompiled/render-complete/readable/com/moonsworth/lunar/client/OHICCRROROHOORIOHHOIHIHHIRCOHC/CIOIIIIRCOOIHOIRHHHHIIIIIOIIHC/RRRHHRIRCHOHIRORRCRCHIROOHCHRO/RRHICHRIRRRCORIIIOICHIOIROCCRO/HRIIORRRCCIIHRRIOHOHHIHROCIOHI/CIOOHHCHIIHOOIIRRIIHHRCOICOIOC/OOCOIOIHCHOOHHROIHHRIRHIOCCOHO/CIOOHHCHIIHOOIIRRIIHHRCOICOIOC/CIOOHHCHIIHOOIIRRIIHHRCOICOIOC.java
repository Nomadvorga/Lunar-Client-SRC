/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Random;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static final private double RCIORIHHHOHIIOIOHOHCRCORIHCICC = 1.0;
    static final private double HCHCIHOIOHRHRHIIRIRCRIRIICORHI = 0.02;
    static final private Random HRIICHRCRRCIROCIOOROROHIIHIHOO = new Random();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int[] nArray, int[] nArray2, double[] dArray, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        double d = Math.sqrt(Math.pow(nArray[0] - nArray2[0], 2.0) + Math.pow(nArray[1] - nArray2[1], 2.0) + Math.pow(nArray[2] - nArray2[2], 2.0));
        int n = (int)Math.ceil(d * 1.0);
        double d2 = (double)(nArray2[0] - nArray[0]) / d * 0.02;
        double d3 = (double)(nArray2[1] - nArray[1]) / d * 0.02;
        double d4 = (double)(nArray2[2] - nArray[2]) / d * 0.02;
        for (int i = 0; i < n; ++i) {
            double d5 = (double)i + HRIICHRCRRCIROCIOOROROHIIHIHOO.nextDouble();
            double d6 = d5 / (double)n;
            double d7 = (double)nArray[0] * (1.0 - d6) + (double)nArray2[0] * d6 + dArray[0];
            double d8 = (double)nArray[1] * (1.0 - d6) + (double)nArray2[1] * d6 + dArray[1];
            double d9 = (double)nArray[2] * (1.0 - d6) + (double)nArray2[2] * d6 + dArray[2];
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d7, d8, d9, d2, d3, d4, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, double d3, double d4, double d5, double d6, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$spawnParticle(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, true, d, d2, d3, d4, d5, d6, new int[0]);
    }

    static {
    }
}

