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
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Queue;
import java.util.Stack;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;

public final class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
extends Record
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR RHCICHHICROOIHOOIHCHCCIIHIORRO;

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        super();
        this.RHCICHHICROOIHOOIHCHCCIIHIORRO = cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Queue<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> queue, Stack<com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR> stack, InsnList insnList) {
        if (this.RHCICHHICROOIHOOIHCHCCIIHIORRO.equals((Object)com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HIHOOIOOCIORIOOOIIORICHOCOIRCI)) {
            insnList.add((AbstractInsnNode)new InsnNode(177));
            return;
        }
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCICCRCRHCIHCCOHCOCHOIIHRICOH().CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(stack.pop(), this.RHCICHHICROOIHOOIHCHCCIIHIORRO, insnList);
        insnList.add((AbstractInsnNode)new InsnNode(this.RHCICHHICROOIHOOIHCHCCIIHIORRO.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH().getOpcode(172)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "returnType", "RHCICHHICROOIHOOIHCHCCIIHIORRO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "returnType", "RHCICHHICROOIHOOIHCHCCIIHIORRO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "returnType", "RHCICHHICROOIHOOIHCHCCIIHIORRO"}, this, object);
    }

    public com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR HCHOHCHICIOOHIROIIIOCROCRROOCI() {
        return this.RHCICHHICROOIHOOIHCHCCIIHIORRO;
    }
}

