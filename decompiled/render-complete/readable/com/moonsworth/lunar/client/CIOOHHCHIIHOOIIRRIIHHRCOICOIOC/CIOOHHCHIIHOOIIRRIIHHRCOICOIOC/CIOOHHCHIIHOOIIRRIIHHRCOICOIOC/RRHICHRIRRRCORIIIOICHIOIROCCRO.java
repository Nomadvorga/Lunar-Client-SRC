/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.entity.v1.FlipEntityMessage;
import com.lunarclient.apollo.entity.v1.OverrideRainbowSheepMessage;
import com.lunarclient.apollo.entity.v1.ResetFlipedEntityMessage;
import com.lunarclient.apollo.entity.v1.ResetRainbowSheepMessage;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.Generated;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private Set<Object> RHOHRCICOIHHRIRICHRCHRIHIIIRRR = new HashSet<Object>();
    private Set<Object> OORCROIHCOHOIHIRORCCRHHRIIRCCR = new HashSet<Object>();

    public RRHICHRIRRRCORIIIOICHIOIROCCRO() {
        super(EntityModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OverrideRainbowSheepMessage.class, ResetRainbowSheepMessage.class, FlipEntityMessage.class, ResetFlipedEntityMessage.class);
    }

    @Override
    protected void onEnable() {
        this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR.clear();
        this.OORCROIHCOHOIHIRORCCRHHRIIRCCR.clear();
    }

    @Override
    protected void onDisable() {
        this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR.clear();
        this.OORCROIHCOHOIHIRORCCRHHRIIRCCR.clear();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OverrideRainbowSheepMessage.class).ifPresent(overrideRainbowSheepMessage -> this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR.addAll(this.CCIHRCIHIIRIRCCRORROORHRRRICCC(overrideRainbowSheepMessage.getEntityIdsList())));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetRainbowSheepMessage.class).ifPresent(resetRainbowSheepMessage -> this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR.removeAll(this.CCIHRCIHIIRIRCCRORROORHRRRICCC(resetRainbowSheepMessage.getEntityIdsList())));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(FlipEntityMessage.class).ifPresent(flipEntityMessage -> this.OORCROIHCOHOIHIRORCCRHHRIIRCCR.addAll(this.CCIHRCIHIIRIRCCRORROORHRRRICCC(flipEntityMessage.getEntityIdsList())));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetFlipedEntityMessage.class).ifPresent(resetFlipedEntityMessage -> this.OORCROIHCOHOIHIRORCCRHHRIIRCCR.removeAll(this.CCIHRCIHIIRIRCCRORROORHRRRICCC(resetFlipedEntityMessage.getEntityIdsList())));
    }

    public boolean ORRCOOOIRRCRCCORCROOIRIOCRHRCR() {
        return OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 5 && OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION <= 25;
    }

    public boolean CRIHCRIRROOHHOHCCHOCIICHHIRRHR(UUID uUID) {
        return this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR.contains(uUID);
    }

    public boolean HHOROIOROHOCRHCRCCCHORRCIORIRI(int n) {
        return this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR.contains(n);
    }

    public boolean RRHICHRIRRRCORIIIOICHIOIROCCRO(UUID uUID) {
        return this.OORCROIHCOHOIHIRORCCRHHRIIRCCR.contains(uUID);
    }

    public boolean HIHIOORROORIICRIHCRIIHRRHIRHOR(int n) {
        return this.OORCROIHCOHOIHIRORCCRHHRIIRCCR.contains(n);
    }

    private Set<Object> CCIHRCIHIIRIRCCRORROORHRRRICCC(List<EntityId> list) {
        boolean bl = this.ORRCOOOIRRCRCCORCROOIRIOCRHRCR();
        return list.stream().map(NetworkTypes::fromProtobuf).map(apolloEntity -> bl ? apolloEntity.getEntityUuid() : Integer.valueOf(apolloEntity.getEntityId())).collect(Collectors.toSet());
    }

    @Generated
    public Set<Object> HOOICOIOOCOCIOCCHHICOROCHHOIRO() {
        return this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR;
    }

    @Generated
    public Set<Object> ROHORRRCCCRHIOHHIORHHOOOIRCOCO() {
        return this.OORCROIHCOHOIHIRORCCRHHRIIRCCR;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Set<Object> set) {
        this.RHOHRCICOIHHRIRICHRCHRIHIIIRRR = set;
    }

    @Generated
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Set<Object> set) {
        this.OORCROIHCOHOIHIRORCCRHHRIIRCCR = set;
    }
}

