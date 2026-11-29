/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    default public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$outputSlot() {
        return null;
    }

    public String bridge$repairedItemName();

    default public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$inputSlots() {
        return null;
    }

    public void bridge$setMaximumCost(int var1);

    public void bridge$setMaterialCost(int var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$player();

    public int bridge$getMaximumCost();

    public void bridge$detectAndSendChanges();
}

