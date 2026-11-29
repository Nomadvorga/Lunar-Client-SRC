/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record {
    private final String ICCROHCRCHCIICRICCRRORRCOORIOR;
    private final List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> CHHOCIIICOHHOHIHCORICOHORIOHII;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> list) {
        super();
        this.ICCROHCRCHCIICRICCRRORRCOORIOR = string;
        this.CHHOCIIICOHHOHIHCORICOHORIOHII = list;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "type;options", "ICCROHCRCHCIICRICCRRORRCOORIOR", "CHHOCIIICOHHOHIHCORICOHORIOHII"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "type;options", "ICCROHCRCHCIICRICCRRORRCOORIOR", "CHHOCIIICOHHOHIHCORICOHORIOHII"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "type;options", "ICCROHCRCHCIICRICCRRORRCOORIOR", "CHHOCIIICOHHOHIHCORICOHORIOHII"}, this, object);
    }

    public String type() {
        return this.ICCROHCRCHCIICRICCRRORRCOORIOR;
    }

    public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> options() {
        return this.CHHOCIIICOHHOHIHCORICOHORIOHII;
    }
}

