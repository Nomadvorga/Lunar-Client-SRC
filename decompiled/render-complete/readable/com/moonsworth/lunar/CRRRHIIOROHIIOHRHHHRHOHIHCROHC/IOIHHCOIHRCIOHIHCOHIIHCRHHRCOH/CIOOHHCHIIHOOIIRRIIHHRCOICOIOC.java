/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public String bridge$getPlayerName();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getPlayerComponentBridge();

    public Component bridge$getPlayerComponent();

    default public Component bridge$getScoreComponent(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return Component.text(this.bridge$getScorePoints()).color(NamedTextColor.RED);
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getScoreComponentBridge(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    public int bridge$getScorePoints();

    public void bridge$setScorePoints(int var1);
}

