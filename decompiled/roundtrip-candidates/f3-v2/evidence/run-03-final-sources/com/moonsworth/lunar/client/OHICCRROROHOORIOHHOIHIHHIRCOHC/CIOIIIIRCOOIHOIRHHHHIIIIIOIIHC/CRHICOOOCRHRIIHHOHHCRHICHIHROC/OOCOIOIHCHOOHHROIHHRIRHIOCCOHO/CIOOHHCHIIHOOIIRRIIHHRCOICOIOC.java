/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    static final private long RHCOHICOORCHOIRHRICICRORHOHHRC = 50L;
    public long OCRCOCRORORRHICOCOHOHCRORIOIOC = 0L;
    private long OHHHRRRCRHHHRRRROOIIIORIOCCRRR = 0L;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super(240, "");
        this.OIHOHROHCHOIORRICOCRCHRIIHRIHI = 2000;
    }

    @Override
    public String HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(int n) {
        switch (n) {
            case 600: {
                return "64 B/s";
            }
            case 1000: {
                return "1 KiB/s";
            }
            case 1400: {
                return "16 KiB/s";
            }
            case 2000: {
                return "1 MiB/s";
            }
        }
        int n2 = (int)Math.pow(2.0, (double)n / 100.0);
        if (n2 < 1024) {
            return n2 + " B/s";
        }
        if (n2 >> 10 < 1024) {
            double d = (double)n2 / 1024.0;
            double d2 = (double)((int)(d * 10.0)) / 10.0;
            return d2 + " KiB/s";
        }
        if (n2 >> 20 < 1024) {
            double d = (double)n2 / 1048576.0;
            double d3 = (double)((int)(d * 10.0)) / 10.0;
            return d3 + " MiB/s";
        }
        double d = (double)n2 / 1.073741824E9;
        double d4 = (double)((int)(d * 10.0)) / 10.0;
        return d4 + " GiB/s";
    }

    @Override
    protected int[] ROCIORCCCCHRRRORROICROOIHRRHCH() {
        {
            int n = this.IROIIROCIRCRHROROORHCCOIOIORIO();
            if (n >= 2300) {
                return new int[]{2000};
            }
        }
        return new int[]{600, 1000, 1400};
    }

    public void CRHIOOHRROIRHIOCIOCIOCIOHHOOCO() {
        {
            long l = System.currentTimeMillis();
            if (this.OCRCOCRORORRHICOCOHOHCRORIOIOC == 0L) {
                this.OCRCOCRORORRHICOCOHOHCRORIOIOC = l;
                return;
            }
            long l2 = l - this.OCRCOCRORORRHICOCOHOHCRORIOIOC;
            if (l2 > 50L) {
                double d = 1000.0 / (double)l2;
                double d2 = (double)this.OHHHRRRCRHHHRRRROOIIIORIOCCRRR * d;
                this.OHHHRRRCRHHHRRRROOIIIORIOCCRRR = 0L;
                this.OCRCOCRORORRHICOCOHOHCRORIOIOC = l;
                double d3 = Math.log(d2) * 1.44269504089;
                this.RCOICIHIROCHHIHOICCIIOOIRHOHII((int)(d3 * 100.0));
            }
        }
    }

    public void CCIOOIIHCICRRIRHCOHCOIOCORRIRC(int n) {
        this.OHHHRRRCRHHHRRRROOIIIORIOCCRRR += (long)n;
    }

    public int HRRIRIIHRHHHCHCRIHCRROCOOCOICI(int n) {
        for (int i = 1; i < 5; ++i) {
            if ((n & -1 << i * 7) == 0) {
                return i;
            }
        }
        return 5;
    }
}
