/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO
 *  com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CRRRHIIOROHIIOHRHHHRHOHIHCROHC
 *  com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  org.cadixdev.lorenz.MappingSet
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 */
package com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

import com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.ichor.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import org.cadixdev.lorenz.MappingSet;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
extends OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static final String HIOOCHRCIHROOROIIRROHHRORRRHOR = "com/moonsworth/";
    private static final String CCRRRICHCCHOIROOOHRCCRHIRORCOH = Type.getInternalName(OCCCRIOCCCOCOHHROCOICRIIHCICIC.class);
    private static final String IHCICOCHRCHRIOCCCOORHOHICROICC = "hasModule";
    private static final String OCRCHRRHRROCHHHHOCOHOHORROCRRI = "MC_VERSION";
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHOIOHRHORRCHIIIHOIHOOCHCIOOCC;
    private final String RRHCOCHCIIIOHCROCORORHROHIHCHI;
    private final List<String> HCOHCCHIHOCCRORCROHOHOOCHHICRO;

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, @Nullable MappingSet mappingSet, @Nullable MappingSet mappingSet2, @Nullable String string, List<String> list) {
        super(mappingSet, mappingSet2, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOrdinal());
        this.HHOIOHRHORRCHIIIHOIHOOCHCIOOCC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.RRHCOCHCIIIOHCROCORORHROHIHCHI = Objects.requireNonNullElse(string, "com/moonsworth/");
        this.HCOHCCHIHOCCRORCROHOHOOCHHICRO = list;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO[] ORROHCOIIRHIHRRRICICIHOOCIOIRO() {
        return new RRHICHRIRRRCORIIIOICHIOIROCCRO[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OMNIMIXIN_PROCESSING};
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return this.ORRRIRCRCCRICORIRIOICCCHRRCORH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.className());
    }

    public boolean ORRRIRCRCCRICORIRIOICCCHRRCORH(String string) {
        if (string.startsWith("com/moonsworth/lunar/client")) {
            return false;
        }
        for (String string2 : this.HCOHCCHIHOCCRORCROHOHOOCHHICRO) {
            if (!string.startsWith(string2)) continue;
            return false;
        }
        return this.RRHCOCHCIIIOHCROCORORHROHIHCHI == null || string.startsWith(this.RRHCOCHCIIIOHCROCORORHROHIHCHI);
    }

    public boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(AnnotationNode annotationNode) {
        return com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((AnnotationNode)annotationNode, (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)this.HHOIOHRHORRCHIIIHOIHOOCHCIOOCC);
    }

    protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FieldInsnNode fieldInsnNode) {
        return fieldInsnNode.getOpcode() == 178 && fieldInsnNode.owner.equals(CCRRRICHCCHOIROOOHRCCRHIRORCOH) && fieldInsnNode.name.equals("MC_VERSION");
    }

    protected boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(MethodInsnNode methodInsnNode) {
        return methodInsnNode.getOpcode() == 184 && methodInsnNode.owner.equals(CCRRRICHCCHOIROOOHRCCRHIRORCOH) && methodInsnNode.name.equals("hasModule") && methodInsnNode.desc.equals("(Ljava/lang/String;)Z");
    }

    static {
    }
}

