/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Random;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public double RRRHORIROIHCHCRICOICIICICCRCOI();

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMalus();
    }

    public float IICHCHRRHCHOHIROCOOOIRCRCRHROO();

    public float IROHRRRIOIHRRHICIRIHRCRCICRIHO();

    public boolean ORIIHCCIOCRCOCOCRCRIIOHCCRROCR();

    public boolean isInWater();

    public boolean RHCOCHCCORHHCOOHHCCIORRHIICOCH();

    default public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOIIOOCRIIHICCRIHRHHIHRHIRCCIO() {
        double d = (double)this.bridge$getWidth() / 2.0;
        double d2 = this.bridge$getPosX() - d;
        double d3 = this.bridge$getPosY();
        double d4 = this.bridge$getPosZ() - d;
        double d5 = this.bridge$getPosX() + d;
        double d6 = this.bridge$getPosY() + (double)this.bridge$getHeight();
        double d7 = this.bridge$getPosZ() + d;
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(d2, d3, d4, d5, d6, d7);
    }

    public double bridge$getPosX();

    public double bridge$getPosY();

    public double bridge$getPosZ();

    @Nullable
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC IHHHOHOIIHOIHCROHRHOORIHICIROR();

    public float bridge$getWidth();

    public float bridge$getHeight();

    public Random HCORIROHIRHOIRRHRCHHHROHROOHIC();

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Vector3d var1);
}

