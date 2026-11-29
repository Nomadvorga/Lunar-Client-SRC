/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IOHHRRRCICCOOORCIIHICHIHROROOR(), "Ping");
        this.OIHOHROHCHOIORRICOCRCHRIIHRIHI = 250;
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(19, "1.20.2");
    }

    @Override
    public String HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(int n) {
        return n + "ms";
    }

    @Override
    protected int[] ROCIORCCCCHRRRORROICROOIHRRHCH() {
        {
            int n = this.IROIIROCIRCRHROROORHCCOIOIORIO();
            if (n > 4000) {
                return new int[]{n / 2};
            }
            if (n > 2000) {
                return new int[]{1000};
            }
            if (n > 1300) {
                return new int[]{500, 1000};
            }
            if (n > 600) {
                return new int[]{500};
            }
        }
        return new int[]{100};
    }

    public static int IOHHRRRCICCOOORCIIHICHIHROROOR() {
        return OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19 ? 240 : 12;
    }
}
