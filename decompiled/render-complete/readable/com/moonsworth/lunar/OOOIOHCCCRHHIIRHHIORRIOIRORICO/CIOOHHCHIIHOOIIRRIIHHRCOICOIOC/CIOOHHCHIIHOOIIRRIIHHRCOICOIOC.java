/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static final private float[] HIOCRIRCCOOORCORRRORCOCCORHOIO = new float[4];
    static final private float[] IRIIOROOOCIROCRCORRRCIRIHHHIHH = new float[4];

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FloatBuffer floatBuffer, float[] fArray, float[] fArray2) {
        for (int i = 0; i < 4; ++i) {
            fArray2[i] = fArray[0] * floatBuffer.get(floatBuffer.position() + 0 + i) + fArray[1] * floatBuffer.get(floatBuffer.position() + 4 + i) + fArray[2] * floatBuffer.get(floatBuffer.position() + 8 + i) + fArray[3] * floatBuffer.get(floatBuffer.position() + 12 + i);
        }
    }

    public static boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(float f, float f2, float f3, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, IntBuffer intBuffer, FloatBuffer floatBuffer3) {
        float[] fArray = HIOCRIRCCOOORCORRRORCOCCORHOIO;
        float[] fArray2 = IRIIOROOOCIROCRCORRRCIRIHHHIHH;
        fArray[0] = f;
        fArray[1] = f2;
        fArray[2] = f3;
        fArray[3] = 1.0f;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(floatBuffer, fArray, fArray2);
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(floatBuffer2, fArray2, fArray);
        if ((double)fArray[3] == 0.0) {
            return false;
        }
        fArray[3] = 1.0f / fArray[3] * 0.5f;
        fArray[0] = fArray[0] * fArray[3] + 0.5f;
        fArray[1] = fArray[1] * fArray[3] + 0.5f;
        fArray[2] = fArray[2] * fArray[3] + 0.5f;
        floatBuffer3.put(0, fArray[0] * (float)intBuffer.get(intBuffer.position() + 2) + (float)intBuffer.get(intBuffer.position() + 0));
        floatBuffer3.put(1, fArray[1] * (float)intBuffer.get(intBuffer.position() + 3) + (float)intBuffer.get(intBuffer.position() + 1));
        floatBuffer3.put(2, fArray[2]);
        return true;
    }

    static {
    }
}

