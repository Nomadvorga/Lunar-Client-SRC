/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Map;
import org.jetbrains.annotations.Contract;

public interface ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getScoreboard();

    public void bridge$disconnect();

    public int bridge$getLoadedChunkCount();

    public long bridge$getGameTime();

    public long bridge$getDayTime();

    @Override
    public boolean bridge$isRaining();

    public boolean bridge$isSnowing(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    @Override
    public boolean bridge$isThundering();

    public Iterable<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> bridge$entitiesForRendering();

    @Contract(value="_,false,false->fail")
    public int bridge$getLightLevel(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1, boolean var2, boolean var3);

    public Map<Object, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> bridge$getAllMapData();
}

