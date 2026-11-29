/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.Validate
 *  org.joml.Vector3d
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.joml.Vector3d;
import org.joml.Vector3f;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static Vector3d COIRICIRIIORIRCORHOHICHOHHHRHO(double[] dArray) {
        Validate.validIndex((Object[])ArrayUtils.toObject((double[])dArray), (int)2);
        return new Vector3d(dArray[0], dArray[1], dArray[2]);
    }

    public static Vector3f OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float[] fArray) {
        Validate.validIndex((Object[])ArrayUtils.toObject((float[])fArray), (int)2);
        return new Vector3f(fArray[0], fArray[1], fArray[2]);
    }

    public static Vector3f OHICCRROROHOORIOHHOIHIHHIRCOHC(Vector3d vector3d) {
        return new Vector3f((float)vector3d.x, (float)vector3d.y, (float)vector3d.z);
    }
}

