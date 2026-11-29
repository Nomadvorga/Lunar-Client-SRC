package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.math.Matrix3f;
import com.mojang.math.Matrix4f;
import org.joml.Math;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 14
)
@Mixin({Matrix4f.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public float m00;
   @Shadow
   public float m01;
   @Shadow
   public float m02;
   @Shadow
   public float m03;
   @Shadow
   public float m10;
   @Shadow
   public float m11;
   @Shadow
   public float m12;
   @Shadow
   public float m13;
   @Shadow
   public float m20;
   @Shadow
   public float m21;
   @Shadow
   public float m22;
   @Shadow
   public float m23;
   @Shadow
   public float m30;
   @Shadow
   public float m31;
   @Shadow
   public float m32;
   @Shadow
   public float m33;

   @Shadow
   public abstract void setIdentity();

   @Shadow
   public abstract void transpose();

   @Shadow
   public abstract boolean invert();

   @Shadow
   public abstract void multiply(Matrix4f var1);

   @Shadow
   public abstract Matrix4f copy();

   public void bridge$setDirect(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      this.m00 = var1;
      this.m01 = var2;
      this.m02 = var3;
      this.m03 = var4;
      this.m10 = var5;
      this.m11 = var6;
      this.m12 = var7;
      this.m13 = var8;
      this.m20 = var9;
      this.m21 = var10;
      this.m22 = var11;
      this.m23 = var12;
      this.m30 = var13;
      this.m31 = var14;
      this.m32 = var15;
      this.m33 = var16;
   }

   public void bridge$setIdentity() {
      this.setIdentity();
   }

   public void bridge$transpose() {
      this.transpose();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$truncateToMatrix3f() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         new Matrix3f((Matrix4f)this)
      );
   }

   public boolean bridge$invert() {
      return this.invert();
   }

   public void bridge$multiply(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.multiply((Matrix4f)var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$copy() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.copy();
   }

   public float bridge$getTransformX(float var1, float var2, float var3, float var4) {
      return this.m00 * var1 + this.m01 * var2 + this.m02 * var3 + this.m03 * var4;
   }

   public float bridge$getTransformY(float var1, float var2, float var3, float var4) {
      return this.m10 * var1 + this.m11 * var2 + this.m12 * var3 + this.m13 * var4;
   }

   public float bridge$getTransformZ(float var1, float var2, float var3, float var4) {
      return this.m20 * var1 + this.m21 * var2 + this.m22 * var3 + this.m23 * var4;
   }

   public float bridge$getTransformW(float var1, float var2, float var3, float var4) {
      return this.m30 * var1 + this.m31 * var2 + this.m32 * var3 + this.m33 * var4;
   }

   public void bridge$multiply(javax.vecmath.Matrix4f var1) {
      Matrix4f var2 = new Matrix4f();
      var2.m00 = var1.m00;
      var2.m01 = var1.m01;
      var2.m02 = var1.m02;
      var2.m03 = var1.m03;
      var2.m10 = var1.m10;
      var2.m11 = var1.m11;
      var2.m12 = var1.m12;
      var2.m13 = var1.m13;
      var2.m20 = var1.m20;
      var2.m21 = var1.m21;
      var2.m22 = var1.m22;
      var2.m23 = var1.m23;
      var2.m30 = var1.m30;
      var2.m31 = var1.m31;
      var2.m32 = var1.m32;
      var2.m33 = var1.m33;
      this.multiply(var2);
   }

   public void bridge$translate(float var1, float var2, float var3) {
      this.m03 = Math.fma(this.m00, var1, Math.fma(this.m01, var2, Math.fma(this.m02, var3, this.m03)));
      this.m13 = Math.fma(this.m10, var1, Math.fma(this.m11, var2, Math.fma(this.m12, var3, this.m13)));
      this.m23 = Math.fma(this.m20, var1, Math.fma(this.m21, var2, Math.fma(this.m22, var3, this.m23)));
      this.m33 = Math.fma(this.m30, var1, Math.fma(this.m31, var2, Math.fma(this.m32, var3, this.m33)));
   }

   public boolean bridge$isIdentity() {
      return this.m00 == 1.0F
         && this.m01 == 0.0F
         && this.m02 == 0.0F
         && this.m03 == 0.0F
         && this.m10 == 0.0F
         && this.m11 == 1.0F
         && this.m12 == 0.0F
         && this.m13 == 0.0F
         && this.m20 == 0.0F
         && this.m21 == 0.0F
         && this.m22 == 1.0F
         && this.m23 == 0.0F
         && this.m30 == 0.0F
         && this.m31 == 0.0F
         && this.m32 == 0.0F
         && this.m33 == 1.0F;
   }

   public float bridge$m00() {
      return this.m00;
   }

   public float bridge$m01() {
      return this.m01;
   }

   public float bridge$m02() {
      return this.m02;
   }

   public float bridge$m03() {
      return this.m03;
   }

   public float bridge$m10() {
      return this.m10;
   }

   public float bridge$m11() {
      return this.m11;
   }

   public float bridge$m12() {
      return this.m12;
   }

   public float bridge$m13() {
      return this.m13;
   }

   public float bridge$m20() {
      return this.m20;
   }

   public float bridge$m21() {
      return this.m21;
   }

   public float bridge$m22() {
      return this.m22;
   }

   public float bridge$m23() {
      return this.m23;
   }

   public float bridge$m30() {
      return this.m30;
   }

   public float bridge$m31() {
      return this.m31;
   }

   public float bridge$m32() {
      return this.m32;
   }

   public float bridge$m33() {
      return this.m33;
   }

   public org.joml.Matrix4f bridge$toJoml() {
      return new org.joml.Matrix4f(
         this.m00,
         this.m01,
         this.m02,
         this.m03,
         this.m10,
         this.m11,
         this.m12,
         this.m13,
         this.m20,
         this.m21,
         this.m22,
         this.m23,
         this.m30,
         this.m31,
         this.m32,
         this.m33
      );
   }
}
