/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;

public final class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends Record
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HOORIICHOOCRRCRRHIRRIOICCHIIRO;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO(List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list) {
        super();
        this.HOORIICHOOCRRCRRHIRRIOICCHIIRO = list;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Queue<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> queue, Stack<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> stack, InsnList insnList) {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.HOORIICHOOCRRCRRHIRRIOICCHIIRO) {
            int n = stack.size();
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            if (stack.size() - n != 1) continue;
            int n2 = stack.pop().OIOIHOCRORHRHOIHOHOHCRCCOHOCCH().getSize();
            insnList.add((AbstractInsnNode)new InsnNode(n2 == 2 ? 88 : 87));
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "valueProviders", "HOORIICHOOCRRCRRHIRRIOICCHIIRO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "valueProviders", "HOORIICHOOCRRCRRHIRRIOICCHIIRO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "valueProviders", "HOORIICHOOCRRCRRHIRRIOICCHIIRO"}, this, object);
    }

    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COCOCIHORHOIRCOIRRHICIIIOCOIIO() {
        return this.HOORIICHOOCRRCRRHIRRIOICCHIIRO;
    }
}

