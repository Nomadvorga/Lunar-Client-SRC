/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COCIOCRRHIIRIROIHICIROOIIHCHIR;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import javax.vecmath.AxisAngle4f;
import javax.vecmath.Matrix4f;
import javax.vecmath.Vector3f;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final List<Matrix4f> ROHRRHRRRRRRHRCHHCCOCRCOHIIRRC;
    private Matrix4f IIRCCHHCCIRRRCHROCCRRRCRRIRHOC;
    private final Matrix4f OHCHICHICCOHCHIOCROIRRROCIRRIR = new Matrix4f();
    private final AxisAngle4f CIHIRIIIRROHCCHORHICHICCIHIICC = new AxisAngle4f();
    private final Vector3f IHCHCRCHOIHHOHIRCOIIHHIICCCCCH = new Vector3f();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        this.ROHRRHRRRRRRHRCHHCCOCRCOHIIRRC = new ArrayList<Matrix4f>();
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC = new Matrix4f();
        this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Matrix4f matrix4f) {
        super();
        this.ROHRRHRRRRRRHRCHHCCOCRCOHIIRRC = new ArrayList<Matrix4f>();
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC = matrix4f;
    }

    public Matrix4f getMatrix() {
        return this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC;
    }

    public void OHOIHCOCRIRRRRCHIOCCRROCCROOOC() {
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC.setIdentity();
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Matrix4f matrix4f) {
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC = matrix4f;
    }

    public void RCRICHIRHOOCRHCRIORCRRRHROHCOI() {
        this.ROHRRHRRRRRRHRCHHCCOCRCOHIIRRC.add((Matrix4f)this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC.clone());
    }

    public void RCCHICCHOORICHIOCICROORIHIOIOC() {
        if (this.ROHRRHRRRRRRHRCHHCCOCRCOHIIRRC.isEmpty()) {
            this.OHOIHCOCRIRRRRCHIOCCRROCCROOOC();
        } else {
            this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC = this.ROHRRHRRRRRRHRCHHCCOCRCOHIIRRC.remove(this.ROHRRHRRRRRRHRCHHCCOCRCOHIIRRC.size() - 1);
        }
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(double d, double d2, double d3, double d4, double d5, double d6) {
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.setIdentity();
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m00 = (float)(2.0 / (d2 - d));
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m11 = (float)(2.0 / (d4 - d3));
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m22 = (float)(-2.0 / (d6 - d5));
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m03 = (float)(-(d2 + d) / (d2 - d));
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m13 = (float)(-(d4 + d3) / (d4 - d3));
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m23 = (float)(-(d6 + d5) / (d6 - d5));
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC.mul(this.OHCHICHICCOHCHIOCROIRRROCIRRIR);
    }

    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(float f, float f2, float f3, float f4) {
        this.CIHIRIIIRROHCCHORHICHICCIHIICC.angle = (float)Math.toRadians(f);
        this.CIHIRIIIRROHCCHORHICHICCIHIICC.x = f2;
        this.CIHIRIIIRROHCCHORHICHICCIHIICC.y = f3;
        this.CIHIRIIIRROHCCHORHICHICCIHIICC.z = f4;
        double d = Math.sqrt(f2 * f2 + f3 * f3 + f4 * f4);
        float f5 = (float)(1.0 / d);
        this.CIHIRIIIRROHCCHORHICHICCIHIICC.x *= f5;
        this.CIHIRIIIRROHCCHORHICHICCIHIICC.y *= f5;
        this.CIHIRIIIRROHCCHORHICHICCIHIICC.z *= f5;
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.setIdentity();
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.setRotation(this.CIHIRIIIRROHCCHORHICHICCIHIICC);
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC.mul(this.OHCHICHICCOHCHIOCROIRRROCIRRIR);
    }

    public void scale(float f, float f2, float f3) {
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.setIdentity();
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m00 = f;
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m11 = f2;
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m22 = f3;
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC.mul(this.OHCHICHICCOHCHIOCROIRRROCIRRIR);
    }

    public void OHICCRROROHOORIOHHOIHIHHIRCOHC(float f, float f2, float f3) {
        this.IHCHCRCHOIHHOHIRCOIIHHIICCCCCH.set(f, f2, f3);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.setIdentity();
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.setTranslation(this.IHCHCRCHOIHHOHIRCOIIHHIICCCCCH);
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC.mul(this.OHCHICHICCOHCHIOCROIRRROCIRRIR);
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(FloatBuffer floatBuffer) {
        int n = floatBuffer.position();
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m00 = floatBuffer.get(n);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m01 = floatBuffer.get(n + 1);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m02 = floatBuffer.get(n + 2);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m03 = floatBuffer.get(n + 3);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m10 = floatBuffer.get(n + 4);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m11 = floatBuffer.get(n + 5);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m12 = floatBuffer.get(n + 6);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m13 = floatBuffer.get(n + 7);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m20 = floatBuffer.get(n + 8);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m21 = floatBuffer.get(n + 9);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m22 = floatBuffer.get(n + 10);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m23 = floatBuffer.get(n + 11);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m30 = floatBuffer.get(n + 12);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m31 = floatBuffer.get(n + 13);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m32 = floatBuffer.get(n + 14);
        this.OHCHICHICCOHCHIOCROIRRROCIRRIR.m33 = floatBuffer.get(n + 15);
        this.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC.mul(this.OHCHICHICCOHCHIOCROIRRROCIRRIR);
    }
}

