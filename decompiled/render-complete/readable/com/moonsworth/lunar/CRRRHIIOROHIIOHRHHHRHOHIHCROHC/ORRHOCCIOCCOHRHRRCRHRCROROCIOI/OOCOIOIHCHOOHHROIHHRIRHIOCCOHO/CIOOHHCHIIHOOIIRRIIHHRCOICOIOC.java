/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    final private String RHIRROICCOOIOICCCHIIRCOOCOIHHI;
    final private int HCIIHHCCIRCRIHCIICORCOOCCRICRR;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n) {
        super();
        this.RHIRROICCOOIOICCCHIIRCOOCOIHHI = string;
        this.HCIIHHCCIRCRIHCIICORCOOCCRICRR = n;
    }

    @Override
    public String getName() {
        return this.RHIRROICCOOIOICCCHIIRCOOCOIHHI;
    }

    @Override
    public int getId() {
        return this.HCIIHHCCIRCRIHCIICORCOOCCRICRR;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "particleName;particleId", "RHIRROICCOOIOICCCHIIRCOOCOIHHI", "HCIIHHCCIRCRIHCIICORCOOCCRICRR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "particleName;particleId", "RHIRROICCOOIOICCCHIIRCOOCOIHHI", "HCIIHHCCIRCRIHCIICORCOOCCRICRR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "particleName;particleId", "RHIRROICCOOIOICCCHIIRCOOCOIHHI", "HCIIHHCCIRCRIHCIICORCOOCCRICRR"}, this, object);
    }

    public String RCIHIRCRHORCCRCCIROHCIIOCOICIH() {
        return this.RHIRROICCOOIOICCCHIIRCOOCOIHHI;
    }

    public int CCICICCCCOIRIIHOCCOHRCCOCHCHHR() {
        return this.HCIIHHCCIRCRIHCIICORCOOCCRICRR;
    }
}

