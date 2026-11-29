/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO
 *  com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  org.cadixdev.bombe.provider.ClassProvider
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.Stack;
import org.cadixdev.bombe.provider.ClassProvider;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends Record
implements com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private CRIHCRIRROOHHOHCCHOCIICHHIRRHR CHCIORCOHOHICRHIIHRCICRCHOOIOR;
    final private List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HRCHORCRHRIRIICOCHICRIORCOHRIC;
    final private ClassProvider OIOIHRIRRIIRCHROCHHOHRCIRICORH;
    final static private String CROORORIRHCRROOOICHHOIORHRHRCO = Type.getInternalName(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class);
    volatile static private Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> OCOORHIOROIHCIIRIHOCRIOHROOICO = null;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list, ClassProvider classProvider) {
        super();
        this.CHCIORCOHOHICRHIIHRCICRCHOOIOR = cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
        this.HRCHORCRHRIRIICOCHICRIORCOHRIC = list;
        this.OIOIHRIRRIIRCHROCHHOHRCIRICORH = classProvider;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Queue<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> queue, Stack<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> stack, InsnList insnList) {
        Object object;
        this.HIHHHCIRHCOIOHOHIHROOICROROCCO();
        if (this.HRCHORCRHRIRIICOCHICRIORCOHRIC.size() <= 1) {
            for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.HRCHORCRHRIRIICOCHICRIORCOHRIC) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
            return;
        }
        ArrayList<InsnList> arrayList = new ArrayList<InsnList>();
        ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> arrayList2 = new ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR>();
        for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC object2 : this.HRCHORCRHRIRIICOCHICRIORCOHRIC) {
            object = new InsnList();
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object2, (InsnList)object);
            arrayList.add((InsnList)object);
            arrayList2.add(stack.pop());
        }
        block2: for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : OCOORHIOROIHCIIRIHOCRIOHROOICO.get(this.CHCIORCOHOHICRHIIHRCICRCHOOIOR.toString())) {
            object = new ArrayList();
            int n = 0;
            for (CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOHRCOCCHRRRRCIOHORHRIHIHRIHII().RRHIHCRCHRROCICOIIRRCIOOIIHICH()) {
                InsnList insnList2 = new InsnList();
                if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCICCRCRHCIHCCOHCOCHOIIHRICOH().HRIIORRRCCIIHRRIOHOHHIHROCIOHI((CRIHCRIRROOHHOHCCHOCIICHHIRRHR)arrayList2.get(n), cRIHCRIRROOHHOHCCHOCIICHHIRRHR, insnList2)) continue block2;
                object.add(insnList2);
                ++n;
            }
            for (int i = 0; i < this.HRCHORCRHRIRIICOCHICRIORCOHRIC.size(); ++i) {
                insnList.add((InsnList)arrayList.get(i));
                insnList.add((InsnList)object.get(i));
            }
            insnList.add((AbstractInsnNode)new MethodInsnNode(184, CROORORIRHCRROOOICHHOIORHRHRCO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.name(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOHRCOCCHRRRRCIOHORHRIHIHRIHII().getDescriptor(), false));
            stack.push(this.CHCIORCOHOHICRHIIHRCICRCHOOIOR);
            return;
        }
        throw new NoSuchElementException("Could not find a valid grouping to convert from %s to %s!".formatted(arrayList2, this.CHCIORCOHOHICRHIIHRCICRCHOOIOR));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void HIHHHCIRHCOIOHOHIHROOICROROCCO() {
        if (OCOORHIOROIHCIIRIHOCRIOHROOICO != null) {
            return;
        }
        Class<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> clazz = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class;
        synchronized (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class) {
            if (OCOORHIOROIHCIIRIHOCRIOHROOICO != null) {
                // ** MonitorExit[var1_1] (shouldn't be in output)
                return;
            }
            HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> hashMap = new HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>();
            ClassNode classNode = this.OIOIHRIRRIIRCHROCHHOHRCIRICORH.getAsNode(CROORORIRHCRROOOICHHOIORHRHRCO, 1);
            for (MethodNode methodNode : classNode.methods) {
                if (!com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isStatic((int)methodNode.access) || Type.getReturnType((String)methodNode.desc) == Type.VOID_TYPE) continue;
                HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)Objects.requireNonNullElse(methodNode.signature, methodNode.desc), (String)classNode.signature, null);
                String string2 = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.HCHOHCHICIOOHIROIIIOCROCRROOCI().toString();
                hashMap.compute(string2, (string, arrayList) -> {
                    if (arrayList == null) {
                        arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
                        arrayList.add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(methodNode.name, hRIIORRRCCIIHRRIOHOHHIHROCIOHI));
                    } else {
                        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : arrayList) {
                            if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOHRCOCCHRRRRCIOHORHRIHIHRIHII().RRHIHCRCHRROCICOIIRRCIOOIIHICH().equals(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.RRHIHCRCHRROCICOIIRRCIOOIIHICH())) continue;
                            throw new IllegalStateException(String.format("Both %s and %s in GroupingUtil share the signature %s. Ensure only one method exists per signature!", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COROCHIRCHCCIRRCRROCIOHOCCIOIO, methodNode.name, hRIIORRRCCIIHRRIOHOHHIHROCIOHI));
                        }
                    }
                    return arrayList;
                });
            }
            OCOORHIOROIHCIIRIHOCRIOHROOICO = hashMap;
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return;
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "targetType;valueProviders;classProvider", "CHCIORCOHOHICRHIIHRCICRCHOOIOR", "HRCHORCRHRIRIICOCHICRIORCOHRIC", "OIOIHRIRRIIRCHROCHHOHRCIRICORH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "targetType;valueProviders;classProvider", "CHCIORCOHOHICRHIIHRCICRCHOOIOR", "HRCHORCRHRIRIICOCHICRIORCOHRIC", "OIOIHRIRRIIRCHROCHHOHRCIRICORH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "targetType;valueProviders;classProvider", "CHCIORCOHOHICRHIIHRCICRCHOOIOR", "HRCHORCRHRIRIICOCHICRIORCOHRIC", "OIOIHRIRRIIRCHROCHHOHRCIRICORH"}, this, object);
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR RCRIICRIIRCORRCCHCCOIRRIHRROIR() {
        return this.CHCIORCOHOHICRHIIHRCICRCHOOIOR;
    }

    public List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COCOCIHORHOIRCOIRRHICIIIOCOIIO() {
        return this.HRCHORCRHRIRIICOCHICRIORCOHRIC;
    }

    public ClassProvider ORORCHIIIRCCOCHHHROIRIOIOICIRH() {
        return this.OIOIHRIRRIIRCHROCHHOHRCIRICORH;
    }

    static {
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private String COROCHIRCHCCIRRCRROCIOHOCCIOIO;
        final private HRIIORRRCCIIHRRIOHOHHIHROCIOHI IOCHHHOOCOIOCIIOIOHCOOHRCIIIHO;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            super();
            this.COROCHIRCHCCIRRCRROCIOHOCCIOIO = string;
            this.IOCHHHOOCOIOCIIOIOHCOOHRCIIIHO = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "name;methodSig", "COROCHIRCHCCIRRCRROCIOHOCCIOIO", "IOCHHHOOCOIOCIIOIOHCOOHRCIIIHO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "name;methodSig", "COROCHIRCHCCIRRCRROCIOHOCCIOIO", "IOCHHHOOCOIOCIIOIOHCOOHRCIIIHO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "name;methodSig", "COROCHIRCHCCIRRCRROCIOHOCCIOIO", "IOCHHHOOCOIOCIIOIOHCOOHRCIIIHO"}, this, object);
        }

        public String name() {
            return this.COROCHIRCHCCIRRCRROCIOHOCCIOIO;
        }

        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OOHRCOCCHRRRRCIOHORHRIHIHRIHII() {
            return this.IOCHHHOOCOIOCIIOIOHCOOHRCIIIHO;
        }
    }
}

