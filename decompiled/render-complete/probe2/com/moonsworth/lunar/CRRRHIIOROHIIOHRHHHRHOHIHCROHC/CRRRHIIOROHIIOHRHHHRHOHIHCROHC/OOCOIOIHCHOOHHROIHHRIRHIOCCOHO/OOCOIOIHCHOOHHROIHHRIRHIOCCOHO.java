/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import org.jetbrains.annotations.Contract;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=1, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/util/Matrix4f"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=5, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/client/renderer/Matrix4f"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"com/mojang/math/Matrix4f"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=15, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"org/joml/Matrix4f"})})})
public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(value="<init>()V")
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIICHCHIHRRRIHHRCRHCRIIROIRRHI() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=15, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"<init>(FFFFFFFFFFFFFFFF)V"})})})
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIICHCHIHRRRIHHRCRHCRIIROIRRHI();
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$setDirect(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16);
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(javax.vecmath.Matrix4f matrix4f) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(matrix4f.m00, matrix4f.m01, matrix4f.m02, matrix4f.m03, matrix4f.m10, matrix4f.m11, matrix4f.m12, matrix4f.m13, matrix4f.m20, matrix4f.m21, matrix4f.m22, matrix4f.m23, matrix4f.m30, matrix4f.m31, matrix4f.m32, matrix4f.m33);
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Matrix4f matrix4f) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(matrix4f.m00(), matrix4f.m01(), matrix4f.m02(), matrix4f.m03(), matrix4f.m10(), matrix4f.m11(), matrix4f.m12(), matrix4f.m13(), matrix4f.m20(), matrix4f.m21(), matrix4f.m22(), matrix4f.m23(), matrix4f.m30(), matrix4f.m31(), matrix4f.m32(), matrix4f.m33());
    }

    public void bridge$setDirect(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15, float var16);

    public void bridge$setIdentity();

    public void bridge$transpose();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$truncateToMatrix3f();

    public boolean bridge$invert();

    public void bridge$multiply(javax.vecmath.Matrix4f var1);

    public void bridge$multiply(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$copy();

    public float bridge$getTransformX(float var1, float var2, float var3, float var4);

    public float bridge$getTransformY(float var1, float var2, float var3, float var4);

    public float bridge$getTransformZ(float var1, float var2, float var3, float var4);

    public float bridge$getTransformW(float var1, float var2, float var3, float var4);

    @Contract(value="_,_,_,_ -> new")
    default public Vector4f CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, float f4) {
        return new Vector4f(this.bridge$getTransformX(f, f2, f3, f4), this.bridge$getTransformY(f, f2, f3, f4), this.bridge$getTransformZ(f, f2, f3, f4), this.bridge$getTransformW(f, f2, f3, f4));
    }

    @Contract(value="_ -> new")
    default public Vector4f CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector4f vector4f) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector4f.x(), vector4f.y(), vector4f.z(), vector4f.w());
    }

    @Contract(value="_ -> new")
    default public Vector4f OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Vector3f vector3f) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector3f.x(), vector3f.y(), vector3f.z(), 1.0f);
    }

    public void bridge$translate(float var1, float var2, float var3);

    public boolean bridge$isIdentity();

    public float bridge$m00();

    public float bridge$m01();

    public float bridge$m02();

    public float bridge$m03();

    public float bridge$m10();

    public float bridge$m11();

    public float bridge$m12();

    public float bridge$m13();

    public float bridge$m20();

    public float bridge$m21();

    public float bridge$m22();

    public float bridge$m23();

    public float bridge$m30();

    public float bridge$m31();

    public float bridge$m32();

    public float bridge$m33();

    public Matrix4f bridge$toJoml();
}

