/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.MethodNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodNode;

public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends Record {
    private final String ORIRHCHHIIIRHHIICOHHIRCIOHHCRO;
    private final HRIIORRRCCIIHRRIOHOHHIHROCIOHI[] IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, HRIIORRRCCIIHRRIOHOHHIHROCIOHI[] hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray) {
        super();
        this.ORIRHCHHIIIRHHIICOHHIRCIOHHCRO = string;
        this.IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO = hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray;
    }

    @NotNull
    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AnnotationNode annotationNode) {
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(annotationNode, null);
    }

    @NotNull
    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AnnotationNode annotationNode, @Nullable MethodNode methodNode) {
        String string = null;
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI[] hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray = null;
        List list = annotationNode.values;
        if (list != null) {
            for (int i = 0; i < list.size(); i += 2) {
                List list2;
                String string2 = list.get(i).toString();
                Object e = list.get(i + 1);
                if (e instanceof String) {
                    String string3 = (String)e;
                    if (string3.isEmpty()) continue;
                    string = e.toString();
                    continue;
                }
                if (!(e instanceof List)) continue;
                List list3 = list2 = (List)e;
                hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI[list3.size()];
                for (int j = 0; j < list3.size(); ++j) {
                    AnnotationNode annotationNode2 = (AnnotationNode)list3.get(j);
                    List list4 = annotationNode2.values;
                    Integer n = null;
                    ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = null;
                    for (int k = 0; k < list4.size(); k += 2) {
                        List list5;
                        String string4 = list4.get(k).toString();
                        Object e2 = list4.get(k + 1);
                        if (e2 instanceof Integer) {
                            Integer n2;
                            n = n2 = (Integer)e2;
                            continue;
                        }
                        if (!(e2 instanceof List)) continue;
                        List list6 = list5 = (List)e2;
                        iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO[list6.size()];
                        for (int i2 = 0; i2 < list6.size(); ++i2) {
                            AnnotationNode annotationNode3 = (AnnotationNode)list6.get(i2);
                            List list7 = annotationNode3.values;
                            String[] stringArray = null;
                            for (int i3 = 0; i3 < list7.size(); i3 += 2) {
                                List list8;
                                ArrayList arrayList;
                                String string5 = list7.get(i3).toString();
                                Object e3 = list7.get(i3 + 1);
                                if (!(e3 instanceof List) || (arrayList = (ArrayList)(list8 = (List)e3)).size() <= 0) continue;
                                stringArray = arrayList.toArray(new String[0]);
                            }
                            iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray[i2] = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(stringArray);
                        }
                    }
                    if (n == null || iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray == null) continue;
                    hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray[j] = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n, iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray);
                }
            }
        }
        if (string == null && methodNode != null && hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray == null && (string = methodNode.name).startsWith("bridge$")) {
            string = string.replace("bridge$", "");
        }
        if (string != null || hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray != null) {
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, hRIIORRRCCIIHRRIOHOHHIHROCIOHIArray);
        }
        throw new IllegalStateException("Malformed bridge: new views present in " + annotationNode.desc);
    }

    @Nullable
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = null;
        if (this.ORIRHCHHIIIRHHIICOHHIRCIOHHCRO != null) {
            iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO[]{new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(new String[]{this.ORIRHCHHIIIRHHIICOHHIRCIOHHCRO})};
        }
        if (this.IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO != null) {
            for (HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI : this.IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO) {
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIOICCRICCCHROIIROIIRICOORROHO((int)hRIIORRRCCIIHRRIOHOHHIHROCIOHI.version()).orElseThrow(() -> new IllegalStateException("Failed to parse Minecraft version " + hRIIORRRCCIIHRRIOHOHHIHROCIOHI.version()));
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 == oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
                    return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.HOCORHHHHOHCRHOCRRIRCCHHRCIIRO();
                }
                if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2)) continue;
                iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.HOCORHHHHOHCRHOCRRIRCCHHRCIIRO();
            }
        }
        return iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "name;parsedViews", "ORIRHCHHIIIRHHIICOHHIRCIOHHCRO", "IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "name;parsedViews", "ORIRHCHHIIIRHHIICOHHIRCIOHHCRO", "IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "name;parsedViews", "ORIRHCHHIIIRHHIICOHHIRCIOHHCRO", "IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO"}, this, object);
    }

    public String name() {
        return this.ORIRHCHHIIIRHHIICOHHIRCIOHHCRO;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI[] ORRRIRCRCCRICORIRIOICCCHRRCORH() {
        return this.IHHIRHRIRRIHCCCOIHCHCHOOOCCOHO;
    }
}

