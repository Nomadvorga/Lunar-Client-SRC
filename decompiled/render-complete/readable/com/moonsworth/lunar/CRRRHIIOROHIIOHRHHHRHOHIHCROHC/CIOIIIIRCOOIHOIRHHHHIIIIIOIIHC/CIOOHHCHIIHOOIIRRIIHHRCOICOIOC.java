/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.List;
import javax.annotation.Nullable;
import net.kyori.adventure.text.Component;

@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/block/Block"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/world/level/block/Block"})})})
public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> bridge$getValidStates();

    public boolean bridge$isSkull();

    public boolean bridge$isFoliage();

    public boolean bridge$isFlower();

    public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getStack(HRIOHIIRHHRHHCRORHHIIIICCRRICC var1);

    public boolean bridge$isWater();

    default public boolean bridge$isBubbleColumn() {
        return false;
    }

    public boolean bridge$isAir();

    public boolean bridge$isFire();

    public boolean bridge$isPressurePlate();

    public boolean bridge$isCarpet();

    public boolean bridge$isSign();

    public boolean bridge$isSmallPot();

    public boolean bridge$isBanner();

    public boolean bridge$isHandOpenableTrapDoor();

    public boolean bridge$isFenceGate();

    public boolean bridge$isFlippedLever(int var1, int var2, int var3);

    public boolean bridge$isDepressedPlate(int var1, int var2, int var3);

    public boolean bridge$isCauldron();

    public boolean bridge$isCake();

    public boolean bridge$isAnyChest();

    public boolean bridge$isMushroom();

    public boolean bridge$isFlowerPot();

    public boolean bridge$isExcludedFromMinimap();

    public Component bridge$getName();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$clip(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, HRIOHIIRHHRHHCRORHHIIIICCRRICC var2, COCRHOOHOCCIIRORRHHCRCHOHHCHCI var3, COCRHOOHOCCIIRORRHHCRCHOHHCHCI var4);

    @Nullable
    default public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$isMultiBlock(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        return null;
    }

    @Nullable
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getAABB(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, HRIOHIIRHHRHHCRORHHIIIICCRRICC var2);

    public boolean bridge$hasCollision(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, HRIOHIIRHHRHHCRORHHIIIICCRRICC var2);

    default public int bridge$getDamageValue(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    public boolean bridge$entityCanStandOn(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, HRIOHIIRHHRHHCRORHHIIIICCRRICC var2, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var3);

    public int bridge$getPreFlatteningID();

    public String bridge$getRegistryName();

    public float bridge$getDestroySpeed();

    public boolean bridge$breaksByPickaxe();

    public boolean bridge$breaksByAxe();

    public boolean bridge$breaksByShovel();

    public boolean bridge$breaksByHoe();

    public boolean bridge$breaksByShears();

    public boolean bridge$isCubeBlock();
}

