package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Matrix4fStack.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   extends Matrix4f
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   private int curr;
   @Shadow
   private Matrix4f[] mats;
   @Unique
   private Matrix3x2fStack lunar$guiPoseStack;

   @Shadow
   public abstract Matrix4fStack popMatrix();

   @Shadow
   public abstract Matrix4fStack pushMatrix();

   @Shadow
   public abstract Object clone();

   public void bridge$translate(double var1, double var3, double var5) {
      this.translate((float)var1, (float)var3, (float)var5);
      if (this.lunar$guiPoseStack != null) {
         this.lunar$guiPoseStack.translate((float)var1, (float)var3);
      }
   }

   public void bridge$scale(float var1, float var2, float var3) {
      this.scale(var1, var2, var3);
      if (this.lunar$guiPoseStack != null) {
         this.lunar$guiPoseStack.scale(var1, var2);
      }
   }

   public void bridge$rotateDegrees(float var1, float var2, float var3) {
      this.set(new Quaternionf().rotationX(var1));
      this.set(new Quaternionf().rotationX(var2));
      this.set(new Quaternionf().rotationX(var3));
      this.lunar$syncMatrix();
   }

   public void bridge$rotate(float var1, float var2, float var3) {
      this.rotateXYZ(var1, var2, var3);
      this.lunar$syncMatrix();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$last() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.mats[this.curr];
   }

   public void bridge$mulPose(Quaternionf var1) {
      this.set(var1);
      this.lunar$syncMatrix();
   }

   public void bridge$mulPose(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.mul((Matrix4f)var1);
      this.lunar$syncMatrix();
   }

   public void bridge$loadIdentity() {
      this.identity();
      if (this.lunar$guiPoseStack != null) {
         this.lunar$guiPoseStack.identity();
      }
   }

   public void bridge$setPose(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      this.set(var1.bridge$pose().bridge$toJoml());
   }

   public boolean bridge$clear() {
      return this.curr == 0;
   }

   public void bridge$pushPose() {
      this.pushMatrix();
      if (this.lunar$guiPoseStack != null) {
         this.lunar$guiPoseStack.pushMatrix();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$copy() {
      try {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.clone();
      } catch (CloneNotSupportedException var2) {
         throw new RuntimeException(var2);
      }
   }

   public void bridge$popPose() {
      this.popMatrix();
      if (this.lunar$guiPoseStack != null) {
         this.lunar$guiPoseStack.popMatrix();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$bindToGuiGraphics(Matrix3x2fStack var1) {
      this.lunar$guiPoseStack = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public Matrix3x2fStack bridge$unbindGuiGraphics() {
      Matrix3x2fStack var1 = this.lunar$guiPoseStack;
      this.lunar$guiPoseStack = null;
      return var1;
   }

   @Unique
   private void lunar$syncMatrix() {
      if (this.lunar$guiPoseStack != null) {
         Matrix4f var1 = this.mats[this.curr];
         this.lunar$guiPoseStack.set(var1.m00(), var1.m01(), var1.m10(), var1.m11(), var1.m30(), var1.m31());
      }
   }
}
