/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.Optional;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOOIOHCCCRHHIIRHHIORRIOIRORICO,
RRHICHRIRRRCORIIIOICHIOIROCCRO {
    @Nullable
    public HHHIHHHCCHIORIOORIHOICHOORCOOR bridge$getServerSkinTexture();

    public GameProfile bridge$getGameProfile();

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getPlayerCapabilities();

    public void bridge$addChatMessage(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    default public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Component component) {
        this.bridge$addChatMessage(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge(component));
    }

    public boolean bridge$isBlocking();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getInventory();

    public void bridge$openInventory();

    public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getCurrentEquippedItem();

    public int bridge$getCurrentEquippedItemIndex();

    public void bridge$setCurrentEquippedItemIndex(int var1);

    public boolean bridge$isSprinting();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getFoodStats();

    public void bridge$preparePlayerToSpawn();

    @Override
    default public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getHeadItem() {
        return this.bridge$getArmor(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.HEAD);
    }

    @Override
    default public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getChestItem() {
        return (RHRIIIOICIOOICOHOIHHIIRORHORIR)this.bridge$getArmor(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CHEST);
    }

    @Override
    default public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getLegsItem() {
        return (RHRIIIOICIOOICOHOIHHIIRORHORIR)this.bridge$getArmor(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.LEGS);
    }

    @Override
    default public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getFeetItem() {
        return (RHRIIIOICIOOICOHOIHHIIRORHORIR)this.bridge$getArmor(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.FEET);
    }

    default public boolean bridge$isModelPartShown(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        return true;
    }

    @Override
    default public boolean bridge$showHat() {
        return this.bridge$isModelPartShown(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCOICHROCRHRICRIIHRRHRIOOOIRO().CHOCHCRIRRCCRHCIHOHRHORORCCICC());
    }

    @Override
    default public boolean bridge$showJacket() {
        return this.bridge$isModelPartShown(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCOICHROCRHRICRIIHRRHRIOOOIRO().CIRCIROCRIIRIHCHHCICHCIIIOCROH());
    }

    @Override
    default public boolean bridge$showLeftPants() {
        return this.bridge$isModelPartShown(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCOICHROCRHRICRIIHRRHRIOOOIRO().ICCCORRICRROOCOIOOOHHROROORROR());
    }

    @Override
    default public boolean bridge$showRightPants() {
        return this.bridge$isModelPartShown(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCOICHROCRHRICRIIHRRHRIOOOIRO().ROHRRROHHICRHHICOHOCHIRHCRHHIR());
    }

    @Override
    default public boolean bridge$showLeftSleeve() {
        return this.bridge$isModelPartShown(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCOICHROCRHRICRIIHRRHRIOOOIRO().COCHOIOHROHIRCRHOIIOCRHCIOIRIC());
    }

    @Override
    default public boolean bridge$showRightSleeve() {
        return this.bridge$isModelPartShown(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCOICHROCRHRICRIIHRRHRIOOOIRO().CRCORHRRHIRRRRRHIHOORHOIHCRIHC());
    }

    @Override
    default public boolean bridge$showCape() {
        return this.bridge$isModelPartShown(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCOICHROCRHRICRIIHRRHRIOOOIRO().HOIORRRIRICOCOOCOCICCCCOIHCROI());
    }

    public int bridge$getItemInUseCount();

    public int bridge$getTicksUsingItem();

    public float bridge$getBedOrientationInDegrees();

    public void bridge$setFlyToggleTimer(int var1);

    public double bridge$getMovementSpeedAttribute();

    public double bridge$getAttackDamageAttribute();

    public Optional<RHRIIIOICIOOICOHOIHHIIRORHORIR> bridge$getItemInUse();

    public int bridge$getItemInUseDuration();

    public boolean bridge$canEat(boolean var1);

    public boolean bridge$isFlying();

    public boolean bridge$isJumping();

    public double bridge$blockInteractionRange();

    public double bridge$entityInteractionRange();

    @Override
    default public OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getPlayerType() {
        if (this.bridge$isDummyMannequin()) {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DUMMY_MANNEQUIN;
        }
        if (this.bridge$isDummySelf()) {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DUMMY_SELF;
        }
        if (this.bridge$isSelf()) {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SELF;
        }
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OTHER;
    }

    public void bridge$setUseItem(RHRIIIOICIOOICOHOIHHIIRORHORIR var1);

    public void bridge$setUseItemRemaining(int var1);

    @Override
    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=5)
    public boolean bridge$isMainHandSwapped();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=28)
    default public void bridge$setClientLoaded(boolean bl) {
    }
}

