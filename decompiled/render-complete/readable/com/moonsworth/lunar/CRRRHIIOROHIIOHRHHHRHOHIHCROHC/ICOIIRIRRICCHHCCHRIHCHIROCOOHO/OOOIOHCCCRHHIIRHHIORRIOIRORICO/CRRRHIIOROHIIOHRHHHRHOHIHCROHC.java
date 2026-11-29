/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.Optional;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getSendQueue();

    default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, float f, float f2) {
        this.bridge$getWorld().bridge$playSound(this.bridge$getPosX(), this.bridge$getPosY(), this.bridge$getPosZ(), string, f, f2, false);
    }

    default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, double d, double d2, double d3, float f, float f2) {
        this.bridge$getWorld().bridge$playSound(d, d2, d3, string, f, f2, false);
    }

    public Optional<String> bridge$getClientBrand();

    public void bridge$sendChatMessage(String var1);

    public void bridge$sendCommand(String var1);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getMovementInput();

    public void bridge$onCriticalHit(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);

    public void bridge$setMovementInput(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    @Override
    public boolean bridge$isSprinting();

    public void bridge$setSprinting(boolean var1);

    public boolean bridge$isRidingHorse();

    public void bridge$sendRidingJumpPacket();

    public int bridge$getSprintToggleTimer();

    public void bridge$setSprintToggleTimer(int var1);

    public void bridge$pushOutOfBlocks(double var1, double var3, double var5);

    public void bridge$sendPlayerAbilities();

    public void bridge$setHorseJumpPowerCounter(int var1);

    public int bridge$getHorseJumpPowerCounter();

    public void bridge$setHorseJumpPower(float var1);

    public float bridge$getHorseJumpPower();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getOpenContainer();

    default public float bridge$getYSize() {
        return 0.0f;
    }

    default public void bridge$setYSize(float f) {
    }

    default public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRICRRRRCICCOHOOOCCHOOROIHCRCH() {
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = this.bridge$getWorld();
        Vector3i vector3i = new Vector3i(this.bridge$getBlockX(), this.bridge$getBlockY(), this.bridge$getBlockZ());
        return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$getChunkFromBlockCoords((Vector3ic)vector3i).bridge$getBiome(vector3i, hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$getWorldChunkManager());
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORHCHCCORHIOICHIHCOOHHHOOHHH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getStatsCounter();

    public int bridge$getSwingProgress();

    public boolean bridge$isSwingInProgress();

    public int bridge$getSwingingArm();

    public void bridge$swingHand(int var1);

    public void bridge$swingHandVisually(int var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=5)
    public void bridge$setAttackStrengthTicker(int var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=5)
    public int bridge$getAttackStrengthTicker();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=35)
    public void bridge$setItemSwapTicker(int var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=35)
    public int bridge$getItemSwapTicker();

    public int bridge$getUsedItemHand();

    public void bridge$startUsingItem(int var1);

    public void bridge$stopUsingItem();

    public void bridge$drop(boolean var1);

    public boolean bridge$hasHealth();

    public int bridge$getExperienceLevel();

    public boolean bridge$canSeeName(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    public void bridge$closeScreen();

    public float bridge$getCurrentMood();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public boolean bridge$canEnterStandingPose();
}

