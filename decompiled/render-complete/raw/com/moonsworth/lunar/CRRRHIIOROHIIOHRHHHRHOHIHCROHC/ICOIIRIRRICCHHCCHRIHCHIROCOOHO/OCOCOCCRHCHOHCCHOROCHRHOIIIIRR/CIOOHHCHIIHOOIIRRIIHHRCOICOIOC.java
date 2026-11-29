/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, int n2, boolean bl) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2, bl);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n, int n2, boolean bl) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n, n2, bl);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, int n2, COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR, boolean bl) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2, cOOCOOOHIOOOOCHRIRIRORHOHIOCHR, bl);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROHRORIOICHORHHHCRCIIRRHCCCOIR(int n, int n2) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(n, n2);
    }

    public int bridge$framebufferWidth();

    public int bridge$framebufferHeight();

    public int bridge$framebufferTextureWidth();

    public int bridge$framebufferTextureHeight();

    public int bridge$getFramebufferTexture();

    public void bridge$unbindFrameBuffer();

    public void bridge$frameBufferRender(int var1, int var2);

    default public void bridge$frameBufferRender(int n, int n2, boolean bl) {
        this.bridge$frameBufferRender(n, n2);
    }

    public void bridge$createBindFramebuffer(int var1, int var2);

    public void bridge$framebufferClear();

    default public void bridge$framebufferClear(boolean bl) {
        this.bridge$framebufferClear();
    }

    public void bridge$delete();

    public void bridge$setClearColor(float var1, float var2, float var3, float var4);

    public void bridge$blitToScreen(int var1, int var2, int var3, int var4, boolean var5);

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH bridge$getColorTexture(boolean var1);

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR bridge$getDepthTexture();

    public void bridge$present();
}

