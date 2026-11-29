/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.tebex.TebexModule;
import com.lunarclient.apollo.tebex.v1.OpenTebexEmbeddedCheckoutMessage;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.ICIRHCORRIORIIHIHICIIIHIOROHRC;
import java.util.Set;

public class RCORHCHCCORHIOICHIHCOOHHHOOHHH
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public RCORHCHCCORHIOICHIHCOOHHHOOHHH() {
        super(TebexModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OpenTebexEmbeddedCheckoutMessage.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OpenTebexEmbeddedCheckoutMessage.class).ifPresent(openTebexEmbeddedCheckoutMessage -> ICIRHCORRIORIIHIHICIIIHIOROHRC.ORHCIRRHIIIOHOCOOIOIRORIOCCICR(openTebexEmbeddedCheckoutMessage.getBasketIdent(), openTebexEmbeddedCheckoutMessage.getLocale()));
    }
}

