/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.richpresence.RichPresenceModule;
import com.lunarclient.apollo.richpresence.v1.OverrideServerRichPresenceMessage;
import com.lunarclient.apollo.richpresence.v1.ResetServerRichPresenceMessage;
import com.lunarclient.common.v1.ServerRichStatus;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Set;

public class OICHIRCRICRRCCOCCIRIIOCOOHOHCR
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR() {
        super(RichPresenceModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OverrideServerRichPresenceMessage.class, ResetServerRichPresenceMessage.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OverrideServerRichPresenceMessage.class).ifPresent(overrideServerRichPresenceMessage -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            ServerRichStatus serverRichStatus = ServerRichStatus.newBuilder().setSource(ServerRichStatus.Source.SOURCE_APOLLO).setGameName(overrideServerRichPresenceMessage.getGameName()).setGameVariantName(overrideServerRichPresenceMessage.getGameVariantName()).setGameState(overrideServerRichPresenceMessage.getGameState()).setPlayerState(overrideServerRichPresenceMessage.getPlayerState()).setMapName(overrideServerRichPresenceMessage.getMapName()).setSubServer(overrideServerRichPresenceMessage.getSubServer()).setTeamCurrentSize(overrideServerRichPresenceMessage.getTeamCurrentSize()).setTeamMaxSize(overrideServerRichPresenceMessage.getTeamMaxSize()).build();
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(serverRichStatus);
        }));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetServerRichPresenceMessage.class).flatMap(resetServerRichPresenceMessage -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO()).ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ServerRichStatus.getDefaultInstance()));
    }
}

