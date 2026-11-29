/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC
 *  org.cadixdev.bombe.provider.ClassProvider
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.cadixdev.bombe.provider.ClassProvider;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final String OHCCRIIIOICIIOCOCRCIHOROIOIHRH = Type.getInternalName(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class);
    private final Map<String, String> OIRIIOOOCRCOCROHCHIOHCCOROICCH = new HashMap<String, String>();

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(ClassProvider classProvider) {
        super();
        ClassNode classNode = classProvider.getAsNode(OHCCRIIIOICIIOCOCRCIHOROIOIHRH, 1);
        for (MethodNode methodNode : classNode.methods) {
            if ((methodNode.access & 8) == 0 || Type.getReturnType((String)methodNode.desc) == Type.VOID_TYPE || Type.getArgumentTypes((String)methodNode.desc).length != 1) continue;
            String string = Objects.requireNonNullElse(methodNode.signature, methodNode.desc);
            if (this.OIRIIOOOCRCOCROHCHIOHCCOROICCH.containsKey(string)) {
                throw new IllegalStateException(String.format("Both %s and %s in TypeConversionUtil share the signature %s. Ensure only one method exists per signature!", this.OIRIIOOOCRCOCROHCHIOHCCOROICCH.get(string), methodNode.name, string));
            }
            this.OIRIIOOOCRCOCROHCHIOHCCOROICCH.put(string, methodNode.name);
        }
    }

    @Override
    public com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR2, InsnList insnList) {
        OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH();
        OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC2 = cRIHCRIRROOHHOHCCHOCIICHHIRRHR2.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH();
        String string = "(" + oHICCRROROHOORIOHHOIHIHHIRCOHC.getDescriptor() + ")" + oHICCRROROHOORIOHHOIHIHHIRCOHC2.getDescriptor();
        String string2 = "(" + cRIHCRIRROOHHOHCCHOCIICHHIRRHR.toString() + ")" + String.valueOf(cRIHCRIRROOHHOHCCHOCIICHHIRRHR2);
        if (this.OIRIIOOOCRCOCROHCHIOHCCOROICCH.containsKey(string2)) {
            insnList.add((AbstractInsnNode)new MethodInsnNode(184, OHCCRIIIOICIIOCOCRCIHOROIOIHRH, this.OIRIIOOOCRCOCROHCHIOHCCOROICCH.get(string2), string));
            return cRIHCRIRROOHHOHCCHOCIICHHIRRHR2;
        }
        return cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
    }

    @Override
    public com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR2, InsnList insnList) {
        OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH();
        OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC2 = cRIHCRIRROOHHOHCCHOCIICHHIRRHR2.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH();
        String string = "(" + oHICCRROROHOORIOHHOIHIHHIRCOHC.getDescriptor() + ")" + oHICCRROROHOORIOHHOIHIHHIRCOHC2.getDescriptor();
        String string2 = "(" + cRIHCRIRROOHHOHCCHOCIICHHIRRHR.toString() + ")" + String.valueOf(cRIHCRIRROOHHOHCCHOCIICHHIRRHR2);
        if (this.OIRIIOOOCRCOCROHCHIOHCCOROICCH.containsKey(string2)) {
            insnList.add((AbstractInsnNode)new MethodInsnNode(184, OHCCRIIIOICIIOCOCRCIHOROIOIHRH, this.OIRIIOOOCRCOCROHCHIOHCCOROICCH.get(string2), string));
            return cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
        }
        return cRIHCRIRROOHHOHCCHOCIICHHIRRHR2;
    }

    static {
    }
}

