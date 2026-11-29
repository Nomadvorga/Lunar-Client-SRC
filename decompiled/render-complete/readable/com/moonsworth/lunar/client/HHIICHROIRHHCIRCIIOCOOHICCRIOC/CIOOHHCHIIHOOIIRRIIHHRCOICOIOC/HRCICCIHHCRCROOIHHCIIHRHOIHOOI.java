/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.Random;

public class HRCICCIHHCRCROOIHHCIIHRHOIHOOI
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public Random random = new Random();

    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI() {
        super();
    }

    @Override
    public boolean HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(int n) {
        return n >= 0 && n <= 3;
    }

    @Override
    public boolean RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(int n) {
        return n < 3;
    }

    @Override
    public boolean COCIOHCCRRICOHHIOOIRCRHRIIRIRC(int n) {
        return true;
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static double call() {
        return Math.random();
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static double call(double d) {
        return Math.random() * d;
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static double call(double d, double d2) {
        double d3 = Math.random();
        double d4 = Math.min(d, d2);
        double d5 = Math.max(d, d2);
        d3 = d3 * (d5 - d4) + d4;
        return d3;
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public double call(double d, double d2, double d3) {
        this.random.setSeed((long)d3);
        double d4 = this.random.nextDouble();
        double d5 = Math.min(d, d2);
        double d6 = Math.max(d, d2);
        d4 = d4 * (d6 - d5) + d5;
        return d4;
    }
}

