/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.COCOIIIHIRCIHIRRROHHRIRIHHOOCR;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    EASE(0.25f, 0.1f, 0.25f, 1.0f, "ease"),
    LINEAR(0.0f, 0.0f, 1.0f, 1.0f, "linear"),
    EASE_IN(0.42f, 0.0f, 1.0f, 1.0f, "ease_in"),
    EASE_OUT(0.0f, 0.0f, 0.58f, 1.0f, "ease_out"),
    EASE_IN_OUT(0.42f, 0.0f, 0.58f, 1.0f, "ease_in_out");

    static final private Vector3dc p0;
    static final private Vector3dc p3;
    final private Vector3dc p1;
    final private Vector3dc p2;
    final private String id;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, float f4, String string2) {
        this.p1 = new Vector3d((double)f, (double)f2, 0.0);
        this.p2 = new Vector3d((double)f3, (double)f4, 0.0);
        this.id = string2;
    }

    public float compute(float f) {
        return COCOIIIHIRCIHIRRROHHRIRIHHOOCR.HRCICCIHHCRCROOIHHCIIHRHOIHOOI((float)this.cubic(p0, this.p1, this.p2, p3, f).y(), 0.0f, 1.0f);
    }

    private Vector3dc cubic(Vector3dc vector3dc, Vector3dc vector3dc2, Vector3dc vector3dc3, Vector3dc vector3dc4, float f) {
        double d = (double)((1.0f - f) * (1.0f - f) * (1.0f - f)) * vector3dc.x() + (double)((1.0f - f) * (1.0f - f) * 3.0f * f) * vector3dc2.x() + (double)((1.0f - f) * 3.0f * f * f) * vector3dc3.x() + (double)(f * f * f) * vector3dc4.x();
        double d2 = (double)((1.0f - f) * (1.0f - f) * (1.0f - f)) * vector3dc.y() + (double)((1.0f - f) * (1.0f - f) * 3.0f * f) * vector3dc2.y() + (double)((1.0f - f) * 3.0f * f * f) * vector3dc3.y() + (double)(f * f * f) * vector3dc4.y();
        double d3 = (double)((1.0f - f) * (1.0f - f) * (1.0f - f)) * vector3dc.z() + (double)((1.0f - f) * (1.0f - f) * 3.0f * f) * vector3dc2.z() + (double)((1.0f - f) * 3.0f * f * f) * vector3dc3.z() + (double)(f * f * f) * vector3dc4.z();
        return new Vector3d(d, d2, d3);
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    static {
        p0 = new Vector3d(0.0, 0.0, 0.0);
        p3 = new Vector3d(1.0, 1.0, 0.0);
    }
}

