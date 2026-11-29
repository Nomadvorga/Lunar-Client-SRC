/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 */
package com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.function.Consumer;
import lombok.Generated;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
extends com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COCIOCRRHIIRIROIHICIROOIIHCHIR
implements COCIOCRRHIIRIROIHICIROOIIHCHIR {
    private final Matrix4fStack OICRCOROORIRCIIROCOOCHORICHCCR = new Matrix4fStack(10);

    @Override
    protected com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IRHOCRRHHHCHHHIOOHCRIIHHIIOIIH() {
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO();
    }

    @Override
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Consumer<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COCIOCRRHIIRIROIHICIROOIIHCHIR> consumer) {
        throw new RuntimeException("Unable to use recordDisplayList on RenderContextLegacyTransform");
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
    }

    @Override
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
    }

    @Override
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        throw new RuntimeException("Unable to use createTessellationBuilder on RenderContextLegacyTransform");
    }

    @Override
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, boolean bl) {
        throw new RuntimeException("Unable to use createLineTessellationBuilder on RenderContextLegacyTransform");
    }

    @Override
    public void translate(double d, double d2, double d3) {
        this.OICRCOROORIRCIIROCOOCHORICHCCR.translate((float)d, (float)d2, (float)d3);
    }

    @Override
    public void scale(float f, float f2, float f3) {
        this.OICRCOROORIRCIIROCOOCHORICHCCR.scale(f, f2, f3);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Quaternionf quaternionf) {
        this.OICRCOROORIRCIIROCOOCHORICHCCR.rotate((Quaternionfc)quaternionf);
    }

    @Override
    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(float f, float f2, float f3, float f4) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(f2 * f, f3 * f, f4 * f);
    }

    @Override
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, float f2, float f3) {
        this.OICRCOROORIRCIIROCOOCHORICHCCR.rotateXYZ((float)Math.toRadians(f), (float)Math.toRadians(f2), (float)Math.toRadians(f3));
    }

    @Override
    public void pop() {
        this.OICRCOROORIRCIIROCOOCHORICHCCR.popMatrix();
    }

    @Override
    public void push() {
        this.OICRCOROORIRCIIROCOOCHORICHCCR.pushMatrix();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(float f, float f2, float f3, float f4) {
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2) {
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int n3, int n4) {
    }

    @Override
    public void OHOIHCOCRIRRRRCHIOCCRROCCROOOC() {
    }

    @Override
    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(float f, float f2, float f3, float f4) {
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, IntBuffer intBuffer, FloatBuffer floatBuffer3) {
    }

    @Override
    public void CROICRIRIOIHIHOORRCIRCIRORORCH() {
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(double d, double d2, double d3, double d4, double d5, double d6) {
    }

    @Override
    public void ROIRHRCROROCCCIIIHOIIROHOOIRRR() {
    }

    @Override
    public Matrix4f RCRCIOICCHHRHRRIHHIHIHRCORHCCR() {
        return this.OICRCOROORIRCIIROCOOCHORICHCCR;
    }

    @Generated
    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }
}

