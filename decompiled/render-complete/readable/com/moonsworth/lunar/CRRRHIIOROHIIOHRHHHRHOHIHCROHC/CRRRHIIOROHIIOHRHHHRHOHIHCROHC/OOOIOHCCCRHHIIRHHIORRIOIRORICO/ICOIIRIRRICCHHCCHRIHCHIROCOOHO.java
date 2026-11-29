/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 *  org.joml.Matrix3x2fStack
 *  org.joml.Quaternionf
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import lombok.Generated;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;

public interface ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public void bridge$translate(double var1, double var3, double var5);

    public void bridge$scale(float var1, float var2, float var3);

    public void bridge$rotateDegrees(float var1, float var2, float var3);

    public void bridge$rotate(float var1, float var2, float var3);

    public boolean bridge$clear();

    public void bridge$popPose();

    public void bridge$pushPose();

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$last();

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO bridge$copy();

    public void bridge$mulPose(Quaternionf var1);

    public void bridge$mulPose(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    public void bridge$loadIdentity();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=30)
    default public void bridge$bindToGuiGraphics(Matrix3x2fStack matrix3x2fStack) {
        throw new com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=30)
    default public Matrix3x2fStack bridge$unbindGuiGraphics() {
        throw new com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    default public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHROOHHRIHOHOROCRRHRCCIIHRROIR() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        final private ICOIIRIRRICCHHCCHRIHCHIROCOOHO HIICOCICHHROIIIHORRIROORRHHORC;

        @Override
        public void translate(double d, double d2, double d3) {
            this.HIICOCICHHROIIIHORRIROORRHHORC.bridge$translate(d, d2, d3);
        }

        @Override
        public void scale(float f, float f2, float f3) {
            this.HIICOCICHHROIIIHORRIROORRHHORC.bridge$scale(f, f2, f3);
        }

        @Override
        public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, float f2, float f3) {
            this.HIICOCICHHROIIIHORRIROORRHHORC.bridge$rotateDegrees(f, f2, f3);
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
            super();
            this.HIICOCICHHROIIIHORRIROORRHHORC = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        }
    }
}

