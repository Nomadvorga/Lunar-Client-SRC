/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIICRROROOHOHROORCHHCIIRRCIORC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIICRROROOHOHROORCHHCIIRRCIORC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashSet;
import java.util.Set;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    final private Set<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ORHROCHOCRCICIICOCRIRCHOIRRIRH = new HashSet<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.ORHROCHOCRCICIICOCRIRCHOIRRIRH.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Title title, int n, float f, float f2, float f3, float f4, boolean bl, boolean bl2, boolean bl3) {
        int n2;
        Object object;
        if (title == null) {
            return;
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII();
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getGuiIngame();
        float f5 = (float)n - oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORRIRICIRCHIIOCIROCORIOIOIRHIR();
        int n3 = 255;
        if (!bl) {
            object = title.times();
            int n4 = (int)(object.fadeIn().toMillis() / 50L);
            int n5 = (int)(object.stay().toMillis() / 50L);
            n2 = (int)(object.fadeOut().toMillis() / 50L);
            if (n > n2 + n5) {
                float f6 = (float)(n4 + n5 + n2) - f5;
                n3 = (int)(f6 * 255.0f / (float)n4);
            }
            if (n <= n2) {
                n3 = (int)(f5 * 255.0f / (float)n2);
            }
            n3 = com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.clamp(n3, 0, 255);
        }
        if (n3 > 8) {
            Object object2;
            Integer n6;
            object = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(f + f3 / 2.0f, f2 + f4 / 2.0f, 0.0);
            float f7 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWidth(title.subtitle(), (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object) / 2.0f;
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(2.0f, 2.0f, 2.0f);
            float f8 = 1.0f;
            if (!bl && title.equals(rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getTitle())) {
                f8 = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getTitleScale();
            }
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(f8, f8, f8);
            n2 = n3 << 24 & 0xFF000000;
            if (bl3) {
                int n7 = 0xFFFFFF;
                for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.ORHROCHOCRCICIICOCRIRCHOIRRIRH) {
                    n6 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, title.subtitle());
                    if (n6 == null) continue;
                    n7 = n6;
                    break;
                }
                object2 = title.subtitle();
                if ((n7 &= 0xFFFFFF) != 0xFFFFFF) {
                    object2 = Component.text(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(object2)));
                }
                if (!OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OIHOHIIHIRICCOIIHICHCHRRHRCIRR()) {
                    object.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, (Component)object2, -f7, 7.0f, n7 | n2, true);
                } else {
                    if (n7 == 0xFFFFFF) {
                        n7 = title.subtitle().colorIfAbsent(NamedTextColor.WHITE).color().value();
                    }
                    object.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, (Component)object2, -f7, 7.0f, n7 | n2, true);
                }
            }
            if (bl2) {
                oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(2.0f, 2.0f, 2.0f);
                f7 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWidth(title.title(), (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object) / 2.0f;
                int n8 = 0xFFFFFF;
                for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.ORHROCHOCRCICIICOCRIRCHOIRRIRH) {
                    n6 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(title.title(), null);
                    if (n6 == null) continue;
                    n8 = n6;
                    break;
                }
                object2 = title.title();
                if ((n8 &= 0xFFFFFF) != 0xFFFFFF) {
                    object2 = Component.text(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent((Component)object2)));
                }
                if (!OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OIHOHIIHIRICCOIIHICHCHRRHRCIRR()) {
                    object.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, (Component)object2, -f7, -8.75f, n8 | n2, true);
                } else {
                    if (n8 == 0xFFFFFF) {
                        n8 = title.title().colorIfAbsent(NamedTextColor.WHITE).color().value();
                    }
                    object.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, (Component)object2, -f7, -8.75f, n8 | n2, true);
                }
            }
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
        }
    }
}

