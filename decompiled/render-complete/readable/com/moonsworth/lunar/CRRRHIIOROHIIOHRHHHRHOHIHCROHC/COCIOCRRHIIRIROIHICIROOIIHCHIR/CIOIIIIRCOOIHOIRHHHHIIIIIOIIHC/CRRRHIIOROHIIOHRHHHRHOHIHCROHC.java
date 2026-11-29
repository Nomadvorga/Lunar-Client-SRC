/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  org.objectweb.asm.tree.MethodNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.objectweb.asm.tree.MethodNode;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record {
    final private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC RIROIHHCRHIRRICIHHICOICRHHIOOO;
    final private MethodNode IRIIHHRRIRHICOOHRRCCIRHCCOHHHI;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, MethodNode methodNode) {
        super();
        this.RIROIHHCRHIRRICIHHICOICRHHIOOO = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        this.IRIIHHRRIRHICOOHRRCCIRHCCOHHHI = methodNode;
    }

    public boolean isStatic() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isStatic((int)this.IRIIHHRRIRHICOOHRRCCIRHCCOHHHI.access);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "parsedBridge;methodNode", "RIROIHHCRHIRRICIHHICOICRHHIOOO", "IRIIHHRRIRHICOOHRRCCIRHCCOHHHI"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "parsedBridge;methodNode", "RIROIHHCRHIRRICIHHICOICRHHIOOO", "IRIIHHRRIRHICOOHRRCCIRHCCOHHHI"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "parsedBridge;methodNode", "RIROIHHCRHIRRICIHHICOICRHHIOOO", "IRIIHHRRIRHICOOHRRCCIRHCCOHHHI"}, this, object);
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HRRICHICCHHIRIOROOOHCHCIRHORIO() {
        return this.RIROIHHCRHIRRICIHHICOICRHHIOOO;
    }

    public MethodNode HHRRRCHORCHHOIHOOOHOCCHIOIOHCR() {
        return this.IRIIHHRRIRHICOOHRRCCIRHCCOHHHI;
    }
}

