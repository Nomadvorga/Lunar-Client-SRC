/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.glow.v1.OverrideGlowEffectMessage;
import com.lunarclient.apollo.glow.v1.ResetGlowEffectMessage;
import com.lunarclient.apollo.glow.v1.ResetGlowEffectsMessage;
import com.lunarclient.apollo.module.glow.GlowModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Set;
import java.util.UUID;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static final int ICORHOCRRHRCRCIOROHIHHOHHOOOOR = Integer.MIN_VALUE;
    private final Object2IntMap<UUID> CROOOOICOICRCIHOHCCHCCHHICIIRO = new Object2IntOpenHashMap();

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super(GlowModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OverrideGlowEffectMessage.class, ResetGlowEffectMessage.class, ResetGlowEffectsMessage.class);
    }

    @Override
    protected void onEnable() {
        this.IHRRICICRHRCCICOCCOROHCHHHCCHH();
    }

    @Override
    protected void onDisable() {
        this.IHRRICICRHRCCICOCCOROHCHHHCCHH();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OverrideGlowEffectMessage.class).ifPresent(overrideGlowEffectMessage -> {
            if (!overrideGlowEffectMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID = NetworkTypes.fromProtobuf(overrideGlowEffectMessage.getPlayerUuid());
            if (overrideGlowEffectMessage.hasColor()) {
                this.CROOOOICOICRCIHOHCCHCCHHICIIRO.put((Object)uUID, overrideGlowEffectMessage.getColor().getColor());
            } else {
                this.CROOOOICOICRCIHOHCCHCCHHICIIRO.put((Object)uUID, Integer.MIN_VALUE);
            }
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetGlowEffectMessage.class).ifPresent(resetGlowEffectMessage -> {
            if (!resetGlowEffectMessage.hasPlayerUuid()) {
                return;
            }
            UUID uUID = NetworkTypes.fromProtobuf(resetGlowEffectMessage.getPlayerUuid());
            this.CROOOOICOICRCIHOHCCHCCHHICIIRO.removeInt((Object)uUID);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetGlowEffectsMessage.class).ifPresent(resetGlowEffectsMessage -> this.IHRRICICRHRCCICOCCOROHCHHHCCHH());
    }

    public boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return this.CROOOOICOICRCIHOHCCHCCHHICIIRO.containsKey((Object)cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getUniqueID());
    }

    public int OOOIOHCCCRHHIIRHHIORRIOIRORICO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return this.OHICCRROROHOORIOHHOIHIHHIRCOHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getUniqueID());
    }

    public int OHICCRROROHOORIOHHOIHIHHIRCOHC(UUID uUID) {
        return this.CROOOOICOICRCIHOHCCHCCHHICIIRO.getInt((Object)uUID);
    }

    private void IHRRICICRHRCCICOCCOROHCHHHCCHH() {
        this.CROOOOICOICRCIHOHCCHCCHHICIIRO.clear();
    }
}

