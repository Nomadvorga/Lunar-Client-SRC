/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap$Entry
 */
package com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC;

import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.jetbrains.annotations.NotNull;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO<T>
extends Record {
    private final int IOICOHHOOIOORCIHRRHHCHORCHIICC;
    private final T OROIRHIOIRORHORIIRHRHRHIOHOOCO;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n, T t2) {
        super();
        this.IOICOHHOOIOORCIHRRHHCHORCHIICC = n;
        this.OROIRHIOIRORHORIIRHRHRHIOHOOCO = t2;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.set(this.IOICOHHOOIOORCIHRRHHCHORCHIICC, this.OROIRHIOIRORHORIIRHRHRHIOHOOCO);
    }

    @Override
    @NotNull
    public String toString() {
        return this.IOICOHHOOIOORCIHRRHHCHORCHIICC + ">" + String.valueOf(this.OROIRHIOIRORHORIIRHRHRHIOHOOCO);
    }

    static ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Int2ObjectMap.Entry<Object> entry) {
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(entry.getIntKey(), entry.getValue());
    }

    public static <T> ICOIIRIRRICCHHCCHRIHCHIROCOOHO<T> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, Object object) {
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Object>(n, object);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "type;value", "IOICOHHOOIOORCIHRRHHCHORCHIICC", "OROIRHIOIRORHORIIRHRHRHIOHOOCO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "type;value", "IOICOHHOOIOORCIHRRHHCHORCHIICC", "OROIRHIOIRORHORIIRHRHRHIOHOOCO"}, this, object);
    }

    public int type() {
        return this.IOICOHHOOIOORCIHRRHHCHORCHIICC;
    }

    public T value() {
        return this.OROIRHIOIRORHORIIRHRHRHIOHOOCO;
    }
}

