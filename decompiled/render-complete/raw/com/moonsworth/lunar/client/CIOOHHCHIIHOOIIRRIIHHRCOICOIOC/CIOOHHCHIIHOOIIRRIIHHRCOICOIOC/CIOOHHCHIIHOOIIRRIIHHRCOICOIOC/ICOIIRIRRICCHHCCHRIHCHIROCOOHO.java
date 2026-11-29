/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.coloredfire.v1.OverrideColoredFireMessage;
import com.lunarclient.apollo.coloredfire.v1.ResetColoredFireMessage;
import com.lunarclient.apollo.coloredfire.v1.ResetColoredFiresMessage;
import com.lunarclient.apollo.module.coloredfire.ColoredFireModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Set;
import java.util.UUID;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final Object2IntMap<UUID> CCRRROIROCHOHCCCHCIIICHRICCCRC = new Object2IntOpenHashMap();

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super(ColoredFireModule.class);
        this.CCRRROIROCHOHCCCHCIIICHRICCCRC.defaultReturnValue(-1);
        this.handle(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH -> this.CCRRROIROCHOHCCCHCIIICHRICCCRC.removeInt((Object)hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CHOCCIHOIHRRIOHIIIIIIOHRIHIHRH().bridge$getUniqueID()));
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OverrideColoredFireMessage.class, ResetColoredFireMessage.class, ResetColoredFiresMessage.class);
    }

    @Override
    protected void onEnable() {
        this.RRCICRCCCOOHOOICHCOCCCICHHCCOH();
    }

    @Override
    protected void onDisable() {
        this.RRCICRCCCOOHOOICHCOCCCICHHCCOH();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OverrideColoredFireMessage.class).ifPresent(overrideColoredFireMessage -> {
            if (!overrideColoredFireMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID = NetworkTypes.fromProtobuf(overrideColoredFireMessage.getPlayerUuid());
            int n = overrideColoredFireMessage.getColor().getColor();
            this.CCRRROIROCHOHCCCHCIIICHRICCCRC.put((Object)uUID, n);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetColoredFireMessage.class).ifPresent(resetColoredFireMessage -> {
            if (!resetColoredFireMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID = NetworkTypes.fromProtobuf(resetColoredFireMessage.getPlayerUuid());
            this.CCRRROIROCHOHCCCHCIIICHRICCCRC.removeInt((Object)uUID);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetColoredFiresMessage.class).ifPresent(resetColoredFiresMessage -> this.RRCICRCCCOOHOOICHCOCCCICHHCCOH());
    }

    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION <= 25) {
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO).bridge$getUniqueID()) != -1;
        }
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getUniqueID()) != -1;
        }
        return false;
    }

    public int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION <= 25) {
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO).bridge$getUniqueID());
        }
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getUniqueID());
        }
        return -1;
    }

    public boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(UUID uUID) {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(uUID) != -1;
    }

    public int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(UUID uUID) {
        return this.CCRRROIROCHOHCCCHCIIICHRICCCRC.getInt((Object)uUID);
    }

    private void RRCICRCCCOOHOOICHCOCCCICHHCCOH() {
        this.CCRRROIROCHOHCCCHCIIICHRICCCRC.clear();
    }
}

