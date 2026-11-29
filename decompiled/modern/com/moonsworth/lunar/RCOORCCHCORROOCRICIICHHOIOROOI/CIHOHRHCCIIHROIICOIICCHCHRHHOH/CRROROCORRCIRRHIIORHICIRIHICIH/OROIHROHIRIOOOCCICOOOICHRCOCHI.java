package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.moonsworth.lunar.client.util.CHRCHOIOIOIHHCCHHRIOOIORHOHIHO;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Matrix4f.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   float m00;
   @Shadow
   float m01;
   @Shadow
   float m02;
   @Shadow
   float m03;
   @Shadow
   float m10;
   @Shadow
   float m11;
   @Shadow
   float m12;
   @Shadow
   float m13;
   @Shadow
   float m20;
   @Shadow
   float m21;
   @Shadow
   float m22;
   @Shadow
   float m23;
   @Shadow
   float m30;
   @Shadow
   float m31;
   @Shadow
   float m32;
   @Shadow
   float m33;

   @Shadow
   public abstract Matrix4f identity();

   @Shadow
   public abstract Matrix4f mul(Matrix4fc var1);

   @Shadow
   public abstract Matrix4f transpose(Matrix4f var1);

   @Shadow
   public abstract float determinant();

   @Shadow
   public abstract Matrix4f invert(Matrix4f var1);

   @Shadow
   public abstract int properties();

   @Shadow
   public abstract Matrix4f translate(float var1, float var2, float var3);

   @Shadow
   public abstract Matrix4f set(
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
   );

   public void bridge$setIdentity() {
      this.identity();
   }

   public void bridge$transpose() {
      this.transpose((Matrix4f)this);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$truncateToMatrix3f() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         new Matrix3f((Matrix4f)this)
      );
   }

   public boolean bridge$invert() {
      if (this.determinant() == 0.0F) {
         return false;
      } else {
         this.invert((Matrix4f)this);
         return true;
      }
   }

   public void bridge$multiply(javax.vecmath.Matrix4f var1) {
      this.mul(CHRCHOIOIOIHHCCHHRIOOIORHOHIHO.RCOORCCHCORROOCRICIICHHOIOROOI(var1));
   }

   public void bridge$multiply(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.mul((Matrix4f)var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$copy() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)(
         new Matrix4f((Matrix4f)this)
      );
   }

   public float bridge$getTransformX(float var1, float var2, float var3, float var4) {
      return this.m00 * var1 + this.m10 * var2 + this.m20 * var3 + this.m30 * var4;
   }

   public float bridge$getTransformY(float var1, float var2, float var3, float var4) {
      return this.m01 * var1 + this.m11 * var2 + this.m21 * var3 + this.m31 * var4;
   }

   public float bridge$getTransformZ(float var1, float var2, float var3, float var4) {
      return this.m02 * var1 + this.m12 * var2 + this.m22 * var3 + this.m32 * var4;
   }

   public float bridge$getTransformW(float var1, float var2, float var3, float var4) {
      return this.m03 * var1 + this.m13 * var2 + this.m23 * var3 + this.m33 * var4;
   }

   public void bridge$translate(float var1, float var2, float var3) {
      this.translate(var1, var2, var3);
   }

   public boolean bridge$isIdentity() {
      return (this.properties() & 4) != 0
         ? true
         : this.m00 == 1.0F
            && this.m11 == 1.0F
            && this.m22 == 1.0F
            && this.m33 == 1.0F
            && this.m01 == 0.0F
            && this.m02 == 0.0F
            && this.m03 == 0.0F
            && this.m10 == 0.0F
            && this.m12 == 0.0F
            && this.m13 == 0.0F
            && this.m20 == 0.0F
            && this.m21 == 0.0F
            && this.m23 == 0.0F
            && this.m30 == 0.0F
            && this.m31 == 0.0F
            && this.m32 == 0.0F;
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

   public Matrix4f bridge$toJoml() {
      return (Matrix4f)this;
   }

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
      this.set(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }
}
