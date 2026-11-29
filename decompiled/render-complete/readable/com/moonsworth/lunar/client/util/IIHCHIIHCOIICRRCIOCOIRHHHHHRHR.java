/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Matrix4f
 *  org.joml.Vector2d
 *  org.joml.Vector3d
 *  org.joml.Vector4f
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.IICICHCOORCHOCOHHHRIICIRCOOROC;
import java.nio.FloatBuffer;
import java.util.function.BiConsumer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector4f;

public final class IIHCHIIHCOIICRRCIOCOIRHHHHHRHR {
    private final static Matrix4f HCHIRRROIROORCHRHRHROOHOCHOCCO = new Matrix4f();
    private final static Matrix4f RORIOHRCIRHCCRIRRRORIRHHICOHHH = new Matrix4f();
    private final static Matrix4f HCOHHHCOCRICCORRCIHORCCOIOOCRO = new Matrix4f();
    private final static Matrix4f RIOOCRHCOCORIIHRHRCHROORRIORIC = new Matrix4f();
    private final static float[] HHOCOOIRORCOIRHRHOICHOCIIICIOR = new float[16];
    private final static float[] HOOORORRHHHCCIOICRHIRHRCCOIOOO = new float[16];
    private final static FloatBuffer OCICOOOCHROORHIIHRIHRRIIORIROC = FloatBuffer.wrap(HHOCOOIRORCOIRHRHOICHOCIIICIOR);
    private final static FloatBuffer HHCCRHHRRHRHCOIIHOROOOCCHHCRHI = FloatBuffer.wrap(HOOORORRHHHCCIOICRHIRHRCCOIOOO);
    private static int IHHCCCHIICIHOHIRRIRROICRCCHCCH;
    private static int RCHCCIIOHCOOHOCICRHCRHHOIIRICI;
    private static double OCIHCHOCORCCROIIOORRIOHIOOHCRR;
    private static double CCIORRIORIIOHRRRHICICRRCCHORCR;
    private static double IHOCOHRHCIIRHORIHHRHHOROORIRRC;

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, double d3, BiConsumer<FloatBuffer, FloatBuffer> biConsumer) {
        IICICHCOORCHOCOHHHRIICIRCOOROC iICICHCOORCHOCOHHHRIICIRCOOROC = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR();
        OCIHCHOCORCCROIIOORRIOHIOOHCRR = d;
        CCIORRIORIIOHRRRHICICRRCCHORCR = d2;
        IHOCOHRHCIIRHORIHHRHHOROORIRRC = d3;
        IHHCCCHIICIHOHIRRIRROICRCCHCCH = iICICHCOORCHOCOHHHRIICIRCOOROC.getScaledWidth();
        RCHCCIIOHCOOHOCICRHCRHHOIIRICI = iICICHCOORCHOCOHHHRIICIRCOOROC.getScaledHeight();
        biConsumer.accept(OCICOOOCHROORHIIHRIHRRIIORIROC, HHCCRHHRRHRHCOIIHOROOOCCHHCRHI);
        HCHIRRROIROORCHRHRHROOHOCHOCCO.set(HHOCOOIRORCOIRHRHOICHOCIIICIOR);
        RORIOHRCIRHCCRIRRRORIRHHICOHHH.set(HOOORORRHHHCCIOICRHIRHRCCOIOOO);
        RORIOHRCIRHCCRIRRRORIRHHICOHHH.invert(RIOOCRHCOCORIIHRHRCHROORRIORIC);
        HCHIRRROIROORCHRHRHROOHOCHOCCO.invert(HCOHHHCOCRICCORRCIHORCCOIOOCRO);
    }

    @Nullable
    private static Vector2d HHIICHROIRHHCIRCIIOCOOHICCRIOC(float f, float f2, float f3, float f4) {
        Vector4f vector4f = new Vector4f(f, f2, f3, f4);
        HCHIRRROIROORCHRHRHROOHOCHOCCO.transform(vector4f);
        RORIOHRCIRHCCRIRRRORIRHHICOHHH.transform(vector4f);
        if (vector4f.w <= 0.0f) {
            return null;
        }
        vector4f.x /= vector4f.w;
        vector4f.y /= vector4f.w;
        double d = ((double)vector4f.x + 1.0) / 2.0 * (double)IHHCCCHIICIHOHIRRIRROICRCCHCCH;
        double d2 = (1.0 - ((double)vector4f.y + 1.0) / 2.0) * (double)RCHCCIIOHCOOHOCICRHCRHHOIIRICI;
        return new Vector2d(d, d2);
    }

    @Nullable
    public static Vector2d IROOICRHIOHHCHCHOCCRCROCRRCOHR(double d, double d2, double d3) {
        return IIHCHIIHCOIICRRCIOCOIRHHHHHRHR.HHIICHROIRHHCIRCIIOCOOHICCRIOC((float)(d - OCIHCHOCORCCROIIOORRIOHIOOHCRR), (float)(d2 - CCIORRIORIIOHRRRHICICRRCCHORCR), (float)(d3 - IHOCOHRHCIIRHORIHHRHHOROORIRRC), 1.0f);
    }

    public static Vector3d OCOIRIOIHHHOOIRICRIOCRORIIOROI(double d, double d2) {
        float f = (float)(d / (double)IHHCCCHIICIHOHIRRIRROICRCCHCCH * 2.0 - 1.0);
        float f2 = (float)((1.0 - d2 / (double)RCHCCIIOHCOOHOCICRHCRHHOIIRICI) * 2.0 - 1.0);
        Vector4f vector4f = new Vector4f(f, f2, -1.0f, 1.0f);
        Vector4f vector4f2 = new Vector4f(f, f2, 1.0f, 1.0f);
        RIOOCRHCOCORIIHRHRCHROORRIORIC.transform(vector4f);
        RIOOCRHCOCORIIHRHRCHROORRIORIC.transform(vector4f2);
        if (vector4f.w == 0.0f || vector4f2.w == 0.0f) {
            return new Vector3d(0.0, 0.0, -1.0);
        }
        vector4f.div(vector4f.w);
        vector4f2.div(vector4f2.w);
        HCOHHHCOCRICCORRCIHORCCOIOOCRO.transform(vector4f);
        HCOHHHCOCRICCORRCIHORCCOIOOCRO.transform(vector4f2);
        if (vector4f.w == 0.0f || vector4f2.w == 0.0f) {
            return new Vector3d(0.0, 0.0, -1.0);
        }
        vector4f.div(vector4f.w);
        vector4f2.div(vector4f2.w);
        return new Vector3d((double)(vector4f2.x - vector4f.x), (double)(vector4f2.y - vector4f.y), (double)(vector4f2.z - vector4f.z)).normalize();
    }

    public static Vector3d RHHOIICICHHRHHOOROHRHHROCHCICI() {
        return new Vector3d(OCIHCHOCORCCROIIOORRIOHIOOHCRR, CCIORRIORIIOHRRRHICICRRCCHORCR, IHOCOHRHCIIRHORIHHRHHOROORIRRC);
    }

    @Generated
    private IIHCHIIHCOIICRRCIOCOIRHHHHHRHR() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

