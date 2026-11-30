/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;

import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public boolean hasDynamicFov();

    public boolean hasSmoothBiomes();

    public boolean hasCustomColors();

    public boolean hasCustomSky();

    public boolean hasCustomFonts();

    public boolean hasCustomItems();

    public boolean hasShowCapes();

    public boolean hasConnectedTextures();

    public boolean hasNaturalTextures();

    public boolean hasConnectedTexturesFancy();

    public boolean hasFastRender();

    public boolean hasTranslucentBlocksFancy();

    public boolean hasShaders();

    public boolean hasAntiAliasing();

    public int getAntialiasingLevel();

    public void setFastRender(boolean var1);

    public void setAntialiasingLevel(int var1);

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public void setRenderRegions(boolean var1);

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean getRenderRegions();

    public boolean isZooming();

    public void setZooming(boolean var1);

    public boolean isWeatherEnabled();

    public void updateFramebufferSize();

    public void updateLevelRenderer();

    public boolean isFogOff();
}

