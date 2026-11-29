/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

@FunctionalInterface
public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC XN = f -> new Quaternionf().rotationX(-f);
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC XP = f -> new Quaternionf().rotationX(f);
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC YN = f -> new Quaternionf().rotationY(-f);
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC YP = f -> new Quaternionf().rotationY(f);
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ZN = f -> new Quaternionf().rotationZ(-f);
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ZP = f -> new Quaternionf().rotationZ(f);

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC of(Vector3f vector3f) {
        return f -> new Quaternionf().rotationAxis(f, (Vector3fc)vector3f);
    }

    public Quaternionf rotation(float var1);

    default public Quaternionf rotationDegrees(float f) {
        return this.rotation(f * ((float)Math.PI / 180));
    }

    static {
    }
}

