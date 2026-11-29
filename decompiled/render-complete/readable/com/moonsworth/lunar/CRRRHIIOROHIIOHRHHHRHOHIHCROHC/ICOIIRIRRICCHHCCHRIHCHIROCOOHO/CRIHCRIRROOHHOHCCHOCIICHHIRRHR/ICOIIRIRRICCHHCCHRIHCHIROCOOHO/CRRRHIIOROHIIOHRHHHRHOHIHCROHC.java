/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import org.jetbrains.annotations.ApiStatus;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public void bridge$loadPostEffectShader(HHHIHHHCCHIORIOORIHOICHOORCOOR var1, HHHIHHHCCHIORIOORIHOICHOORCOOR var2, HHHIHHHCCHIORIOORIHOICHOORCOOR var3);

    public boolean bridge$isShaderActive();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getShaderGroup();

    public void bridge$stopUseShader();

    public void bridge$enableLightmap();

    public void bridge$disableLightmap();

    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI bridge$getMapItemRenderer();

    default public void bridge$resize(int n, int n2) {
    }

    default public int bridge$getRenderTargetsWidth() {
        return 0;
    }

    default public int bridge$getRenderTargetsHeight() {
        return 0;
    }

    @ApiStatus.Internal
    default public void bridge$setRenderTargetsWidth(int n) {
    }

    @ApiStatus.Internal
    default public void bridge$setRenderTargetsHeight(int n) {
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=7)
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getCamera();

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=26)
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getMapTextureManager();
}

