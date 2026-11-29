/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import javax.vecmath.Matrix3f;
import javax.vecmath.Vector3f;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static Vector3f CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Matrix3f matrix3f) {
        Matrix3f matrix3f2 = new Matrix3f(matrix3f);
        Matrix3f matrix3f3 = new Matrix3f();
        Matrix3f matrix3f4 = new Matrix3f();
        matrix3f4.setIdentity();
        matrix3f3.setIdentity();
        matrix3f3.mul(2.0f);
        matrix3f2.add(matrix3f4);
        matrix3f2.invert();
        matrix3f2.mul(4.0f);
        matrix3f3.sub(matrix3f2);
        return new Vector3f(matrix3f3.m21, -matrix3f3.m20, matrix3f3.m10);
    }
}

