/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;
import net.kyori.adventure.text.Component;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIHCOCOHCHCHRHIROHOOORIROOORRH;
    private final Component HOOHCOIOHIORRRICRIIRHRHOCCCIOI;
    private Component component;
    private boolean changed;

    public COCIOCRRHIIRIROIHICIROOIIHCHIR(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Component component) {
        super();
        this.IIHCOCOHCHCHRHIROHOOORIROOORRH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.HOOHCOIOHIORRRICRIIRHRHOCCCIOI = component;
        this.component = component;
    }

    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Component component) {
        this.component = component;
        this.changed = true;
    }

    @Generated
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIRIHHRCHOORCCOHCROOHIOCCOICOO() {
        return this.IIHCOCOHCHCHRHIROHOOORIROOORRH;
    }

    @Generated
    public Component ICHCOCCIICOOOIOROHOHHRHIHRCIOO() {
        return this.HOOHCOIOHIORRRICRIIRHRHOCCCIOI;
    }

    @Generated
    public Component OORCROIHCOHOIHIRORCCRHHRIIRCCR() {
        return this.component;
    }

    @Generated
    public boolean isChanged() {
        return this.changed;
    }
}

