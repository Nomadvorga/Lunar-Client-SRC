/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO {
    final public static int COOIOIOHORIHCHCCIOOIHCRHIHIIHR = 0xF000F0;

    public RRHICHRIRRRCORIIIOICHIOIROCCRO() {
        super();
    }

    public static int pack(int n, int n2) {
        return n2 << 16 | n;
    }

    public static int HRIIORRRCCIIHRRIOHOHHIHROCIOHI(int n) {
        return n >> 16;
    }

    public static int OOOIOHCCCRHHIIRHHIORRIOIRORICO(int n) {
        return n & 0xFFFF;
    }
}

