/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record {
    private final int ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR;
    private final int ICCRHHCRIRHRIRORIIHHCORCIORCHH;
    private final int HORHORRRCOCRIOHCOOIHHCOIRHICRC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int n3) {
        super();
        this.ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR = n;
        this.ICCRHHCRIRHRIRORIIHHCORCIORCHH = n2;
        this.HORHORRRCOCRIOHCOOIHHCOIRHICRC = n3;
    }

    public boolean COOCOOOHIOOOOCHRIRIRORHOHIOCHR(int n, int n2, int n3, int n4) {
        return this.ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR >= n && this.ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR <= n + n3 && this.ICCRHHCRIRHRIRORIIHHCORCIORCHH >= n2 && this.ICCRHHCRIRHRIRORIIHHCORCIORCHH <= n2 + n4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "x;y;button", "ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR", "ICCRHHCRIRHRIRORIIHHCORCIORCHH", "HORHORRRCOCRIOHCOOIHHCOIRHICRC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "x;y;button", "ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR", "ICCRHHCRIRHRIRORIIHHCORCIORCHH", "HORHORRRCOCRIOHCOOIHHCOIRHICRC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "x;y;button", "ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR", "ICCRHHCRIRHRIRORIIHHCORCIORCHH", "HORHORRRCOCRIOHCOOIHHCOIRHICRC"}, this, object);
    }

    public int x() {
        return this.ICRHOOIRRCIRRIIOCOCIRIRHRIIHHR;
    }

    public int y() {
        return this.ICCRHHCRIRHRIRORIIHHCORCIORCHH;
    }

    public int ORCORHCCCHOOOROOCHICICCORHCCHO() {
        return this.HORHORRRCOCRIOHCOOIHHCOIRHICRC;
    }
}

