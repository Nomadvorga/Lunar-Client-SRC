/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC
 *  lombok.Generated
 *  org.cadixdev.bombe.provider.ClassProvider
 *  org.cadixdev.lorenz.MappingSet
 *  org.cadixdev.lorenz.model.Mapping
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.MethodNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import lombok.Generated;
import org.cadixdev.bombe.provider.ClassProvider;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.Mapping;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private static final String CCOICHIIIRROHRIRRIRHORORRIIHOC = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class.descriptorString();
    private final Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RIOIHHIHCRHOHOCORIHIHCICCOORRI = new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private boolean initialized = false;
    private final String RROROHIROIIHRCICHHRHICOOROCCCH;
    @Nullable
    private final MappingSet COCOHHIORIOICOHRCIRRHCHHOHRICH;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string) {
        this(string, null);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, @Nullable MappingSet mappingSet) {
        super();
        this.RROROHIROIIHRCICHHRHICOOROCCCH = string;
        this.COCOHHIORIOICOHRCIRRHCHHOHRICH = mappingSet;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ClassProvider classProvider) {
        JsonObject jsonObject;
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        JsonElement jsonElement = JsonParser.parseString(this.RROROHIROIIHRCICHHRHICOOROCCCH);
        if (jsonElement.isJsonObject() && (jsonObject = jsonElement.getAsJsonObject()).has("bridges")) {
            JsonArray jsonArray = jsonObject.getAsJsonArray("bridges");
            for (JsonElement jsonElement2 : jsonArray) {
                String string = jsonElement2.getAsString();
                ClassNode classNode = classProvider.getAsNode(string, 7);
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(classNode);
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
                this.RIOIHHIHCRHOHOCORIHIHCICCOORRI.put(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
        }
    }

    @Nullable
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRIIORRRCCIIHRRIOHOHHIHROCIOHI(ClassNode classNode) {
        Object object3;
        if ((classNode.access & 0x200) == 0 || classNode.visibleAnnotations == null) {
            return null;
        }
        Object object2 = null;
        for (Object object3 : classNode.visibleAnnotations) {
            if (!((AnnotationNode)object3).desc.equals(CCOICHIIIRROHRIRRIRHORORRIIHOC)) continue;
            object2 = object3;
            break;
        }
        if (object2 == null) {
            return null;
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object2);
        object3 = new ArrayList();
        for (MethodNode methodNode : classNode.methods) {
            AnnotationNode annotationNode = null;
            if (methodNode.visibleAnnotations != null) {
                for (AnnotationNode annotationNode2 : methodNode.visibleAnnotations) {
                    if (!annotationNode2.desc.equals(CCOICHIIIRROHRIRRIRHORORRIIHOC)) continue;
                    annotationNode = annotationNode2;
                    break;
                }
            }
            if (annotationNode == null) continue;
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(annotationNode, methodNode);
            ((ArrayList)object3).add(new com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2, methodNode));
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode.name, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, ((ArrayList)object3).toArray(new com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC[0]));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ClassNode classNode, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, ClassProvider classProvider) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classProvider);
        String string = this.COCOHHIORIOICOHRCIRRHCHHOHRICH == null ? classNode.name : RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((MappingSet)this.COCOHHIORIOICOHRCIRRHCHHOHRICH, (String)classNode.name);
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO).ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, classNode, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, classProvider));
    }

    public Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return Optional.ofNullable(this.RIOIHHIHCRHOHOCORIHIHCICCOORRI.get(string)).or(() -> this.RIOIHHIHCRHOHOCORIHIHCICCOORRI.values().stream().filter(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> string.equals(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO))).findFirst());
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        Object object2;
        if (cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getParams() != null) {
            for (Object object2 : cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getParams()) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CRIHCRIRROOHHOHCCHOCIICHHIRRHR)object2);
            }
        }
        if ((object2 = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH()) instanceof com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object2;
            object2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.name();
            if (this.COCOHHIORIOICOHRCIRRHCHHOHRICH != null) {
                object2 = this.COCOHHIORIOICOHRCIRRHCHHOHRICH.getClassMapping(RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((MappingSet)this.COCOHHIORIOICOHRCIRRHCHHOHRICH, (String)object2)).map(Mapping::getDeobfuscatedName).orElse((String)object2);
            }
            cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((OHICCRROROHOORIOHHOIHIHHIRCOHC)new com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((String)object2));
        }
    }

    @Nullable
    @Generated
    public MappingSet getMappings() {
        return this.COCOHHIORIOICOHRCIRRHCHHOHRICH;
    }

    static {
    }
}

