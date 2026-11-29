/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Optional;

public interface OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public boolean bridge$isItemPotion();

    public boolean bridge$isItemSkull();

    public boolean bridge$isItemBeacon();

    public boolean bridge$hasEffect(RHRIIIOICIOOICOHOIHHIIRORHORIR var1);

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=27)
    public Integer bridge$getColorFromItemStack(RHRIIIOICIOOICOHOIHHIIRORHORIR var1, int var2);

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    default public boolean bridge$shouldRotateAroundWhenRendering() {
        return false;
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=0)
    default public boolean IICIHCHIOCHROIIIHROIIRRCHRRORC() {
        return false;
    }

    public boolean bridge$isItemBlock();

    public String bridge$getRegistryName();

    public boolean bridge$isRepairable(RHRIIIOICIOOICOHOIHHIIRORHORIR var1, RHRIIIOICIOOICOHOIHHIIRORHORIR var2);

    public Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> bridge$getBlockFromItem();

    public boolean bridge$isItemArrow();

    public boolean bridge$isBundle();

    public boolean bridge$isAxe();

    public boolean bridge$isArmor();

    public boolean bridge$isItemAir();

    public boolean bridge$isItemSign();

    public boolean bridge$isItemRod();

    public boolean bridge$isItemCarrotOnStick();

    public boolean bridge$isItemCarpet();

    public boolean bridge$isItemBasicTool();

    public boolean bridge$isItemSword();

    public boolean bridge$isItemBow();

    public boolean bridge$isItemDoor();

    public boolean bridge$isItemTrapdoor();

    public boolean bridge$isItemAnvil();

    public boolean bridge$isItemFence();

    public boolean bridge$isItemBed();

    public boolean bridge$isItemBlazeRod();

    public boolean bridge$isItemStick();

    public boolean bridge$isItemBone();
}

