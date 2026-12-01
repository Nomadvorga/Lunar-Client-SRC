/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import recovery.hudwidget.base.v11retry.types.T6;
import recovery.hudwidget.base.v11retry.types.T10;
import recovery.hudwidget.base.v11retry.types.T12;
import recovery.hudwidget.base.v11retry.types.T16;
import java.util.function.Supplier;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<HRIIORRRCCIIHRRIOHOHHIHROCIOHI>
implements recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float> IOHCROCIOHOOCIHIHRIIOCCCHIHCCO = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float>(Float.valueOf(0.0f), false, true);
    private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float> RIIIIHRIOCRHRCHOCRRIIOICROHCOH = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float>(Float.valueOf(0.0f), false, true);
    private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float> IHRROIRHORORORIRHRCCHCHCIROHOH = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float>(Float.valueOf(0.0f), false, true);
    private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float> COHIIRORCIHCHHICICCHOOIRIIIIRO = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Float>(Float.valueOf(0.0f), false, true);

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        super(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI RROCCHHCCCHHOOHOIIHHHRRICIROHO(float f) {
        this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        this.RIIIIHRIOCRHRCHOCRRIIOICROHCOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        this.IHRROIRHORORORIRHRCCHCHCIROHOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        this.COHIIRORCIHCHHICICCHOOIRIIIIRO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(Supplier<Float> supplier) {
        this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        this.RIIIIHRIOCRHRCHOCRRIIOICROHCOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        this.IHRROIRHORORORIRHRCCHCHCIROHOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        this.COHIIRORCIHCHHICICCHOOIRIIIIRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CCHCCRIHHCROOCROOIHHOOORCOOHIO(float f) {
        this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI RCORHCHCCORHIOICHIHCOOHHHOOHHH(Supplier<Float> supplier) {
        this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI HCRCOOIIRICOIRIOORHHHHIICHIRCC(float f) {
        this.RIIIIHRIOCRHRCHOCRRIIOICROHCOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI HRHHIHCRCCIORIOOIIHROOIIRHIOHH(Supplier<Float> supplier) {
        this.RIIIIHRIOCRHRCHOCRRIIOICROHCOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(float f) {
        this.IHRROIRHORORORIRHRCCHCHCIROHOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI ORRHOCCIOCCOHRHRRCRHRCROROCIOI(Supplier<Float> supplier) {
        this.IHRROIRHORORORIRHRCCHCHCIROHOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CROHOCIHCIORCIRRCHOHHRORIOHRHH(float f) {
        this.COHIIRORCIHCHHICICCHOOIRIIIIRO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(Float.valueOf(f));
        return this;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CORCRIRHROCICICHRHCIRCIHRHCIIO(Supplier<Float> supplier) {
        this.COHIIRORCIHCHHICICCHOOIRIIIIRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(supplier);
        return this;
    }

    public float ICOHOCOOHCRHHIOHIRCCOCRHRHHCCH() {
        return this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.get().floatValue() + this.RIIIIHRIOCRHRCHOCRRIIOICROHCOH.get().floatValue();
    }

    @Override
    public float getWidth() {
        return this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.get().floatValue() + super.getWidth() + this.RIIIIHRIOCRHRCHOCRRIIOICROHCOH.get().floatValue();
    }

    @Override
    public float getHeight() {
        return this.IHRROIRHORORORIRHRCCHCHCIROHOH.get().floatValue() + super.getHeight() + this.COHIIRORCIHCHHICICCHOOIRIIIIRO.get().floatValue();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(f + this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.get().floatValue(), f2 + this.IHRROIRHORORORIRHRCCHCHCIROHOH.get().floatValue(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    @Override
    public void clearCache() {
        this.IOHCROCIOHOOCIHIHRIIOCCCHIHCCO.clearCache();
        this.RIIIIHRIOCRHRCHOCRRIIOICROHCOH.clearCache();
        this.IHRROIRHORORORIRHRCCHCHCIROHOH.clearCache();
        this.COHIIRORCIHCHHICICCHOOIRIIIIRO.clearCache();
        super.clearCache();
    }

    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Supplier supplier) {
        return this.CORCRIRHROCICICHRHCIRCIHRHCIIO(supplier);
    }

    @Override
    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCHOIHIRCROIOHHRHIOIOIOORRRIRC(float f) {
        return this.CROHOCIHCIORCIRRCHOHHRORIOHRHH(f);
    }

    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHICCRROROHOORIOHHOIHIHHIRCOHC(Supplier supplier) {
        return this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(supplier);
    }

    @Override
    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRIIHIRHRCOROIRHHIRRIROHCOCRRH(float f) {
        return this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(f);
    }

    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRHICHRIRRRCORIIIOICHIOIROCCRO(Supplier supplier) {
        return this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(supplier);
    }

    @Override
    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CROHIIIHCIROOIIIRHORHOIIHOICHO(float f) {
        return this.HCRCOOIIRICOIRIOORHHHHIICHIRCC(f);
    }

    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Supplier supplier) {
        return this.RCORHCHCCORHIOICHIHCOOHHHOOHHH(supplier);
    }

    @Override
    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(float f) {
        return this.CCHCCRIHHCROOCROOIHHOOORCOOHIO(f);
    }

    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOOIOHCCCRHHIIRHHIORRIOIRORICO(Supplier supplier) {
        return this.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(supplier);
    }

    @Override
    public /* synthetic */ recovery.hudwidget.base.v11retry.packages.recovery.hudwidget.base.v11retry.types.T10.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRIRRICCOHORHCCCIIOHOOCOIIROHI(float f) {
        return this.RROCCHHCCCHHOOHOIIHHHRRICIROHO(f);
    }
}

