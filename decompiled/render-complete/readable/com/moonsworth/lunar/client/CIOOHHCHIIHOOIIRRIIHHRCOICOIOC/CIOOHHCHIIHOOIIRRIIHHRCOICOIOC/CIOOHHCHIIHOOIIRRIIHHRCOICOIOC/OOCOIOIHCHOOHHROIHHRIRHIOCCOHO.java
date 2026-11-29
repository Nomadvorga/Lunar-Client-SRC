/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.beam.v1.DisplayBeaconBeamMessage;
import com.lunarclient.apollo.beam.v1.RemoveBeaconBeamMessage;
import com.lunarclient.apollo.beam.v1.ResetBeaconBeamsMessage;
import com.lunarclient.apollo.module.beam.Beam;
import com.lunarclient.apollo.module.beam.BeamModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final Map<String, Beam> ORCIHIRRIHRCRHOOCIORIIIIIICCHI = new HashMap<String, Beam>();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super(BeamModule.class);
    }

    @Override
    protected void onEnable() {
        this.RIICIOCOIHRHHORIICRRHROOOIIOCH();
    }

    @Override
    protected void onDisable() {
        this.RIICIOCOIHRHHORIICRRHROOOIIOCH();
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(DisplayBeaconBeamMessage.class, RemoveBeaconBeamMessage.class, ResetBeaconBeamsMessage.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayBeaconBeamMessage.class).ifPresent(displayBeaconBeamMessage -> {
            if (!displayBeaconBeamMessage.hasLocation()) {
                return;
            }
            String string = displayBeaconBeamMessage.getId();
            this.ORCIHIRRIHRCRHOOCIORIIIIIICCHI.put(string, Beam.builder().color(NetworkTypes.fromProtobuf(displayBeaconBeamMessage.getColor())).location(NetworkTypes.fromProtobuf(displayBeaconBeamMessage.getLocation())).build());
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(RemoveBeaconBeamMessage.class).ifPresent(removeBeaconBeamMessage -> this.ORCIHIRRIHRCRHOOCIORIIIIIICCHI.remove(removeBeaconBeamMessage.getId()));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetBeaconBeamsMessage.class).ifPresent(resetBeaconBeamsMessage -> this.RIICIOCOIHRHHORIICRRHROOOIIOCH());
    }

    private void RIICIOCOIHRHHORIICRRHROOOIIOCH() {
        this.ORCIHIRRIHRCRHOOCIORIIIIIICCHI.clear();
    }

    @Generated
    public Map<String, Beam> CHOIHHROHOCRHRCCIIORCCCIIIOROH() {
        return this.ORCIHIRRIHRCRHOOCIORIIIIIICCHI;
    }
}

