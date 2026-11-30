/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL15
 */
package com.moonsworth.lunar.client.util;

import java.nio.IntBuffer;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL15;

public final class RRHIROCICOCCHRIIOHHIIIOIHIRRHC {
    public static final float[] IHRCCORHORCIORROORIOOHCOCRICII = new float[]{0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public static final int[] ICOIHRIOHOIOCCIROOCHHROORCICCR = new int[]{0, 3, 2, 2, 1, 0};
    public static int ORCCIOIIROOIRIHCCCOCHCCHOOCHRH = 0;

    public static void IICHCCHROCHOCHRRCCOCRORHROHORR() {
        if (ORCCIOIIROOIRIHCCCOCHCCHOOCHRH == 0) {
            ORCCIOIIROOIRIHCCCOCHCCHOOCHRH = GL15.glGenBuffers();
            IntBuffer intBuffer = BufferUtils.createIntBuffer((int)ICOIHRIOHOIOCCIROOCHHROORCICCR.length);
            intBuffer.put(ICOIHRIOHOIOCCIROOCHHROORCICCR);
            intBuffer.flip();
            GL15.glBindBuffer((int)34963, (int)ORCCIOIIROOIRIHCCCOCHCCHOOCHRH);
            GL15.glBufferData((int)34963, (IntBuffer)intBuffer, (int)35044);
        }
    }

    public static float lerp(float f, float f2, float f3) {
        return f + f3 * (f2 - f);
    }

    public static float HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(float f, float f2, float f3) {
        if (Math.abs(f2 - f) < Float.MIN_VALUE) {
            return f;
        }
        return (f3 - f) / (f2 - f);
    }

    public static float[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        float f = 1.0f / (float)n3;
        float f2 = 1.0f / (float)n4;
        float f3 = RRHIROCICOCCHRIIOHHIIIOIHIRRHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(0.0f, f, (float)n / (float)n3);
        float f4 = RRHIROCICOCCHRIIOHHIIIOIHIRRHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(0.0f, f, (float)(n + n5) / (float)n3);
        float f5 = RRHIROCICOCCHRIIOHHIIIOIHIRRHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(0.0f, f2, (float)n2 / (float)n4);
        float f6 = RRHIROCICOCCHRIIOHHIIIOIHIRRHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(0.0f, f2, (float)(n2 + n6) / (float)n4);
        return new float[]{RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f3, f4, 0.0f) / (float)n3, RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f5, f6, 1.0f) / (float)n4, RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f3, f4, 1.0f) / (float)n3, RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f5, f6, 1.0f) / (float)n4, RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f3, f4, 1.0f) / (float)n3, RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f5, f6, 0.0f) / (float)n4, RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f3, f4, 0.0f) / (float)n3, RRHIROCICOCCHRIIOHHIIIOIHIRRHC.lerp(f5, f6, 0.0f) / (float)n4};
    }

    public static Vector3f[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Vector3f vector3f, Vector3f vector3f2) {
        return new Vector3f[]{new Vector3f(vector3f2.x, vector3f.y, vector3f2.z), new Vector3f(vector3f.x, vector3f.y, vector3f2.z), new Vector3f(vector3f.x, vector3f2.y, vector3f2.z), new Vector3f(vector3f2.x, vector3f2.y, vector3f2.z), new Vector3f(vector3f2.x, vector3f.y, vector3f.z), new Vector3f(vector3f.x, vector3f.y, vector3f.z), new Vector3f(vector3f.x, vector3f.y, vector3f2.z), new Vector3f(vector3f2.x, vector3f.y, vector3f2.z), new Vector3f(vector3f2.x, vector3f2.y, vector3f2.z), new Vector3f(vector3f.x, vector3f2.y, vector3f2.z), new Vector3f(vector3f.x, vector3f2.y, vector3f.z), new Vector3f(vector3f2.x, vector3f2.y, vector3f.z), new Vector3f(vector3f.x, vector3f.y, vector3f2.z), new Vector3f(vector3f.x, vector3f.y, vector3f.z), new Vector3f(vector3f.x, vector3f2.y, vector3f.z), new Vector3f(vector3f.x, vector3f2.y, vector3f2.z), new Vector3f(vector3f2.x, vector3f.y, vector3f.z), new Vector3f(vector3f2.x, vector3f.y, vector3f2.z), new Vector3f(vector3f2.x, vector3f2.y, vector3f2.z), new Vector3f(vector3f2.x, vector3f2.y, vector3f.z), new Vector3f(vector3f.x, vector3f.y, vector3f.z), new Vector3f(vector3f2.x, vector3f.y, vector3f.z), new Vector3f(vector3f2.x, vector3f2.y, vector3f.z), new Vector3f(vector3f.x, vector3f2.y, vector3f.z)};
    }

    private RRHIROCICOCCHRIIOHHIIIOIHIRRHC() {
        super();
    }

    static {
    }
}

