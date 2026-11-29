/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

public interface HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public boolean bridge$isInvisibleToPlayer();

    public boolean bridge$isSleeping();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getBedOrientation();

    public float bridge$getDeathTime();

    public int bridge$getHurtTime();

    public float bridge$getBodyRot();

    default public float bridge$getScale() {
        return 1.0f;
    }

    default public float bridge$getAgeScale() {
        return 1.0f;
    }

    public void bridge$setLunarScale(float var1);

    default public float bridge$getLunarScale() {
        return 1.0f;
    }

    public boolean bridge$isBaby();

    public boolean bridge$isInWater();

    public boolean bridge$isInLava();

    default public boolean bridge$isAutoSpinAttack() {
        return false;
    }

    public boolean bridge$isGlowing();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=27)
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getHeadItem();

    public boolean bridge$hasRedOverlay();

    default public void bridge$extractRenderStates$LivingEntity(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
    }
}

