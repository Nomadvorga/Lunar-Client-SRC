/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import org.joml.Matrix4f;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public void bridge$setTextureOffsetX(int var1);

    public void bridge$setTextureOffsetY(int var1);

    public void bridge$setRotateAngleX(float var1);

    public void bridge$setRotateAngleY(float var1);

    public void bridge$setRotateAngleZ(float var1);

    public float bridge$getRotateAngleX();

    public float bridge$getRotateAngleY();

    public float bridge$getRotateAngleZ();

    public void bridge$setRotatePointX(float var1);

    public void bridge$setRotatePointY(float var1);

    public void bridge$setRotatePointZ(float var1);

    public float bridge$getRotatePointX();

    public float bridge$getRotatePointY();

    public float bridge$getRotatePointZ();

    public boolean bridge$isVisible();

    public void bridge$setVisible(boolean var1);

    default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        float f = 0.0625f;
        float f2 = this.bridge$getRotateAngleX();
        float f3 = this.bridge$getRotateAngleY();
        float f4 = this.bridge$getRotateAngleZ();
        float f5 = this.bridge$getRotatePointX();
        float f6 = this.bridge$getRotatePointY();
        float f7 = this.bridge$getRotatePointZ();
        if (f2 == 0.0f && f3 == 0.0f && f4 == 0.0f) {
            if (f5 != 0.0f || f6 != 0.0f || f7 != 0.0f) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC(f5 * 0.0625f, f6 * 0.0625f, f7 * 0.0625f);
            }
        } else {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC(f5 * 0.0625f, f6 * 0.0625f, f7 * 0.0625f);
            if (f4 != 0.0f) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((float)Math.toDegrees(f4), 0.0f, 0.0f, 1.0f);
            }
            if (f3 != 0.0f) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((float)Math.toDegrees(f3), 0.0f, 1.0f, 0.0f);
            }
            if (f2 != 0.0f) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((float)Math.toDegrees(f2), 1.0f, 0.0f, 0.0f);
            }
        }
    }

    default public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Matrix4f matrix4f) {
        float f = 0.0625f;
        float f2 = this.bridge$getRotateAngleX();
        float f3 = this.bridge$getRotateAngleY();
        float f4 = this.bridge$getRotateAngleZ();
        float f5 = this.bridge$getRotatePointX();
        float f6 = this.bridge$getRotatePointY();
        float f7 = this.bridge$getRotatePointZ();
        if (f2 == 0.0f && f3 == 0.0f && f4 == 0.0f) {
            if (f5 != 0.0f || f6 != 0.0f || f7 != 0.0f) {
                matrix4f.translate(f5 * 0.0625f, f6 * 0.0625f, f7 * 0.0625f);
            }
        } else {
            matrix4f.translate(f5 * 0.0625f, f6 * 0.0625f, f7 * 0.0625f);
            if (f4 != 0.0f) {
                matrix4f.rotate(f4, 0.0f, 0.0f, 1.0f);
            }
            if (f3 != 0.0f) {
                matrix4f.rotate(f3, 0.0f, 1.0f, 0.0f);
            }
            if (f2 != 0.0f) {
                matrix4f.rotate(f2, 1.0f, 0.0f, 0.0f);
            }
        }
    }

    default public void bridge$postRender(float f) {
    }

    default public void bridge$translateAndRotate(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
    }

    public void bridge$render(float var1, HHHIHHHCCHIORIOORIHOICHOORCOOR var2);

    default public void bridge$render(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, float f, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
    }
}

