package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.moonsworth.lunar.client.util.CHRCHOIOIOIHHCCHHRIOOIORHOHIHO;
import java.nio.FloatBuffer;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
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
   public abstract Matrix3f invert();

   @Shadow
   public abstract Matrix3f transpose();

   @Shadow
   @Override
   public abstract Object clone();

   @Shadow
   public abstract Matrix3f mul(Matrix3fc var1);

   @Shadow
   public abstract Matrix3f identity();

   @Shadow
   public abstract Matrix3f scale(float var1);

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
      this.identity();
   }

   public float bridge$getTransformX(float var1, float var2, float var3) {
      return this.m00 * var1 + this.m10 * var2 + this.m20 * var3;
   }

   public float bridge$getTransformY(float var1, float var2, float var3) {
      return this.m01 * var1 + this.m11 * var2 + this.m21 * var3;
   }

   public float bridge$getTransformZ(float var1, float var2, float var3) {
      return this.m02 * var1 + this.m12 * var2 + this.m22 * var3;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$copy() {
      try {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.clone();
      } catch (CloneNotSupportedException var2) {
         var2.printStackTrace();
         return this;
      }
   }

   public boolean bridge$invert() {
      this.invert();
      return true;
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
      this.mul(CHRCHOIOIOIHHCCHHRIOOIORHOHIHO.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1));
   }

   public void bridge$scale(float var1) {
      this.scale(var1);
   }

   public void bridge$getColumnMajorBuffer(FloatBuffer var1) {
      var1.put(this.m00);
      var1.put(this.m01);
      var1.put(this.m02);
      var1.put(0.0F);
      var1.put(this.m10);
      var1.put(this.m11);
      var1.put(this.m12);
      var1.put(0.0F);
      var1.put(this.m20);
      var1.put(this.m21);
      var1.put(this.m22);
      var1.put(0.0F);
   }

   public Matrix3f bridge$toJoml() {
      return (Matrix3f)this;
   }
}
