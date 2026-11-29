/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    protected static final int CCIHORIROIRIICRICOCRIICICCCHCH = 79764919;
    private static final int[] ORICRCCOHHOOHRIORIHROHORCOICOR = new int[256];

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static int OOOIOHCCCRHHIIRHHIORRIOIRORICO(byte[] byArray) {
        int n = 0;
        for (byte by : byArray) {
            int n2 = n << 8;
            int n3 = ORICRCCOHHOOHRIORIHROHORCOICOR[n >>> 24 & 0xFF ^ by & 0xFF];
            n = n2 ^ n3;
        }
        return n;
    }

    static {
        for (int i = 0; i < 256; ++i) {
            int n = i << 24;
            for (int j = 0; j < 8; ++j) {
                if ((n & Integer.MIN_VALUE) != 0) {
                    n = n << 1 ^ 0x4C11DB7;
                    continue;
                }
                n <<= 1;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORICRCCOHHOOHRIORIHROHORCOICOR[i] = n;
        }
    }
}

