/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.TypeInsnNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Queue;
import java.util.Stack;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.TypeInsnNode;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final CRIHCRIRROOHHOHCCHOCIICHHIRRHR OOORIRHHOHOCCRHHHCHHHRIIOIOCRH;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        super();
        this.OOORIRHHOHOCCRHHHCHHHRIIOIOCRH = cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Queue<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> queue, Stack<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> stack, InsnList insnList) {
        insnList.add((AbstractInsnNode)new TypeInsnNode(187, ((com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)this.OOORIRHHOHOCCRHHHCHHHRIIOIOCRH.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH()).name()));
        stack.push(this.OOORIRHHOHOCCRHHHCHHHRIIOIOCRH);
        insnList.add((AbstractInsnNode)new InsnNode(89));
        stack.push(this.OOORIRHHOHOCCRHHHCHHHRIIOIOCRH);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "objectType", "OOORIRHHOHOCCRHHHCHHHRIIOIOCRH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "objectType", "OOORIRHHOHOCCRHHHCHHHRIIOIOCRH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "objectType", "OOORIRHHOHOCCRHHHCHHHRIIOIOCRH"}, this, object);
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR RROROORHOCIHOHRICIOICCHICCRORH() {
        return this.OOORIRHHOHOCCRHHHCHHHRIIOIOCRH;
    }
}

