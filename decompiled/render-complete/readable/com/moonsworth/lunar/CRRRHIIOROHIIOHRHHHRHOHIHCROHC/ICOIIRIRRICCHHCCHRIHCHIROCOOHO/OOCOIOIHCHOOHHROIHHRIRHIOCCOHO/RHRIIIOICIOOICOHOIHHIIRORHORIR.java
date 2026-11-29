/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.jetbrains.annotations.Nullable;

public interface RHRIIIOICIOOICOHOIHHIIRORHORIR
extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
    public void bridge$renderGameOverlay(float var1);

    public boolean bridge$showCrosshair();

    public CCIHRCIHIIRIRCCRORROORHRRRICCC bridge$getChatGUI();

    public void bridge$displayTitle(@Nullable Component var1, @Nullable Component var2, Title.Times var3, float var4, float var5, float var6);

    public void bridge$clearTitle();

    public float bridge$getTitleScale();

    public Title bridge$getTitle();

    public int bridge$titlesTimer();

    public void bridge$interpolateTitle();

    public int bridge$getTicks();

    public List<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> bridge$getPlayerInfoList();

    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI bridge$getTabList();

    public boolean bridge$isTabVisible();

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=36)
    default public int bridge$getLastStratumBeforeOverlay() {
        return -1;
    }
}

