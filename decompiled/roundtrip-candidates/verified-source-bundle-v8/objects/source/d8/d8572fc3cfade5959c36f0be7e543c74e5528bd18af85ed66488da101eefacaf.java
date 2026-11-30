/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.collect.Sets;
import com.google.protobuf.Message;
import com.lunarclient.apollo.limb.v1.ArmorPiece;
import com.lunarclient.apollo.limb.v1.BodyPart;
import com.lunarclient.apollo.limb.v1.HideArmorPiecesMessage;
import com.lunarclient.apollo.limb.v1.HideBodyPartMessage;
import com.lunarclient.apollo.limb.v1.ResetArmorPiecesMessage;
import com.lunarclient.apollo.limb.v1.ResetBodyPartMessage;
import com.lunarclient.apollo.module.limb.LimbModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.Generated;

public class ROHRORIOICHORHHHCRCIIRRHCCCOIR
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final Map<UUID, Set<com.lunarclient.apollo.module.limb.ArmorPiece>> OICCCICCCOIHCOHHHHCHRCROCCOCIC = new HashMap<UUID, Set<com.lunarclient.apollo.module.limb.ArmorPiece>>();
    private final Map<UUID, Set<com.lunarclient.apollo.module.limb.BodyPart>> RIIIHHCRHORCIHORROOOHOHIRORHRI = new HashMap<UUID, Set<com.lunarclient.apollo.module.limb.BodyPart>>();

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR() {
        super(LimbModule.class);
        this.handle(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(HideArmorPiecesMessage.class, ResetArmorPiecesMessage.class, HideBodyPartMessage.class, ResetBodyPartMessage.class);
    }

    @Override
    protected void onEnable() {
        this.OICCCICCCOIHCOHHHHCHRCROCCOCIC.clear();
        this.RIIIHHCRHORCIHORROOOHOHIRORHRI.clear();
    }

    @Override
    protected void onDisable() {
        this.OICCCICCCOIHCOHHHHCHRCROCCOCIC.clear();
        this.RIIIHHCRHORCIHORROOOHOHIRORHRI.clear();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(HideArmorPiecesMessage.class).ifPresent(hideArmorPiecesMessage -> {
            if (!hideArmorPiecesMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID2 = NetworkTypes.fromProtobuf(hideArmorPiecesMessage.getPlayerUuid());
            Set<com.lunarclient.apollo.module.limb.ArmorPiece> set = this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(hideArmorPiecesMessage.getArmorPiecesList());
            this.OICCCICCCOIHCOHHHHCHRCROCCOCIC.computeIfAbsent(uUID2, uUID -> Sets.newHashSet()).addAll(set);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetArmorPiecesMessage.class).ifPresent(resetArmorPiecesMessage -> {
            if (!resetArmorPiecesMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID2 = NetworkTypes.fromProtobuf(resetArmorPiecesMessage.getPlayerUuid());
            Set<com.lunarclient.apollo.module.limb.ArmorPiece> set = this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(resetArmorPiecesMessage.getArmorPiecesList());
            this.OICCCICCCOIHCOHHHHCHRCROCCOCIC.computeIfAbsent(uUID2, uUID -> Sets.newHashSet()).removeAll(set);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(HideBodyPartMessage.class).ifPresent(hideBodyPartMessage -> {
            if (!hideBodyPartMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID2 = NetworkTypes.fromProtobuf(hideBodyPartMessage.getPlayerUuid());
            Set<com.lunarclient.apollo.module.limb.BodyPart> set = this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(hideBodyPartMessage.getBodyPartsList());
            this.RIIIHHCRHORCIHORROOOHOHIRORHRI.computeIfAbsent(uUID2, uUID -> Sets.newHashSet()).addAll(set);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetBodyPartMessage.class).ifPresent(resetBodyPartMessage -> {
            if (!resetBodyPartMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID2 = NetworkTypes.fromProtobuf(resetBodyPartMessage.getPlayerUuid());
            Set<com.lunarclient.apollo.module.limb.BodyPart> set = this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(resetBodyPartMessage.getBodyPartsList());
            this.RIIIHHCRHORCIHORROOOHOHIRORHRI.computeIfAbsent(uUID2, uUID -> Sets.newHashSet()).removeAll(set);
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRCOCORRCRHRIRHIOCHROCRCHH();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2;
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 0 || cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isMainModel()) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCIOHICRRROIHRRIIRCIHCRCHCOIRI().HRIIORRRCCIIHRRIOHOHHIHROCIOHI(LimbModule.class).ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
                    ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR = (ROHRORIOICHORHHHCRCIIRRHCCCOIR)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
                    Set<com.lunarclient.apollo.module.limb.BodyPart> set = rOHRORIOICHORHHHCRCIIRRHCCCOIR.CHOCCOIIRRCORHHOHHOCROIOIRCIOR().get(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHCHHHRIRHHIIOHHRRHIOHIRCOHRRH().bridge$getUniqueID());
                    if (set == null || set.isEmpty()) {
                        return;
                    }
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHRIOORHOCHCHROOCCHRCRHRHROHC().addAll(set);
                });
            }
        }
    }

    private Set<com.lunarclient.apollo.module.limb.ArmorPiece> HHIICHROIRHHCIRCIIOCOOHICCRIOC(List<ArmorPiece> list) {
        com.lunarclient.apollo.module.limb.ArmorPiece[] armorPieceArray = com.lunarclient.apollo.module.limb.ArmorPiece.values();
        return list.stream().map(armorPiece -> armorPieceArray[armorPiece.ordinal() - 1]).collect(Collectors.toSet());
    }

    private Set<com.lunarclient.apollo.module.limb.BodyPart> HRCICCIHHCRCROOIHHCIIHRHOIHOOI(List<BodyPart> list) {
        com.lunarclient.apollo.module.limb.BodyPart[] bodyPartArray = com.lunarclient.apollo.module.limb.BodyPart.values();
        return list.stream().map(bodyPart -> bodyPartArray[bodyPart.ordinal() - 1]).collect(Collectors.toSet());
    }

    @Generated
    public Map<UUID, Set<com.lunarclient.apollo.module.limb.ArmorPiece>> ICCRCOIOICCRRRIIRIIIOHOCRCHHRH() {
        return this.OICCCICCCOIHCOHHHHCHRCROCCOCIC;
    }

    @Generated
    public Map<UUID, Set<com.lunarclient.apollo.module.limb.BodyPart>> CHOCCOIIRRCORHHOHHOCROIOIRCIOR() {
        return this.RIIIHHCRHORCIHORROOOHOHIRORHRI;
    }
}

