/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends Record {
    private final String ORIORORICCHOORCRRROHHOICCCRHOC;
    private final int CRCOOCIROIIORIHOOCCIIRRRRCICCR;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, int n) {
        super();
        this.ORIORORICCHOORCRRROHHOICCCRHOC = string;
        this.CRCOOCIROIIORIHOOCCIIRRRRCICCR = n;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "id;amount", "ORIORORICCHOORCRRROHHOICCCRHOC", "CRCOOCIROIIORIHOOCCIIRRRRCICCR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "id;amount", "ORIORORICCHOORCRRROHHOICCCRHOC", "CRCOOCIROIIORIHOOCCIIRRRRCICCR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "id;amount", "ORIORORICCHOORCRRROHHOICCCRHOC", "CRCOOCIROIIORIHOOCCIIRRRRCICCR"}, this, object);
    }

    public String id() {
        return this.ORIORORICCHOORCRRROHHOICCCRHOC;
    }

    public int amount() {
        return this.CRCOOCIROIIORIHOOCCIIRRRRCICCR;
    }
}

