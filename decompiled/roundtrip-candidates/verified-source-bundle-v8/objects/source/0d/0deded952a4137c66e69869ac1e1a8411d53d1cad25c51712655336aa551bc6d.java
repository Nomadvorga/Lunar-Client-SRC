/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public long OOHOOICORHRHIHRHIRCOIOIHROCCII = 0L;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super(240, "RAM");
        this.ICIRHCORRIORIIHIHICIIIHIOROHRC(false);
    }

    @Override
    protected int[] ROCIORCCCCHRRRORROICROOIHRRHCH() {
        int[] nArray;
        int n = this.IROIIROCIRCRHROROORHCCOIOIORIO();
        int n2 = n / 1024;
        if (n2 == 0) {
            if (n >= 800) {
                return new int[]{512};
            }
            if (n >= 512) {
                return new int[]{256};
            }
        }
        int n3 = 0;
        if (n2 >= 16) {
            n3 = n2 / 2;
        } else if (n2 >= 12) {
            n3 = 8;
        } else if (n2 >= 8) {
            n3 = 6;
        } else if (n2 >= 6) {
            n3 = 4;
        } else if (n2 >= 4) {
            n3 = 2;
        } else if (n2 >= 2) {
            n3 = 1;
        }
        if (n3 == 0) {
            nArray = null;
        } else {
            int[] nArray2 = new int[1];
            nArray = nArray2;
            nArray2[0] = n3 * 1024;
        }
        return nArray;
    }

    @Override
    public String HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(int n) {
        if (n < 1024) {
            return n + " MB";
        }
        double d = (double)n / 1024.0;
        double d2 = (double)((int)(d * 10.0)) / 10.0;
        return d2 + " GB";
    }

    public void CRHIOOHRROIRHIOCIOCIOCIOHHOOCO() {
        long l = System.currentTimeMillis();
        if (l - this.OOHOOICORHRHIHRHIRCOIOIHROCCII < 100L) {
            return;
        }
        this.OOHOOICORHRHIHRHIRCOIOIHROCCII = l;
        Runtime runtime = Runtime.getRuntime();
        long l2 = runtime.totalMemory() - runtime.freeMemory();
        int n = Math.toIntExact(l2 / 0x100000L);
        this.RCOICIHIROCHHIHOICCIIOOIRHOHII(n);
    }

    public void ICIRHCORRIORIIHIHICIIIHIOROHRC(boolean bl) {
        this.OIHOHROHCHOIORRICOCRCHRIIHRIHI = bl ? Math.toIntExact(Runtime.getRuntime().maxMemory() / 0x100000L) : 256;
    }
}

