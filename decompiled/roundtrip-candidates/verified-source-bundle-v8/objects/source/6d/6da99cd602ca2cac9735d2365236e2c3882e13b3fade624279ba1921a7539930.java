/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.border.v1.DisplayBorderMessage;
import com.lunarclient.apollo.border.v1.RemoveBorderMessage;
import com.lunarclient.apollo.border.v1.ResetBordersMessage;
import com.lunarclient.apollo.common.v1.Cuboid2D;
import com.lunarclient.apollo.module.border.BorderModule;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Set;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super(BorderModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(DisplayBorderMessage.class, RemoveBorderMessage.class, ResetBordersMessage.class);
    }

    @Override
    protected void onEnable() {
        this.RRRCIOIIOIRHRROCORORCIHRCRIICO();
    }

    @Override
    protected void onDisable() {
        this.RRRCIOIIOIRHRROCORORCIHRCRIICO();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORHCOICCHIIOIIORIRRIOCOOOCRHHR();
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayBorderMessage.class).ifPresent(displayBorderMessage -> {
            double d;
            if (!displayBorderMessage.hasBounds()) {
                return;
            }
            String string = displayBorderMessage.getId();
            Cuboid2D cuboid2D = displayBorderMessage.getBounds();
            double d2 = cuboid2D.getMinX();
            double d3 = cuboid2D.getMinZ();
            double d4 = cuboid2D.getMaxX() + 1.0;
            double d5 = cuboid2D.getMaxZ() + 1.0;
            if (d2 > d4) {
                d = d2;
                d2 = d4;
                d4 = d;
            }
            if (d3 > d5) {
                d = d3;
                d3 = d5;
                d5 = d;
            }
            boolean bl = displayBorderMessage.getCancelEntry();
            boolean bl2 = displayBorderMessage.getCancelExit();
            boolean bl3 = displayBorderMessage.getCanShrinkOrExpand();
            int n = displayBorderMessage.getColor().getColor();
            if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().containsKey(string)) {
                hRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, d2, d3, d4, d5, displayBorderMessage.getDurationTicks(), bl, bl2, n);
                return;
            }
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(displayBorderMessage.getWorld(), n);
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO();
            int n2 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null ? 0 : iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getMinBuildHeight();
            int n3 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null ? 256 : iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getMaxBuildHeight();
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d2, n2, d3, d4, n3, d5);
            double d6 = (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMaxX() - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMinX()) / 2.0;
            double d7 = (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMaxZ() - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMinZ()) / 2.0;
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(d6 + d7);
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMinX() + d6, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getMinZ() + d7);
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH(bl);
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(bl2);
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI(bl3);
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(n);
            if (!bl3) {
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
            hRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(RemoveBorderMessage.class).ifPresent(removeBorderMessage -> hRIIORRRCCIIHRRIOHOHHIHROCIOHI.ROCCICHIORHIIHRIOHCCIIRCOHHRCR(removeBorderMessage.getId()));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetBordersMessage.class).ifPresent(resetBordersMessage -> this.RRRCIOIIOIRHRROCORORCIHRCRIICO());
    }

    private void RRRCIOIIOIRHRROCORORCIHRCRIICO() {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORHCOICCHIIOIIORIRRIOCOOOCRHHR().clear();
    }
}

