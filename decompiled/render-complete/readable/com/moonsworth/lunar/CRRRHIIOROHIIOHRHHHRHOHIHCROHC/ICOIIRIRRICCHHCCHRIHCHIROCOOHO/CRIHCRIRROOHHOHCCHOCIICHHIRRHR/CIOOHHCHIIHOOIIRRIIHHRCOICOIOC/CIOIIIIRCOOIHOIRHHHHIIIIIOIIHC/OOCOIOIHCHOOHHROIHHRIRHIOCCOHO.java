/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    default public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int n) {
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(f2, f3, f4, f);
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(float var1, float var2, float var3, float var4);

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double var1, double var3, double var5, double var7, double var9, double var11);

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, float var15, float var16);

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, float var15, float var16, float var17, float var18, float var19, float var20);

    public void end();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(double var1, double var3, double var5);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, double var2, double var4, double var6);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(float var1, float var2, float var3, float var4);

    default public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OCOIRIOIHHHOOIRICRIOCRORIIOROI(int n) {
        return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF, n >> 24 & 0xFF);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(float var1, float var2, float var3);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, float var2, float var3, float var4);

    public void endVertex();
}

