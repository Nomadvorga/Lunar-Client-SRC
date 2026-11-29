/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.hologram.v1.DisplayHologramMessage;
import com.lunarclient.apollo.hologram.v1.RemoveHologramMessage;
import com.lunarclient.apollo.hologram.v1.ResetHologramsMessage;
import com.lunarclient.apollo.module.hologram.HologramModule;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Objects;
import java.util.Set;
import net.kyori.adventure.text.Component;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super(HologramModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(DisplayHologramMessage.class, RemoveHologramMessage.class, ResetHologramsMessage.class);
    }

    @Override
    protected void onEnable() {
        this.CHIHIHRCCIICRRHIIOICCRIIRCHORO();
    }

    @Override
    protected void onDisable() {
        this.CHIHIHRCCIICRRHIIOICCRIIRCHORO();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayHologramMessage.class).ifPresent(displayHologramMessage -> {
            if (!displayHologramMessage.hasLocation()) {
                return;
            }
            String string = displayHologramMessage.getId();
            Component[] componentArray = (Component[])displayHologramMessage.getAdventureJsonLinesList().stream().map(com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::RCROIRIHIHHHRCHROCHRCCCICCROHR).filter(Objects::nonNull).toArray(Component[]::new);
            Location location = displayHologramMessage.getLocation();
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, componentArray, location.getX(), location.getY(), location.getZ(), displayHologramMessage.getShowThroughWalls(), displayHologramMessage.getShowShadow(), displayHologramMessage.getShowBackground(), true);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCIROROHHHHIIHIIRCRHRROIHRRCHC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().put(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(RemoveHologramMessage.class).ifPresent(removeHologramMessage -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCIROROHHHHIIHIIRCRHRROIHRRCHC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().remove(removeHologramMessage.getId()));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetHologramsMessage.class).ifPresent(resetHologramsMessage -> this.CHIHIHRCCIICRRHIIOICCRIIRCHORO());
    }

    private void CHIHIHRCCIICRRHIIOICCRIIRCHORO() {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCIROROHHHHIIHIIRCRHRROIHRRCHC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().entrySet().removeIf(entry -> ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)entry.getValue()).CHHCIHOCCIRIIOICROOCRHHCRHRHHR());
    }
}

