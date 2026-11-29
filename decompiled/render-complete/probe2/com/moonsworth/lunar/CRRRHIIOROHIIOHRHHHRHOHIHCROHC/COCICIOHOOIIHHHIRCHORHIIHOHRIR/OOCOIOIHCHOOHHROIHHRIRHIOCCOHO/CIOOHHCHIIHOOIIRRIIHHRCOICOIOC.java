/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.List;
import java.util.function.Predicate;
import org.joml.Vector3i;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI bridge$getWorld();

    public List<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> bridge$getEntities(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, Predicate<? super CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> var2);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getBiome(Vector3i var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var2);

    public int bridge$getX();

    public int bridge$getZ();

    public int bridge$getHeightmapHeight(int var1, int var2);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getBlockState(int var1, int var2, int var3);

    public boolean bridge$isLoaded();

    public void bridge$setLoaded(boolean var1);

    default public int bridge$getMinSection() {
        return 0;
    }

    default public int bridge$getMaxSection() {
        return 16;
    }
}

