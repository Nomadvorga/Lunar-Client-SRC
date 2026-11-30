/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import org.joml.Vector3ic;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static int CCCIIRCCRROOHRROOHRICOCRRIIHOO(int n) {
        return n >> 5;
    }

    public static long HHIICHROIRHHCIRCIIOCOOHICCRIOC(int n, int n2) {
        return (long)n & 0xFFFFFFFFL | ((long)n2 & 0xFFFFFFFFL) << 32;
    }

    public static long ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Vector3ic vector3ic) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIICHROIRHHCIRCIIOCOOHICCRIOC(vector3ic.x() >> 4, vector3ic.z() >> 4);
    }

    public static long HRCICCIHHCRCROOIHHCIIHRHOIHOOI(int n, int n2) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIICHROIRHHCIRCIIOCOOHICCRIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCIIRCCRROOHRROOHRICOCRRIIHOO(n), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCIIRCCRROOHRROOHRICOCRRIIHOO(n2));
    }

    public static int CCIHRCIHIIRIRCCRORROORHRRRICCC(long l) {
        return (int)(l & 0xFFFFFFFFL);
    }

    public static int HHIICHROIRHHCIRCIIOCOOHICCRIOC(long l) {
        return (int)(l >>> 32 & 0xFFFFFFFFL);
    }
}

