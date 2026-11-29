/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.File;
import java.util.List;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public boolean bridge$isReady();

    public int bridge$getPublishedPort();

    public void bridge$publishWorldToLan(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, boolean var2, int var3);

    public void bridge$updateLanWorld(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, boolean var2);

    public void bridge$closeLanServer(int var1);

    public void bridge$setAllowCheats(boolean var1);

    public List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> bridge$getPlayers();

    public void bridge$haltServer();

    public File bridge$getWorldDirectory();
}

