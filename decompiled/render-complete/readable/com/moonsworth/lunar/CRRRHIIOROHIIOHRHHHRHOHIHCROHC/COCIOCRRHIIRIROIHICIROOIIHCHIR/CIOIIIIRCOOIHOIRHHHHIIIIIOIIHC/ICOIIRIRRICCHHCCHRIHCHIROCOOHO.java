/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO
 *  com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  org.cadixdev.lorenz.MappingSet
 *  org.cadixdev.lorenz.model.ClassMapping
 *  org.cadixdev.lorenz.model.MethodMapping
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.MethodNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.ClassMapping;
import org.cadixdev.lorenz.model.MethodMapping;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends Record {
    final private String[] CIOCIOHHHHIORCOOOHHCCRHHHHHRRC;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String[] stringArray) {
        super();
        this.CIOCIOHHHHIORCOOOHHCCRHHHHHRRC = stringArray;
    }

    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, ClassNode classNode) {
        ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> arrayList = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        ClassNode classNode2 = classNode;
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = new CRIHCRIRROOHHOHCCHOCIICHHIRRHR((OHICCRROROHOORIOHHOIHIHHIRCOHC)new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(classNode.name));
        MappingSet mappingSet = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOICHIIIHRCCRCIHCIHORCROHIOIH().getMappings();
        ClassMapping classMapping = mappingSet == null ? null : mappingSet.getOrCreateClassMapping(RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((MappingSet)mappingSet, (String)classNode.name));
        for (String string : this.CIOCIOHHHHIORCOOOHHCCRHHHHHRRC) {
            if (classNode2 == null) {
                throw new IllegalStateException(classNode.name + " " + String.join((CharSequence)",", this.CIOCIOHHHHIORCOOOHHCCRHHHHHRRC) + ": tried to find " + string + " in null class node");
            }
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode2, cRIHCRIRROOHHOHCCHOCIICHHIRRHR, string, classMapping);
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 == null) {
                throw new IllegalStateException(classNode.name + " " + String.join((CharSequence)",", this.CIOCIOHHHHIORCOOOHHCCRHHHHHRRC) + ": uh what where the memberNode at??? looking for: " + string + " in " + classNode2.name);
            }
            arrayList.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2);
            OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.COIHICCCHICIOOOOICOOIIRRHIRRIR().OIOIHOCRORHRHOIHOHOHCRCCOHOCCH();
            if (oHICCRROROHOORIOHHOIHIHHIRCOHC instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)oHICCRROROHOORIOHHOIHIHHIRCOHC;
                classNode2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICHIOHHHICCICOHIRCCRCIIHCCCRRO().getAsNode(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.name(), 5);
                cRIHCRIRROOHHOHCCHOCIICHHIRRHR = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.COIHICCCHICIOOOOICOOIIRRHIRRIR();
                if (mappingSet == null) continue;
                classMapping = mappingSet.getOrCreateClassMapping(RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((MappingSet)mappingSet, (String)classNode2.name));
                continue;
            }
            classNode2 = null;
        }
        return arrayList;
    }

    @Nullable
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ClassNode classNode, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, String string, @Nullable ClassMapping<?, ?> classMapping) {
        Object object4;
        Object object2;
        Object object3 = null;
        if (string.indexOf(40) == -1) {
            object2 = string;
            if (classMapping != null) {
                for (Object object4 : classMapping.getFieldMappings()) {
                    if (!object4.getObfuscatedName().equals(string)) continue;
                    object2 = object4.getDeobfuscatedName();
                    break;
                }
            }
            for (Object object4 : classNode.fields) {
                if (!object4.name.equals(object2)) continue;
                object3 = object4;
                break;
            }
        }
        if (object3 != null) {
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(classNode, cRIHCRIRROOHHOHCCHOCIICHHIRRHR, (FieldNode)object3, null, null, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIHRCIHIIRIRCCRORROORHRRRICCC((ClassNode)classNode));
        }
        if (classMapping != null) {
            if (string.indexOf(40) != -1) {
                for (MethodMapping methodMapping : classMapping.getMethodMappings()) {
                    if (!methodMapping.getSignature().toJvmsIdentifier().equals(string)) continue;
                    string = methodMapping.getDeobfuscatedSignature().toJvmsIdentifier();
                    break;
                }
            } else {
                for (MethodMapping methodMapping : classMapping.getMethodMappings()) {
                    if (!methodMapping.getObfuscatedName().equals(string)) continue;
                    string = methodMapping.getDeobfuscatedName();
                    break;
                }
            }
        }
        object2 = null;
        boolean bl = string.indexOf(40) != -1;
        String string2 = object4 = bl ? string.substring(0, string.indexOf(40)) : string;
        if (bl) {
            try {
                object2 = OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)string.substring(string.indexOf(40)), (String)classNode.signature, (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        MethodNode methodNode = null;
        if (object2 != null) {
            for (MethodNode methodNode2 : classNode.methods) {
                HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)Objects.requireNonNullElse(methodNode2.signature, methodNode2.desc), (String)classNode.signature, (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
                if (!methodNode2.name.equals(object4) || !hRIIORRRCCIIHRRIOHOHHIHROCIOHI.equals(object2)) continue;
                methodNode = methodNode2;
                break;
            }
        } else {
            for (MethodNode methodNode3 : classNode.methods) {
                if (!methodNode3.name.equals(string)) continue;
                if (methodNode == null) {
                    methodNode = methodNode3;
                    object2 = OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)Objects.requireNonNullElse(methodNode3.signature, methodNode3.desc), (String)classNode.signature, (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
                    continue;
                }
                throw new IllegalStateException("Ambiguous method reference '%s' in %s! Both %s and %s match".formatted(string, classNode.name, methodNode.desc, methodNode3.desc));
            }
        }
        if (methodNode != null) {
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(classNode, cRIHCRIRROOHHOHCCHOCIICHHIRRHR, null, methodNode, (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)object2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIHRCIHIIRIRCCRORROORHRRRICCC((ClassNode)classNode));
        }
        return null;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "path", "CIOCIOHHHHIORCOOOHHCCRHHHHHRRC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "path", "CIOCIOHHHHIORCOOOHHCCRHHHHHRRC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "path", "CIOCIOHHHHIORCOOOHHCCRHHHHHRRC"}, this, object);
    }

    public String[] HIICOCICHHROIIIHORRIROORRHHORC() {
        return this.CIOCIOHHHHIORCOOOHHCCRHHHHHRRC;
    }
}

