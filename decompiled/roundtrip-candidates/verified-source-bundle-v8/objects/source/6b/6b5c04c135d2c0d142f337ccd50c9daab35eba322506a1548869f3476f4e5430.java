/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.paynow.PayNowModule;
import com.lunarclient.apollo.paynow.v1.OpenPayNowEmbeddedCheckoutMessage;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.ICIRHCORRIORIIHIHICIIIHIOROHRC;
import java.util.Set;

public class IHRRIHORRHOCOIOROOCIHROHHCOIRH
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public IHRRIHORRHOCOIOROOCIHROHHCOIRH() {
        super(PayNowModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OpenPayNowEmbeddedCheckoutMessage.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OpenPayNowEmbeddedCheckoutMessage.class).ifPresent(openPayNowEmbeddedCheckoutMessage -> ICIRHCORRIORIIHIHICIIIHIOROHRC.ORCIHICCCCOIORCICCOCOCOICHICCR(openPayNowEmbeddedCheckoutMessage.getCheckoutToken()));
    }
}

