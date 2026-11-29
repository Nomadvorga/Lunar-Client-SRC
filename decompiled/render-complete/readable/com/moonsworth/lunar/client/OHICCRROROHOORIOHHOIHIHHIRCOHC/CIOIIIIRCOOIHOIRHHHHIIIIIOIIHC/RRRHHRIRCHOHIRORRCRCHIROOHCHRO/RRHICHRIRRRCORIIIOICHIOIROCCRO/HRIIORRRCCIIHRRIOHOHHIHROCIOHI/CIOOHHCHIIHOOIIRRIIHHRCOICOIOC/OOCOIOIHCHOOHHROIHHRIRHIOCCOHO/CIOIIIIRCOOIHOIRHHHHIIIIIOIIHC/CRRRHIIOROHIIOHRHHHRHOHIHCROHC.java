/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    PARTICLES("routeRenderTypeParticles"),
    LINE("routeRenderTypeLines"),
    ARROW("routeRenderTypeArrows"),
    LINE_DASHED("routeRenderTypeDashedLines"),
    ARROW_DASHED("routeRenderTypeDashedArrows"),
    NONE("routeRenderTypeDisabled");

    final private String id;

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2) {
        this.id = string2;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    static {
    }
}

