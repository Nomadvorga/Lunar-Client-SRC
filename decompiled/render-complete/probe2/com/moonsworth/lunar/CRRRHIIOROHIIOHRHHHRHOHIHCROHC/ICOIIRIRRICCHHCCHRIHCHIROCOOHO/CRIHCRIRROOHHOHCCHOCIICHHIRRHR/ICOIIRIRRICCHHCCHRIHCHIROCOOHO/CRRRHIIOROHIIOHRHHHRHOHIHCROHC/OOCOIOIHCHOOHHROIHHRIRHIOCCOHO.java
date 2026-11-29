/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Math
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CCHRCIIOCOOCHICHORRHRRORCHOIOH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import javax.annotation.Nullable;
import net.kyori.adventure.text.Component;
import org.joml.Math;

public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public double bridge$getPosX();

    public double bridge$getPosY();

    public double bridge$getPosZ();

    public double bridge$getMotionX();

    public double bridge$getMotionY();

    public double bridge$getMotionZ();

    public float bridge$ageInTicks();

    public float bridge$getWidth();

    public float bridge$getHeight();

    public float bridge$getEyeHeight();

    public double bridge$distanceToCameraSq();

    public boolean bridge$isInvisible();

    public boolean bridge$isVisiblyCrouching();

    public boolean bridge$isOnFire();

    public int bridge$getEntityId();

    default public int bridge$getBlockX() {
        return (int)Math.floor((double)this.bridge$getPosX());
    }

    default public int bridge$getBlockY() {
        return (int)Math.floor((double)this.bridge$getPosY());
    }

    default public int bridge$getBlockZ() {
        return (int)Math.floor((double)this.bridge$getPosZ());
    }

    default public CCHRCIIOCOOCHICHORRHRRORCHOIOH COOIRRORHICRCRORHIIOORCRRCHRHC() {
        return CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
    }

    @Nullable
    public COCRHOOHOCCIIRORRHHCRCHOHHCHCI bridge$getPassengerOffset(@Nullable CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);

    @Nullable
    public Component bridge$getCustomName();

    default public Component bridge$getDisplayNameTag() {
        return this.bridge$getCustomName();
    }

    @Nullable
    public COCRHOOHOCCIIRORRHHCRCHOHHCHCI bridge$getNameTagAttachment();

    default public void bridge$extractRenderStates(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
    }

    public void bridge$extractRenderStates$Entity(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);
}

