/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.nio.FloatBuffer;
import org.jetbrains.annotations.Contract;
import org.joml.Vector3f;

@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"com/mojang/math/Matrix3f"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=15, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"org/joml/Matrix3f"})})})
public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(value="<init>()V")
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHCRIIRRIRRHRCIOCRHICOICCIOCCH() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    public void bridge$setDirect(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

    public void bridge$setIdentity();

    public float bridge$getTransformX(float var1, float var2, float var3);

    public float bridge$getTransformY(float var1, float var2, float var3);

    public float bridge$getTransformZ(float var1, float var2, float var3);

    @Contract(value="_,_,_ -> new")
    default public Vector3f CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3) {
        return new Vector3f(this.bridge$getTransformX(f, f2, f3), this.bridge$getTransformY(f, f2, f3), this.bridge$getTransformZ(f, f2, f3));
    }

    @Contract(value="_ -> new")
    default public Vector3f CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3f vector3f) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector3f.x(), vector3f.y(), vector3f.z());
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$copy();

    public boolean bridge$invert();

    public void bridge$transpose();

    public void bridge$mul(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public void bridge$scale(float var1);

    public void bridge$getColumnMajor(FloatBuffer var1);
}

