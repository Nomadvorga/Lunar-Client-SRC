/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    static final private long ICCICHIOHOIHRHHCOCROCRCIIORHCI = 50L;
    private int frames = 0;
    private long OCCHCCCHIIIORIIORHIOHRCIICHIRC = 0L;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super(240, "FPS");
        this.OIHOHROHCHOIORRICOCRCHRIIHRIHI = 60;
    }

    @Override
    protected int[] ROCIORCCCCHRRRORROICROOIHRRHCH() {
        {
            int n = this.IROIIROCIRCRHROROORHCCOIOIORIO();
            if (n > 1100) {
                return new int[]{1000};
            }
            if (n > 600) {
                return new int[]{500};
            }
            if (n > 300) {
                return new int[]{240};
            }
            if (n > 240) {
                return new int[]{120};
            }
            if (n > 120) {
                return new int[]{60};
            }
            if (n > 90) {
                return new int[]{30, 60};
            }
            if (n > 45) {
                return new int[]{30};
            }
            if (n > 30) {
                return new int[]{15};
            }
            if (n > 15) {
                return new int[]{10};
            }
        }
        return null;
    }

    @Override
    public String HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(int n) {
        return n + " FPS";
    }

    public void HRIHCRHOIOHCHCCIOIHCIOCORRHIHC() {
        this.OCCHCCCHIIIORIIORHIOHRCIICHIRC = 0L;
        this.frames = 0;
    }

    public void CIRRCIHCOOOOCCHRIRCHCOICCIHOHO() {
        {
            long l = System.currentTimeMillis();
            if (this.OCCHCCCHIIIORIIORHIOHRCIICHIRC == 0L) {
                this.OCCHCCCHIIIORIIORHIOHRCIICHIRC = l;
            }
            ++this.frames;
            long l2 = l - this.OCCHCCCHIIIORIIORHIOHRCIICHIRC;
            if (l2 >= 50L) {
                float f = 1000.0f / (float)l2;
                int n = (int)((float)this.frames * f);
                this.frames = 0;
                this.OCCHCCCHIIIORIIORHIOHRCIICHIRC = l;
                this.RCOICIHIROCHHIHOICCIIOOIRHOHII(n);
            }
        }
    }
}
