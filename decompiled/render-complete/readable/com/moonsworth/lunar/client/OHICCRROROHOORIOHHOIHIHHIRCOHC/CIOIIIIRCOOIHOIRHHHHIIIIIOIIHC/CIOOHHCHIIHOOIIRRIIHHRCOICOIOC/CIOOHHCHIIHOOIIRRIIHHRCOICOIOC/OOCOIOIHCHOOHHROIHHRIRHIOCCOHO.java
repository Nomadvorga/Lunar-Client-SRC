/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Arrays;
import java.util.Map;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICHHOCCRROIHOOCHCIIIORIRROHORC = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("showArmorToughness", false);
    private String HHCCICRHROHORROOOCHIIROCHORRCR = "";
    private String ORRHRHCRHHHIIROHHROHIIIOROCORI = "";

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        super(false);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIHRORICIOCHOOROHRICOCIRRICOR, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC));
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RRROIOIHRHCRIHCIIORIOHIRRHRRCI, ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.GENERAL));
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO, OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(0.0f, -90.0f, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BOTTOM_RIGHT, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(18, 20, 28, 34, 50, 62), bl -> {
            if (bl) {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6 && this.ICHHOCCRROIHOOCHCIIIORIRROHORC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                    return Arrays.asList("80%", "+2.0");
                }
                return "80%";
            }
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6 && this.ICHHOCCRROIHOOCHCIIIORIRROHORC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && !this.ORRHRHCRHHHIIROHHROHIIIOROCORI.isEmpty()) {
                return Arrays.asList(this.HHCCICRHROHORROOOCHIIROCHORRCR, this.ORRHRHCRHHHIIROHHROHIIIOROCORI);
            }
            return this.HHCCICRHROHORROOOCHIIROCHORRCR;
        }));
        this.handle(OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, oOOIOHCCCRHHIIRHHIORRIOIRORICO -> this.IHCOCCHORICHHIRHCIIIHOIHOIRHOR());
        this.ICHHOCCRROIHOOCHCIIIORIRROHORC.HRIOHIIRHHRHHCRORHHIIIICCRRICC(bl -> this.IHCOCCHORICHHIRHCIIIHOIHOIRHOR());
    }

    @Override
    public String getId() {
        return "ARMORSTATUS_PROTECTION_CHILD";
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.ICHHOCCRROIHOOCHCIIIORIRROHORC);
        }
    }

    protected void IHCOCCHORICHHIRHCIIIHOIHOIRHOR() {
        Object object;
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return;
        }
        float f = 0.0f;
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6 && this.ICHHOCCRROIHOOCHCIIIORIRROHORC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            for (COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR : COOCOOOHIOOOOCHRIRIRORHOHIOCHR.armorValues()) {
                Object object2;
                RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getEquipmentInSlot(cOOCOOOHIOOOOCHRIRIRORHOHIOCHR);
                if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || !((object2 = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItem()) instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) continue;
                object = (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object2;
                f += object.bridge$getArmorToughness(rHRIIIOICIOOICOHOIHHIIRORHORIR);
            }
            this.ORRHRHCRHHHIIROHHROHIIIOROCORI = "+" + f;
        }
        int n = 0;
        int n2 = 0;
        block1: for (Object object2 : COOCOOOHIOOOOCHRIRIRORHOHIOCHR.armorValues()) {
            object = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getEquipmentInSlot((COOCOOOHIOOOOCHRIRIRORHOHIOCHR)((Object)object2));
            if (object == null) continue;
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = object.bridge$getItem();
            if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$isArmor()) {
                n += this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((COOCOOOHIOOOOCHRIRIRORHOHIOCHR)((Object)object2), ((com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)oOOIOHCCCRHHIIRHHIORRIOIRORICO).bridge$getArmorMaterial());
            }
            for (Map.Entry<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Integer> entry : object.bridge$getEnchantments().entrySet()) {
                if (!entry.getKey().bridge$isProtection()) continue;
                n2 = (int)((double)n2 + Math.floor((double)(6 + entry.getValue() ^ 2) * 0.75 / 3.0));
                continue block1;
            }
        }
        float f2 = Math.min((float)Math.min(n2, 25) * 0.04f * 0.75f, 0.8f);
        float f3 = 1.0f - (1.0f - (float)n * 0.04f) * (1.0f - f2);
        this.HHCCICRHROHORROOOCHIIROCHORRCR = String.format("%3.1f%%", Float.valueOf(f3 * 100.0f));
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            case CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DIAMOND -> 2;
            case CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NETHERITE -> 3;
            default -> 0;
        };
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return switch (cOOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
            default -> throw new IncompatibleClassChangeError();
            case COOCOOOHIOOOOCHRIRIRORHOHIOCHR.HEAD -> {
                switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case LEATHER: {
                        yield 1;
                    }
                    case COPPER: 
                    case CHAIN: 
                    case IRON: 
                    case GOLD: 
                    case TURTLE: 
                    case TURTLE_SCUTE: {
                        yield 2;
                    }
                    case DIAMOND: 
                    case NETHERITE: {
                        yield 3;
                    }
                    case ARMADILLO: 
                    case UNKNOWN: 
                }
                yield 0;
            }
            case COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CHEST -> {
                switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case LEATHER: {
                        yield 3;
                    }
                    case COPPER: {
                        yield 4;
                    }
                    case CHAIN: 
                    case GOLD: {
                        yield 5;
                    }
                    case IRON: {
                        yield 6;
                    }
                    case DIAMOND: 
                    case NETHERITE: {
                        yield 8;
                    }
                    case TURTLE: 
                    case TURTLE_SCUTE: 
                    case ARMADILLO: 
                    case UNKNOWN: 
                }
                yield 0;
            }
            case COOCOOOHIOOOOCHRIRIRORHOHIOCHR.LEGS -> {
                switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case LEATHER: {
                        yield 2;
                    }
                    case COPPER: 
                    case GOLD: {
                        yield 3;
                    }
                    case CHAIN: {
                        yield 4;
                    }
                    case IRON: {
                        yield 5;
                    }
                    case DIAMOND: 
                    case NETHERITE: {
                        yield 6;
                    }
                    case TURTLE: 
                    case TURTLE_SCUTE: 
                    case ARMADILLO: 
                    case UNKNOWN: 
                }
                yield 0;
            }
            case COOCOOOHIOOOOCHRIRIRORHOHIOCHR.FEET -> {
                switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case LEATHER: 
                    case COPPER: 
                    case CHAIN: 
                    case GOLD: {
                        yield 1;
                    }
                    case IRON: {
                        yield 2;
                    }
                    case DIAMOND: 
                    case NETHERITE: {
                        yield 3;
                    }
                    case TURTLE: 
                    case TURTLE_SCUTE: 
                    case ARMADILLO: 
                    case UNKNOWN: 
                }
                yield 0;
            }
            case COOCOOOHIOOOOCHRIRIRORHOHIOCHR.MAINHAND, COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OFFHAND -> 0;
        };
    }
}

