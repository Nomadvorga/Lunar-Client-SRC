/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import org.jetbrains.annotations.Nullable;

public interface ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public int bridge$getMaximumRenderCount();

    public int bridge$getUnculledRenderCount();

    public int bridge$getRenderedEntityCount();

    public int bridge$getRenderedPlayersCount();

    public void bridge$setNeedsFullRenderChunkUpdate(boolean var1);

    public void bridge$reloadChunks();

    public boolean bridge$isVisible(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=0)
    default public void bridge$makeEntityOutlineShader() {
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=0)
    default public void bridge$renderEntityOutlineFramebuffer() {
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=0)
    default public void bridge$bindEntityOutlineFbs(int n, int n2) {
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    @Nullable
    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$entityTarget() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }
}

