/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.Collection;
import java.util.Optional;
import net.kyori.adventure.text.Component;

public interface RRHICHRIRRRCORIIIOICHIOIROCCRO
extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public Optional<RRHICHRIRRRCORIIIOICHIOIROCCRO> bridge$getLastAttacker();

    public int bridge$getLastAttackerTime();

    @Override
    public int bridge$getHurtTime();

    public int bridge$getCurrentHurtTime();

    public int bridge$getMaxHurtTime();

    public boolean bridge$wasJustHurt();

    public boolean bridge$isPotionActive(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getActivePotionEffect(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public Collection<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> bridge$getActivePotionEffects();

    public int bridge$getArmSwingAnimationEnd();

    public float bridge$getPreviousRotationYawOffset();

    public void bridge$setBodyYRot(float var1);

    public float bridge$getRotationYawHead();

    public void bridge$setRotationYawHead(float var1);

    public float bridge$getPrevRotationYawHead();

    public void bridge$setPrevRotationYawHead(float var1);

    public float bridge$getPrevRenderYawOffset();

    public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getEquipmentInSlot(COOCOOOHIOOOOCHRIRIRORHOHIOCHR var1);

    @Override
    default public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getHeadItem() {
        return this.bridge$getEquipmentInSlot(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.HEAD);
    }

    public float bridge$getHealth();

    default public float bridge$getUnboundedHealth() {
        return this.bridge$getHealth();
    }

    default public void bridge$setUnboundedHealth(float f) {
    }

    public float bridge$getMoveForward();

    public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getHeldItem();

    @Deprecated
    public String bridge$getDisplayName();

    public Component bridge$getDisplayNameComponent();

    public Component bridge$getDisplayNameComponentWithHover();

    default public boolean bridge$isSwimming() {
        return false;
    }

    default public boolean bridge$isElytraFlying() {
        return false;
    }

    public long bridge$getLastAttackedMillis();

    public long bridge$getLastHurtMillis();

    public long bridge$getLastDamagedMillis();

    public float bridge$getMaxHealth();

    public void bridge$calculateEntityAnimation();

    @Override
    default public float bridge$getScale() {
        return 1.0f;
    }

    @Override
    default public boolean bridge$hasRedOverlay() {
        return this.bridge$getHurtTime() > 0 || this.bridge$getDeathTime() > 0.0f;
    }

    public boolean bridge$canShieldBeAttacked(double var1, double var3, double var5);

    @Override
    default public Component bridge$getCustomName() {
        return this.bridge$getDisplayNameComponent();
    }

    public boolean bridge$isHostile();
}

