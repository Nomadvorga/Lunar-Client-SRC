package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.math.Matrix3f;
import java.nio.FloatBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 14
)
@Mixin({Matrix3f.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public float m00;
   @Shadow
   public float m01;
   @Shadow
   public float m02;
   @Shadow
   public float m10;
   @Shadow
   public float m11;
   @Shadow
   public float m12;
   @Shadow
   public float m20;
   @Shadow
   public float m21;
   @Shadow
   public float m22;

   @Shadow
   public abstract boolean invert();

   @Shadow
   public abstract void transpose();

   @Shadow
   public abstract Matrix3f copy();

   @Shadow
   public abstract void mul(Matrix3f var1);

   @Shadow
   public abstract void setIdentity();

   @Unique
   private static int bufferIndex(int var0, int var1) {
      return var1 * 3 + var0;
   }

   public void bridge$setDirect(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.m00 = var1;
      this.m01 = var2;
      this.m02 = var3;
      this.m10 = var4;
      this.m11 = var5;
      this.m12 = var6;
      this.m20 = var7;
      this.m21 = var8;
      this.m22 = var9;
   }

   public void bridge$setIdentity() {
      this.setIdentity();
   }

   public float bridge$getTransformX(float var1, float var2, float var3) {
      return this.m00 * var1 + this.m01 * var2 + this.m02 * var3;
   }

   public float bridge$getTransformY(float var1, float var2, float var3) {
      return this.m10 * var1 + this.m11 * var2 + this.m12 * var3;
   }

   public float bridge$getTransformZ(float var1, float var2, float var3) {
      return this.m20 * var1 + this.m21 * var2 + this.m22 * var3;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$copy() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.copy();
   }

   public boolean bridge$invert() {
      return this.invert();
   }

   public void bridge$transpose() {
      this.transpose();
   }

   public void bridge$mul(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      this.mul((Matrix3f)var1);
   }

   public void bridge$multiply(javax.vecmath.Matrix3f var1) {
      Matrix3f var2 = new Matrix3f();
      var2.m00 = var1.m00;
      var2.m01 = var1.m01;
      var2.m02 = var1.m02;
      var2.m10 = var1.m10;
      var2.m11 = var1.m11;
      var2.m12 = var1.m12;
      var2.m20 = var1.m20;
      var2.m21 = var1.m21;
      var2.m22 = var1.m22;
      this.mul(var2);
   }

   public void bridge$scale(float var1) {
      this.m00 *= var1;
      this.m01 *= var1;
      this.m02 *= var1;
      this.m10 *= var1;
      this.m11 *= var1;
      this.m12 *= var1;
      this.m20 *= var1;
      this.m21 *= var1;
      this.m22 *= var1;
   }

   public void bridge$getColumnMajorBuffer(FloatBuffer var1) {
      var1.put(this.m00);
      var1.put(this.m10);
      var1.put(this.m20);
      var1.put(0.0F);
      var1.put(this.m01);
      var1.put(this.m11);
      var1.put(this.m21);
      var1.put(0.0F);
      var1.put(this.m02);
      var1.put(this.m12);
      var1.put(this.m22);
      var1.put(0.0F);
   }

   public org.joml.Matrix3f bridge$toJoml() {
      return new org.joml.Matrix3f(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22);
   }
}
