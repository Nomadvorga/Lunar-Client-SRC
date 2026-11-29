package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Matrix3f;
import com.mojang.math.Matrix4f;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.util.ARGB;
import net.minecraft.util.FastColor;
import net.minecraft.util.FastColor.ARGB32;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({VertexConsumer.class})
public interface RORCHCRHRCIRHCHROIRCOCCICRHOIR
   extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI {
   @Shadow
   VertexConsumer vertex$v1_16_1(double var1, double var3, double var5);

   @Shadow
   VertexConsumer color$v1_16_1(int var1, int var2, int var3, int var4);

   @Shadow
   VertexConsumer uv$v1_16_1(float var1, float var2);

   @Shadow
   VertexConsumer uv2$v1_16_1(int var1, int var2);

   @Shadow
   VertexConsumer overlayCoords$v1_16_1(int var1, int var2);

   @Shadow
   VertexConsumer normal$v1_16_1(float var1, float var2, float var3);

   @Shadow
   void endVertex$v1_16_1();

   @Shadow
   void vertex$v1_16_1(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      float var12,
      float var13,
      float var14
   );

   @Shadow
   VertexConsumer vertex$v1_16_1(Matrix4f var1, float var2, float var3, float var4);

   @Shadow
   VertexConsumer vertex$v1_19_3(org.joml.Matrix4f var1, float var2, float var3, float var4);

   @Shadow
   VertexConsumer normal$v1_16_1(Matrix3f var1, float var2, float var3, float var4);

   @Shadow
   VertexConsumer normal$v1_19_3(org.joml.Matrix3f var1, float var2, float var3, float var4);

   @Shadow
   VertexConsumer normal$v1_20_5(Pose var1, float var2, float var3, float var4);

   @Shadow
   VertexConsumer setUv$v1_21_0(float var1, float var2);

   @Shadow
   VertexConsumer setUv1$v1_21_0(int var1, int var2);

   @Shadow
   VertexConsumer setUv2$v1_21_0(int var1, int var2);

   @Shadow
   VertexConsumer setNormal$v1_21_0(float var1, float var2, float var3);

   @Shadow
   VertexConsumer addVertex$v1_21_0(org.joml.Matrix4f var1, float var2, float var3, float var4);

   @Shadow
   VertexConsumer setNormal$v1_21_0(Pose var1, float var2, float var3, float var4);

   @Shadow
   void addVertex$v1_21_0(float var1, float var2, float var3, int var4, float var5, float var6, int var7, int var8, float var9, float var10, float var11);

   @Shadow
   VertexConsumer addVertex$v1_21_0(float var1, float var2, float var3);

   @Shadow
   VertexConsumer setColor$v1_21_0(int var1, int var2, int var3, int var4);

   @Shadow
   VertexConsumer addVertex$v1_21_11(Matrix4fc var1, float var2, float var3, float var4);

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$vertex(
      double var1, double var3, double var5
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.addVertex$v1_21_0((float)var1, (float)var3, (float)var5);
      } else {
         this.vertex$v1_16_1(var1, var3, var5);
      }

      return this;
   }

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$color(
      int var1, int var2, int var3, int var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.setColor$v1_21_0(var1, var2, var3, var4);
      } else {
         this.color$v1_16_1(var1, var2, var3, var4);
      }

      return this;
   }

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$uv(
      float var1, float var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.setUv$v1_21_0(var1, var2);
      } else {
         this.uv$v1_16_1(var1, var2);
      }

      return this;
   }

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$overlayCoords(
      int var1, int var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.setUv1$v1_21_0(var1, var2);
      } else {
         this.overlayCoords$v1_16_1(var1, var2);
      }

      return this;
   }

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$uv2(
      int var1, int var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.setUv2$v1_21_0(var1, var2);
      } else {
         this.uv2$v1_16_1(var1, var2);
      }

      return this;
   }

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$normal(
      float var1, float var2, float var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.setNormal$v1_21_0(var1, var2, var3);
      } else {
         this.normal$v1_16_1(var1, var2, var3);
      }

      return this;
   }

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$vertex(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      float var2,
      float var3,
      float var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.addVertex$v1_21_11((org.joml.Matrix4f)var1, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.addVertex$v1_21_0((org.joml.Matrix4f)var1, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.vertex$v1_19_3((org.joml.Matrix4f)var1, var2, var3, var4);
      } else {
         this.vertex$v1_16_1((Matrix4f)var1, var2, var3, var4);
      }

      return this;
   }

   default com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$normal(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      float var2,
      float var3,
      float var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         Pose var5 = new Pose();
         ((RCOORCCHCORROOCRICIICHHOIOROOI)var5).bridge$setNormal$v1_19_3((org.joml.Matrix3f)var1);
         this.setNormal$v1_21_0(var5, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         Pose var6 = Pose.newInstance$v1_19_3(new org.joml.Matrix4f(), (org.joml.Matrix3f)var1);
         this.setNormal$v1_21_0(var6, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.normal$v1_20_5(Pose.newInstance$v1_19_3(new org.joml.Matrix4f(), (org.joml.Matrix3f)var1), var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.normal$v1_19_3((org.joml.Matrix3f)var1, var2, var3, var4);
      } else {
         this.normal$v1_16_1((Matrix3f)var1, var2, var3, var4);
      }

      return this;
   }

   default void bridge$vertex(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      float var12,
      float var13,
      float var14
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         int var15;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            var15 = ARGB.color(ARGB.as8BitChannel(var7), ARGB.as8BitChannel(var4), ARGB.as8BitChannel(var5), ARGB.as8BitChannel(var6));
         } else {
            var15 = ARGB32.color(
               FastColor.as8BitChannel$v1_20_5(var7),
               FastColor.as8BitChannel$v1_20_5(var4),
               FastColor.as8BitChannel$v1_20_5(var5),
               FastColor.as8BitChannel$v1_20_5(var6)
            );
         }

         this.addVertex$v1_21_0(var1, var2, var3, var15, var8, var9, var10, var11, var12, var13, var14);
      } else {
         this.vertex$v1_16_1(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
      }
   }

   default void bridge$endVertex() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 24) {
         this.endVertex$v1_16_1();
      }
   }
}
