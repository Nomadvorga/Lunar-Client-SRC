/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public void translate(double var1, double var3, double var5);

    public void scale(float var1, float var2, float var3);

    default public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(float f, float f2, float f3, float f4) {
        this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((float)Math.toDegrees(f), (float)Math.toDegrees(f2), (float)Math.toDegrees(f3), (float)Math.toDegrees(f4));
    }

    default public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(float f, float f2, float f3) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((float)Math.toDegrees(f), (float)Math.toDegrees(f2), (float)Math.toDegrees(f3));
    }

    default public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(float f, float f2, float f3, float f4) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(f * f2, f * f3, f * f4);
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float var1, float var2, float var3);
}

