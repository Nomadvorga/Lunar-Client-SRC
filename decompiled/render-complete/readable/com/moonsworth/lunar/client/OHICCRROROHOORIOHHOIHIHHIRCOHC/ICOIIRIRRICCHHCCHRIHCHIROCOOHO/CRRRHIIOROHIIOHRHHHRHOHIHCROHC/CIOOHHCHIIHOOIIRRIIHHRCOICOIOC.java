/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import lombok.Generated;
import net.kyori.adventure.text.Component;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private String HHCOIICRORRCOICROOCCHOIRHCOOHI;
    private Component[] OICHOIOCIIHHIORHIHIOHICIOHRIHO;
    final private double HIOIOCIICIOHHIIHOCOICCORRIRHRC;
    final private double OORIIICCCIRIROCRCHIORCIRIROICR;
    final private double HHOHORCHIHOHIHCHCICORIIRCIIIIO;
    final private boolean RCHCOCCHICCCCCHIOHOCOIRRRIICHO;
    final private boolean HCCIIHROIIHHROICHIRCRIOHCICIII;
    final private boolean RRORIIOHHRORIOCRIOHROHRCHHHIHI;
    final private boolean HCCRCIHRICHHCRRHHIIIICOHOIOCCO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Component[] componentArray, double d, double d2, double d3, boolean bl) {
        this(string, componentArray, d, d2, d3, true, false, bl);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Component[] componentArray, double d, double d2, double d3, boolean bl, boolean bl2, boolean bl3) {
        this(string, componentArray, d, d2, d3, true, false, true, bl3);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Component[] componentArray, double d, double d2, double d3, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        super();
        this.HHCOIICRORRCOICROOCCHOIRHCOOHI = string;
        this.OICHOIOCIIHHIORHIHIOHICIOHRIHO = componentArray;
        this.HIOIOCIICIOHHIIHOCOICCORRIRHRC = d;
        this.OORIIICCCIRIROCRCHIORCIRIROICR = d2;
        this.HHOHORCHIHOHIHCHCICORIIRCIIIIO = d3;
        this.RCHCOCCHICCCCCHIOHOCOIRRRIICHO = bl;
        this.HCCIIHROIIHHROICHIRCRIOHCICIII = bl2;
        this.RRORIIOHHRORIOCRIOHROHRCHHHIHI = bl3;
        this.HCCRCIHRICHHCRRHHIIIICOHOIOCCO = bl4;
    }

    @Generated
    public String getId() {
        return this.HHCOIICRORRCOICROOCCHOIRHCOOHI;
    }

    @Generated
    public Component[] OIRHRICCHCOOIOCCCIIICIOOIRHICC() {
        return this.OICHOIOCIIHHIORHIHIOHICIOHRIHO;
    }

    @Generated
    public double getX() {
        return this.HIOIOCIICIOHHIIHOCOICCORRIRHRC;
    }

    @Generated
    public double getY() {
        return this.OORIIICCCIRIROCRCHIORCIRIROICR;
    }

    @Generated
    public double getZ() {
        return this.HHOHORCHIHOHIHCHCICORIIRCIIIIO;
    }

    @Generated
    public boolean isShowThroughWalls() {
        return this.RCHCOCCHICCCCCHIOHOCOIRRRIICHO;
    }

    @Generated
    public boolean OHOOCHCRROHRHCRRHOHOOCHHRHOHRC() {
        return this.HCCIIHROIIHHROICHIRCRIOHCICIII;
    }

    @Generated
    public boolean isBackground() {
        return this.RRORIIOHHRORIOCRIOHROHRCHHHIHI;
    }

    @Generated
    public boolean CHHCIHOCCIRIIOICROOCRHHCRHRHHR() {
        return this.HCCRCIHRICHHCRRHHIIIICOHOIOCCO;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Component[] componentArray) {
        this.OICHOIOCIIHHIORHIHIOHICIOHRIHO = componentArray;
    }
}

