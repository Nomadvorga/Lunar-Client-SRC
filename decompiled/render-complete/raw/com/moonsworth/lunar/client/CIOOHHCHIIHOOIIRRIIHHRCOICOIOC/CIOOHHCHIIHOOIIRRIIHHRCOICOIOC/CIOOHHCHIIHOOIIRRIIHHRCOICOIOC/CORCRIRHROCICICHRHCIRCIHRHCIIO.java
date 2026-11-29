/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.vignette.Vignette;
import com.lunarclient.apollo.module.vignette.VignetteModule;
import com.lunarclient.apollo.vignette.v1.DisplayVignetteMessage;
import com.lunarclient.apollo.vignette.v1.ResetVignetteMessage;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Set;
import lombok.Generated;

public class CORCRIRHROCICICHRHCIRCIHRHCIIO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private Vignette HICRCIHORCCCHRIRRRHICCCRHHOORR;
    private HHHIHHHCCHIORIOORIHOICHOORCOOR IRRCOROOROOHCCIRRICCRHRHOCROCO;
    private boolean CIIRHHRCCORIIIHRORCRRCHRRRRIOO;

    public CORCRIRHROCICICHRHCIRCIHRHCIIO() {
        super(VignetteModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(DisplayVignetteMessage.class, ResetVignetteMessage.class);
    }

    @Override
    protected void onEnable() {
        this.CIOHOIRRORRHOOHCORRIOIHROOIRIR();
    }

    @Override
    protected void onDisable() {
        this.CIOHOIRRORRHOOHCORRIOIHROOIRIR();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayVignetteMessage.class).ifPresent(displayVignetteMessage -> {
            this.CIIRHHRCCORIIIHRORCRRCHRRRRIOO = false;
            this.HICRCIHORCCCHRIRRRHICCCRHHOORR = Vignette.builder().resourceLocation(displayVignetteMessage.getResourceLocation()).opacity(displayVignetteMessage.getOpacity()).build();
            this.IRRCOROOROOHCCIRRICCRHRHOCROCO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(this.HICRCIHORCCCHRIRRRHICCCRHHOORR.getResourceLocation());
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetVignetteMessage.class).ifPresent(resetVignetteMessage -> this.CIOHOIRRORRHOOHCORRIOIHROOIRIR());
    }

    public void CIOHOIRRORRHOOHCORRIOIHROOIRIR() {
        this.CIIRHHRCCORIIIHRORCRRCHRRRRIOO = false;
        this.HICRCIHORCCCHRIRRRHICCCRHHOORR = null;
        this.IRRCOROOROOHCCIRRICCRHRHOCROCO = null;
    }

    @Generated
    public Vignette IOOORRIIOHCOIHCCRIRHRCHORRIOCI() {
        return this.HICRCIHORCCCHRIRRRHICCCRHHOORR;
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR CRCIRIRHORICICICIIOCIHHIRRHRIO() {
        return this.IRRCOROOROOHCCIRRICCRHRHOCROCO;
    }

    @Generated
    public boolean CHROIOIIOOHCHRHCIICROOIRRHROHR() {
        return this.CIIRHHRCCORIIIHRORCRRCHRRRRIOO;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vignette vignette) {
        this.HICRCIHORCCCHRIRRRHICCCRHHOORR = vignette;
    }

    @Generated
    public void COCICIOHOOIIHHHIRCHORHIIHOHRIR(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        this.IRRCOROOROOHCCIRRICCRHRHOCROCO = hHHIHHHCCHIORIOORIHOICHOORCOOR;
    }

    @Generated
    public void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(boolean bl) {
        this.CIIRHHRCCORIIIHRORCRRCHRRRRIOO = bl;
    }
}

