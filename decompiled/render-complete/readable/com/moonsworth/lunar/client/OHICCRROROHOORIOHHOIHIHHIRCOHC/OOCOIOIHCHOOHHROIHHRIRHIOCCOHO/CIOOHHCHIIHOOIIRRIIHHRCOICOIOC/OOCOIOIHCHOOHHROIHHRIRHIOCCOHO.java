/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CHOIOCHHHHCCHCCCOHOIHIOOCIHICO;
    final private boolean RCIIHRHOIIIHIRIHIRCRORICRHCOOH;
    final private float CCICICOCRRRRCCOCRHCOCCIIRORIOI;
    final private float IICHCRCIICIHCHCOOHRICIROOCRHCR;
    final private float IOHRRICOHCCRCHHRRIORHCRICRHHOH;
    @Nullable
    private List<Component> RRCHOORHHOHRORIOOOCCHORHOCIICR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, boolean bl, float f, float f2, float f3) {
        super();
        this.CHOIOCHHHHCCHCCCOHOIHIOOCIHICO = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
        this.RCIIHRHOIIIHIRIHIRCRORICRHCOOH = bl;
        this.CCICICOCRRRRCCOCRHCOCCIIRORIOI = f;
        this.IICHCRCIICIHCHCOOHRICIROOCRHCR = f2;
        this.IOHRRICOHCCRCHHRRIORHCRICRHHOH = f3;
    }

    public void OHRIIIRIHORCOIOCRIOHICCHHROIHC() {
        if (this.RRCHOORHHOHRORIOOOCCHORHOCIICR == null) {
            return;
        }
        int n = (int)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RRCHOORHHOHRORIOOOCCHORHOCIICR, this.CCICICOCRRRRCCOCRHCOCCIIRORIOI * this.IOHRRICOHCCRCHHRRIORHCRICRHHOH);
        int n2 = (int)this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.RRCHOORHHOHRORIOOOCCHORHOCIICR, this.IICHCRCIICIHCHCOOHRICIROOCRHCR * this.IOHRRICOHCCRCHHRRIORHCRICRHHOH);
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CHOIOCHHHHCCHCCCOHOIHIOOCIHICO, this.RRCHOORHHOHRORIOOOCCHORHOCIICR, n, n2);
    }

    private double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<Component> list, float f) {
        float f2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR().getScaledWidth();
        float f3 = this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(list);
        if (f + f3 + 3.0f + 12.0f > f2) {
            f -= f3 + 24.0f;
        }
        if (f - 3.0f + 12.0f < 0.0f) {
            f = -9.0f;
        }
        return f;
    }

    private double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(List<Component> list, float f) {
        float f2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR().getScaledHeight();
        float f3 = this.CORCRIRHROCICICHRHCIRCIHRHCIIO(list);
        if (f + f3 + 3.0f - 12.0f > f2) {
            f = f2 - f3 - 3.0f + 12.0f;
        }
        if (f - 3.0f - 12.0f < 0.0f) {
            f = 15.0f;
        }
        return f;
    }

    private float ORRHOCCIOCCOHRHRRCRHRCROROCIOI(List<Component> list) {
        return (float)list.stream().mapToDouble(component -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO().bridge$getStringWidth((Component)component)).max().orElse(0.0);
    }

    private float CORCRIRHROCICICHRHCIRCIHRHCIIO(List<Component> list) {
        float f = 8.0f;
        if (list.size() > 1) {
            f += (float)(2 + (list.size() - 1) * 10);
        }
        return f;
    }

    @Generated
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CICHHCROOHICIRRRCIROOICOIRHORI() {
        return this.CHOIOCHHHHCCHCCCOHOIHIOOCIHICO;
    }

    @Generated
    public boolean RICIIICIROIRCCIHROICCHCIICICOI() {
        return this.RCIIHRHOIIIHIRIHIRCRORICRHCOOH;
    }

    @Generated
    public float HRHIRCHRHORRHICOICRIHIICIOOICO() {
        return this.CCICICOCRRRRCCOCRHCOCCIIRORIOI;
    }

    @Generated
    public float HRCOHRORHOOROIRHIRCHOOHHHRCHRO() {
        return this.IICHCRCIICIHCHCOOHRICIROOCRHCR;
    }

    @Generated
    public float getScale() {
        return this.IOHRRICOHCCRCHHRRIORHCRICRHHOH;
    }

    @Generated
    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(@Nullable List<Component> list) {
        this.RRCHOORHHOHRORIOOOCCHORHOCIICR = list;
    }
}

