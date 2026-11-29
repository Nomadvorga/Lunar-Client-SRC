/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.nametag.NametagModule;
import com.lunarclient.apollo.nametag.v1.OverrideNametagMessage;
import com.lunarclient.apollo.nametag.v1.ResetNametagMessage;
import com.lunarclient.apollo.nametag.v1.ResetNametagsMessage;
import com.lunarclient.apollo.network.NetworkTypes;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.kyori.adventure.text.Component;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
extends com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
        super(NametagModule.class);
        this.handle(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OverrideNametagMessage.class, ResetNametagMessage.class, ResetNametagsMessage.class);
    }

    @Override
    protected void onEnable() {
        this.HCHIOIHHOHOOIHHCHHOHHRCOHOHCOC();
    }

    @Override
    protected void onDisable() {
        this.HCHIOIHHOHOOIHHCHHOHHRCOHOHCOC();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OverrideNametagMessage.class).ifPresent(overrideNametagMessage -> {
            if (!overrideNametagMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID = NetworkTypes.fromProtobuf(overrideNametagMessage.getPlayerUuid());
            List<Component> list = overrideNametagMessage.getAdventureJsonLinesList().stream().map(com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::RCROIRIHIHHHRCHROCHRCCCICCROHR).filter(Objects::nonNull).toList();
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HIHCHOIRRRRHICOORCIRIRCRIOICRC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().put(uUID, list);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetNametagMessage.class).ifPresent(resetNametagMessage -> {
            if (!resetNametagMessage.hasPlayerUuid()) {
                return;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HIHCHOIRRRRHICOORCIRIRCRIOICRC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().remove(NetworkTypes.fromProtobuf(resetNametagMessage.getPlayerUuid()));
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetNametagsMessage.class).ifPresent(resetNametagsMessage -> this.HCHIOIHHOHOOIHHCHHOHHRCOHOHCOC());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH) {
        if (iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.isCancelled()) {
            return;
        }
        Object object = iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.IRIRCICCRIROHIIRCCHICOHIOIIHOR();
        if (object instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)object;
            object = (List)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HIHCHOIRRRRHICOORCIRIRCRIOICRC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getUniqueID());
            if (object != null) {
                iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.getLines().clear();
                iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.getLines().addAll((Collection<Component>)object);
            }
        }
    }

    private void HCHIOIHHOHOOIHHCHHOHHRCOHOHCOC() {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HIHCHOIRRRRHICOORCIRIRCRIOICRC().clear();
    }
}

