/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package com.moonsworth.lunar.client.util;

import org.joml.Matrix4f;

public class RCOROIRCCIOOIOHIOICHOHIHCRIRRO {
    public RCOROIRCCIOOIOHIOICHOHIHCRIRRO() {
        super();
    }

    public static Matrix4f CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(javax.vecmath.Matrix4f matrix4f) {
        Matrix4f matrix4f2 = new Matrix4f();
        matrix4f2.m00(matrix4f.m00);
        matrix4f2.m01(matrix4f.m10);
        matrix4f2.m02(matrix4f.m20);
        matrix4f2.m03(matrix4f.m30);
        matrix4f2.m10(matrix4f.m01);
        matrix4f2.m11(matrix4f.m11);
        matrix4f2.m12(matrix4f.m21);
        matrix4f2.m13(matrix4f.m31);
        matrix4f2.m20(matrix4f.m02);
        matrix4f2.m21(matrix4f.m12);
        matrix4f2.m22(matrix4f.m22);
        matrix4f2.m23(matrix4f.m32);
        matrix4f2.m30(matrix4f.m03);
        matrix4f2.m31(matrix4f.m13);
        matrix4f2.m32(matrix4f.m23);
        matrix4f2.m33(matrix4f.m33);
        return matrix4f2;
    }

    public static javax.vecmath.Matrix4f CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Matrix4f matrix4f) {
        javax.vecmath.Matrix4f matrix4f2 = new javax.vecmath.Matrix4f();
        matrix4f2.m00 = matrix4f.m00();
        matrix4f2.m01 = matrix4f.m10();
        matrix4f2.m02 = matrix4f.m20();
        matrix4f2.m03 = matrix4f.m30();
        matrix4f2.m10 = matrix4f.m01();
        matrix4f2.m11 = matrix4f.m11();
        matrix4f2.m12 = matrix4f.m21();
        matrix4f2.m13 = matrix4f.m31();
        matrix4f2.m20 = matrix4f.m02();
        matrix4f2.m21 = matrix4f.m12();
        matrix4f2.m22 = matrix4f.m22();
        matrix4f2.m23 = matrix4f.m32();
        matrix4f2.m30 = matrix4f.m03();
        matrix4f2.m31 = matrix4f.m13();
        matrix4f2.m32 = matrix4f.m23();
        matrix4f2.m33 = matrix4f.m33();
        return matrix4f2;
    }
}

