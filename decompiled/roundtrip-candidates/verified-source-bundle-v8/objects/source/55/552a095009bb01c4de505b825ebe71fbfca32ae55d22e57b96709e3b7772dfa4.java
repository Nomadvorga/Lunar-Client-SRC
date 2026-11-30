/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.PlayerLocation;
import com.lunarclient.apollo.module.packetenrichment.PacketEnrichmentModule;
import com.lunarclient.apollo.module.packetenrichment.raytrace.RayTraceResult;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfo;
import com.lunarclient.apollo.packetenrichment.v1.PlayerAttackMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerChatCloseMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerChatOpenMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfo;
import com.lunarclient.apollo.packetenrichment.v1.PlayerUseItemBucketMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerUseItemMessage;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.Generated;

public class CRHICOOOCRHRIIHHOHHCRHICHIHROC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final Map<UUID, Double> CROIHICOCCHHCHCHHHCHCIOORCHCOR = new HashMap<UUID, Double>();

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
        super(PacketEnrichmentModule.class);
        this.handle(OCOIRIOIHHHOOIRICRIOCRORIIOROI.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    protected void onEnable() {
        this.CROIHICOCCHHCHCHHHCHCIOORCHCOR.clear();
    }

    @Override
    protected void onDisable() {
        this.CROIHICOCCHHCHCHHHCHCIOORCHCOR.clear();
    }

    @Override
    public Collection<Option<?, ?, ?>> RCCICCOIIHRHROCOOCHCRIIHHORIRC() {
        return List.of(PacketEnrichmentModule.PLAYER_ATTACK_PACKET, PacketEnrichmentModule.PLAYER_CHAT_OPEN_PACKET, PacketEnrichmentModule.PLAYER_CHAT_CLOSE_PACKET, PacketEnrichmentModule.PLAYER_USE_ITEM_PACKET, PacketEnrichmentModule.PLAYER_USE_ITEM_BUCKET_PACKET);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        Object object;
        block6: {
            block5: {
                object = oCOIRIOIHHHOOIRICRIOCRORIIOROI.CHOCCIHOIHRRIOHIIIIIIOHRIHIHRH();
                if (!(object instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) break block5;
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
                object = oCOIRIOIHHHOOIRICRIOCRORIIOROI.HOROCHOROOHOHORRCRIHIRICOIOCHR();
                if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) break block6;
            }
            return;
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = object;
        object = this.CROIHICOCCHHCHCHHHCHCIOORCHCOR.remove(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getUniqueID());
        if (object == null) {
            return;
        }
        PacketInfo packetInfo = this.OROCROHOORHHOCORHHHICOCRORHHHH();
        PlayerInfo playerInfo = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        PlayerInfo playerInfo2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        if (playerInfo == null || playerInfo2 == null) {
            return;
        }
        PlayerAttackMessage playerAttackMessage = PlayerAttackMessage.newBuilder().setPacketInfo(packetInfo).setTargetInfo(playerInfo2).setAttackerInfo(playerInfo).setDistance((Double)object).build();
        this.sendPacket(playerAttackMessage);
    }

    public void HRCICCIHHCRCROOIHHCIIHRHOIHOOI(boolean bl) {
        PlayerInfo playerInfo = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH());
        if (playerInfo == null) {
            return;
        }
        GeneratedMessageV3 generatedMessageV3 = bl ? PlayerChatOpenMessage.newBuilder().setPacketInfo(this.OROCROHOORHHOCORHHHICOCRORHHHH()).setPlayerInfo(playerInfo).build() : PlayerChatCloseMessage.newBuilder().setPacketInfo(this.OROCROHOORHHOCORHHHICOCRORHHHH()).setPlayerInfo(playerInfo).build();
        this.sendPacket(generatedMessageV3);
    }

    public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(boolean bl) {
        PlayerInfo playerInfo = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH());
        if (playerInfo == null) {
            return;
        }
        PlayerUseItemMessage playerUseItemMessage = PlayerUseItemMessage.newBuilder().setPacketInfo(this.OROCROHOORHHOCORHHHICOCRORHHHH()).setPlayerInfo(playerInfo).setMainHand(bl).build();
        this.sendPacket(playerUseItemMessage);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RayTraceResult rayTraceResult) {
        PlayerInfo playerInfo = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH());
        if (playerInfo == null) {
            return;
        }
        PlayerUseItemBucketMessage playerUseItemBucketMessage = PlayerUseItemBucketMessage.newBuilder().setPacketInfo(this.OROCROHOORHHOCORHHHICOCRORHHHH()).setPlayerInfo(playerInfo).setRayTraceResult(NetworkTypes.toProtobuf(rayTraceResult)).build();
        this.sendPacket(playerUseItemBucketMessage);
    }

    private PlayerInfo OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        PlayerLocation playerLocation = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (playerLocation == null) {
            return null;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 == null) {
            return null;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getMovementInput();
        return PlayerInfo.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID())).setLocation(playerLocation).setSneaking(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSneaking()).setSprinting(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSprinting()).setJumping(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$isJumping()).setForwardSpeed(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getForwardSpeed()).setStrafeSpeed(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getStrafeSpeed()).build();
    }

    private PlayerInfo OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        PlayerLocation playerLocation = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (playerLocation == null) {
            return null;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 == null) {
            return null;
        }
        return PlayerInfo.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID())).setLocation(playerLocation).setSneaking(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSneaking()).setSprinting(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSprinting()).build();
    }

    private PlayerLocation CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return null;
        }
        return PlayerLocation.newBuilder().setLocation(Location.newBuilder().setWorld(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().getWorld()).setX(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosX()).setY(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosY()).setZ(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosZ()).build()).setYaw((float)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getRotationYaw()).setPitch((float)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getRotationPitch()).build();
    }

    public PacketInfo OROCROHOORHHOCORHHHICOCRORHHHH() {
        return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(System.currentTimeMillis());
    }

    public PacketInfo HRIIORRRCCIIHRRIOHOHHIHROCIOHI(long l) {
        return PacketInfo.newBuilder().setInstantiationTime(NetworkTypes.toProtobuf(l)).build();
    }

    @Generated
    public Map<UUID, Double> RHCIRHCCHCRHIRIOHOCRIROOCOICOI() {
        return this.CROIHICOCCHHCHCHHHCHCIOORCHCOR;
    }
}

