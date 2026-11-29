package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import com.mojang.math.Matrix3f;
import com.mojang.math.Matrix4f;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Deque;
import java.util.List;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({PoseStack.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Final
   @Shadow
   public Deque<Pose> poseStack$v1_16_1;
   @Final
   @Shadow
   public List<Pose> poses$v1_21_5;
   @Shadow
   public int lastIndex$v1_21_5;
   @Unique
   private Matrix3x2fStack lunar$guiPoseStack;

   @Shadow
   public abstract void translate(double var1, double var3, double var5);

   @Shadow
   public abstract void scale(float var1, float var2, float var3);

   @Shadow
   public abstract boolean clear$v1_16_1();

   @Shadow
   public abstract void pushPose();

   @Shadow
   public abstract void popPose();

   @Shadow
   public abstract Pose last();

   @Shadow
   public abstract void setIdentity$v1_17_0();

   @Shadow
   public abstract void mulPoseMatrix$v1_17_0(Matrix4f var1);

   @Shadow
   public abstract void mulPose$v1_16_1(Quaternion var1);

   @Shadow
   public abstract void mulPose$v1_19_3(Quaternionf var1);

   @Shadow
   public abstract void mulPoseMatrix$v1_19_3(org.joml.Matrix4f var1);

   @Shadow
   public abstract void mulPose$v1_20_5(org.joml.Matrix4f var1);

   @Shadow
   public abstract void mulPose$v1_21_5(Matrix4fc var1);

   @Shadow
   public abstract void mulPose$v1_21_5(Quaternionfc var1);

   @Shadow
   public abstract void rotate$v26_3(Axis var1, float var2);

   @Shadow
   public abstract void rotateDegrees$v26_3(Axis var1, float var2);

   @Shadow
   public abstract void rotate$v26_3(Quaternionfc var1);

   public void bridge$translate(double var1, double var3, double var5) {
      this.translate(var1, var3, var5);
      if (this.lunar$guiPoseStack != null) {
         this.lunar$guiPoseStack.translate((float)var1, (float)var3);
      }
   }

   public void bridge$scale(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.scale(var1, var2, var3);
         if (this.lunar$guiPoseStack != null) {
            this.lunar$guiPoseStack.scale(var1, var2);
         }
      } else {
         Pose var4 = this.last();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            var4.pose$v1_19_3.scale(var1, var2, var3);
            if (var1 == var2 && var2 == var3) {
               if (var1 > 0.0F) {
                  if (this.lunar$guiPoseStack != null) {
                     this.lunar$guiPoseStack.scale(var1, var2);
                  }

                  return;
               }

               var4.normal$v1_19_3.scale(-1.0F);
            }

            float var5 = 1.0F / var1;
            float var6 = 1.0F / var2;
            float var7 = 1.0F / var3;
            float var8 = Mth.fastInvCubeRoot(Math.abs(var5 * var6 * var7));
            var4.normal$v1_19_3.scale(var8 * var5, var8 * var6, var8 * var7);
         } else {
            var4.pose$v1_16_1.multiply(Matrix4f.createScaleMatrix(var1, var2, var3));
            if (var1 == var2 && var2 == var3) {
               if (var1 > 0.0F) {
                  if (this.lunar$guiPoseStack != null) {
                     this.lunar$guiPoseStack.scale(var1, var2);
                  }

                  return;
               }

               var4.normal$v1_16_1.mul(-1.0F);
            }

            float var9 = 1.0F / var1;
            float var10 = 1.0F / var2;
            float var11 = 1.0F / var3;
            float var12 = Mth.fastInvCubeRoot(Math.abs(var9 * var10 * var11));
            var4.normal$v1_16_1.mul(Matrix3f.createScaleMatrix(var12 * var9, var12 * var10, var12 * var11));
         }
      }
   }

   public void bridge$rotateDegrees(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.rotateDegrees$v26_3(Axis.XP, var1);
         this.rotateDegrees$v26_3(Axis.YP, var2);
         this.rotateDegrees$v26_3(Axis.ZP, var3);
         if (this.lunar$guiPoseStack != null && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var3 != 0.0F) {
            this.lunar$guiPoseStack.rotate((float)Math.toRadians((double)var3));
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.mulPose$v1_21_5(Axis.XP.rotationDegrees(var1));
         this.mulPose$v1_21_5(Axis.YP.rotationDegrees(var2));
         this.mulPose$v1_21_5(Axis.ZP.rotationDegrees(var3));
         if (this.lunar$guiPoseStack != null && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var3 != 0.0F) {
            this.lunar$guiPoseStack.rotate((float)Math.toRadians((double)var3));
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.mulPose$v1_19_3(Axis.XP.rotationDegrees(var1));
         this.mulPose$v1_19_3(Axis.YP.rotationDegrees(var2));
         this.mulPose$v1_19_3(Axis.ZP.rotationDegrees(var3));
      } else {
         this.mulPose$v1_16_1(Vector3f.XP.rotationDegrees(var1));
         this.mulPose$v1_16_1(Vector3f.YP.rotationDegrees(var2));
         this.mulPose$v1_16_1(Vector3f.ZP.rotationDegrees(var3));
      }
   }

   public void bridge$rotate(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.rotate$v26_3(Axis.XP, var1);
         this.rotate$v26_3(Axis.YP, var2);
         this.rotate$v26_3(Axis.ZP, var3);
         if (this.lunar$guiPoseStack != null && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var3 != 0.0F) {
            this.lunar$guiPoseStack.rotate(var3);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.mulPose$v1_21_5(Axis.XP.rotation(var1));
         this.mulPose$v1_21_5(Axis.YP.rotation(var2));
         this.mulPose$v1_21_5(Axis.ZP.rotation(var3));
         if (this.lunar$guiPoseStack != null && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var3 != 0.0F) {
            this.lunar$guiPoseStack.rotate(var3);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.mulPose$v1_19_3(Axis.XP.rotation(var1));
         this.mulPose$v1_19_3(Axis.YP.rotation(var2));
         this.mulPose$v1_19_3(Axis.ZP.rotation(var3));
      } else {
         this.mulPose$v1_16_1(Vector3f.XP.rotation(var1));
         this.mulPose$v1_16_1(Vector3f.YP.rotation(var2));
         this.mulPose$v1_16_1(Vector3f.ZP.rotation(var3));
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$last() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.last();
   }

   public void bridge$mulPose(Quaternionf var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.rotate$v26_3(var1);
         this.lunar$syncMatrix();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.mulPose$v1_21_5(var1);
         this.lunar$syncMatrix();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.mulPose$v1_19_3(var1);
      } else {
         this.mulPose$v1_16_1(new Quaternion(var1.x, var1.y, var1.z, var1.w));
      }
   }

   public void bridge$mulPose(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.mulPose$v1_21_5((org.joml.Matrix4f)var1);
         this.lunar$syncMatrix();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.mulPose$v1_20_5((org.joml.Matrix4f)var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.mulPoseMatrix$v1_19_3((org.joml.Matrix4f)var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.mulPoseMatrix$v1_17_0((Matrix4f)var1);
      } else {
         this.poseStack$v1_16_1.getLast().pose$v1_16_1.multiply((Matrix4f)var1);
      }
   }

   public void bridge$loadIdentity() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.setIdentity$v1_17_0();
         if (this.lunar$guiPoseStack != null) {
            this.lunar$guiPoseStack.identity();
         }
      } else {
         Pose var1 = this.poseStack$v1_16_1.getLast();
         var1.pose$v1_16_1.setIdentity();
         var1.normal$v1_16_1.setIdentity();
      }
   }

   public void bridge$setPose(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      Pose var2 = this.last();
      Pose var3 = (Pose)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         var2.trustedNormals$v1_20_5 = var3.trustedNormals$v1_20_5;
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         var2.pose$v1_19_3.set(var3.pose$v1_19_3);
         var2.normal$v1_19_3.set(var3.normal$v1_19_3);
      } else {
         var2.pose$v1_16_1.setIdentity();
         var2.pose$v1_16_1.multiply(var3.pose$v1_16_1);
         var2.normal$v1_16_1.setIdentity();
         var2.normal$v1_16_1.mul(var3.normal$v1_16_1);
      }
   }

   public boolean bridge$clear() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.poses$v1_21_5.size() == 1 : this.clear$v1_16_1();
   }

   public void bridge$pushPose() {
      this.pushPose();
      if (this.lunar$guiPoseStack != null) {
         this.lunar$guiPoseStack.pushMatrix();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$copy() {
      PoseStack var1 = new PoseStack();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         var1.poses$v1_21_5.clear();
         var1.poses$v1_21_5.addAll(this.poses$v1_21_5);
         var1.lastIndex$v1_21_5 = this.lastIndex$v1_21_5;
      } else {
         var1.poseStack$v1_16_1.addAll(this.poseStack$v1_16_1);
      }

      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
   }

   public void bridge$popPose() {
      this.popPose();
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
      if (this.lunar$guiPoseStack != null && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         org.joml.Matrix4f var1 = this.last().pose$v1_19_3();
         this.lunar$guiPoseStack.set(var1.m00(), var1.m01(), var1.m10(), var1.m11(), var1.m30(), var1.m31());
      }
   }
}
