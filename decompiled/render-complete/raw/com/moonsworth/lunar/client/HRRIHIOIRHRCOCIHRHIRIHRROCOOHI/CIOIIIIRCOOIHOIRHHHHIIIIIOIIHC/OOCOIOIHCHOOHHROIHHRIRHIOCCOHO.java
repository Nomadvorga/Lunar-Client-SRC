/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.nio.FloatBuffer;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.vecmath.Matrix3f;
import org.lwjgl.BufferUtils;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public static final FloatBuffer RHRHCOIOICIORCICIRRCRHHOORHHHC = BufferUtils.createFloatBuffer((int)16);
    public static final float[] COCROOIOCRROCHHIOCHCIOCHHOHIIR = new float[16];

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list) {
        List list2;
        if (list.isEmpty()) {
            return;
        }
        if (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHORHCIRIRICIROHHRHIHHRCRIOCHI()) {
            list.sort((oOOIOHCCCRHHIIRHHIORRIOIRORICO, oOOIOHCCCRHHIIRHHIORRIOIRORICO2) -> {
                double d;
                double d2 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                if (d2 < (d = oOOIOHCCCRHHIIRHHIORRIOIRORICO2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC))) {
                    return 1;
                }
                if (d2 > d) {
                    return -1;
                }
                return 0;
            });
        }
        EnumMap<ICOIIRIRRICCHHCCHRIHCHIROCOOHO, List> enumMap = new EnumMap<ICOIIRIRRICCHHCCHRIHCHIROCOOHO, List>(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class);
        for (OOOIOHCCCRHHIIRHHIORRIOIRORICO iterator2 : list) {
            enumMap.computeIfAbsent(iterator2.CIHHRCHHRRRCHHCIIHHHCROCHRCORR(), iCOIIRIRRICCHHCCHRIHCHIROCOOHO -> new LinkedList()).add(iterator2);
        }
        if (CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIRCOCCCIOOORCRCCHROHHCRRCOHI && oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OIHOHIIHIRICCOIIHICHCHRRHRCIRR()) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getGameRenderer().bridge$disableLightmap();
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        List list22 = (List)enumMap.get((Object)ICOIIRIRRICCHHCCHRIHCHIROCOOHO.PARTICLE);
        if (list22 != null && !list22.isEmpty()) {
            Iterator iterator = list22.iterator();
            while (iterator.hasNext()) {
                OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO3 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)iterator.next();
                oOOIOHCCCRHHIIRHHIORRIOIRORICO3.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
        }
        if ((list2 = (List)enumMap.get((Object)ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BLOCK)) != null && !list2.isEmpty()) {
            for (OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO4 : list2) {
                oOOIOHCCCRHHIIRHHIORRIOIRORICO4.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Matrix3f matrix3f) {
        float f = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(matrix3f.m00, matrix3f.m10, matrix3f.m20);
        float f2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(matrix3f.m01, matrix3f.m11, matrix3f.m21);
        float f3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(matrix3f.m02, matrix3f.m12, matrix3f.m22);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(f, f2, f3);
        Matrix3f matrix3f2 = new Matrix3f();
        if (f != 0.0f) {
            matrix3f2.m00 = matrix3f.m00 / f;
            matrix3f2.m10 = matrix3f.m10 / f;
            matrix3f2.m20 = matrix3f.m20 / f;
        }
        if (f2 != 0.0f) {
            matrix3f2.m01 = matrix3f.m01 / f2;
            matrix3f2.m11 = matrix3f.m11 / f2;
            matrix3f2.m21 = matrix3f.m21 / f2;
        }
        if (f3 != 0.0f) {
            matrix3f2.m02 = matrix3f.m02 / f3;
            matrix3f2.m12 = matrix3f.m12 / f3;
            matrix3f2.m22 = matrix3f.m22 / f3;
        }
        float f4 = (float)Math.atan2(matrix3f2.m20, matrix3f2.m00);
        float f5 = (float)Math.atan2(-matrix3f2.m10, Math.sqrt(matrix3f2.m00 * matrix3f2.m00 + matrix3f2.m20 * matrix3f2.m20));
        float f6 = (float)Math.atan2(matrix3f2.m12, matrix3f2.m11);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((float)Math.toDegrees(f4), 0.0f, 1.0f, 0.0f);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((float)Math.toDegrees(f5), 1.0f, 0.0f, 0.0f);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((float)Math.toDegrees(f6), 0.0f, 0.0f, 1.0f);
    }

    private static float OICHIRCRICRRCCOCCIRIIOCOOHOHCR(float f, float f2, float f3) {
        return (float)Math.sqrt(f * f + f2 * f2 + f3 * f3);
    }

    static {
    }
}

