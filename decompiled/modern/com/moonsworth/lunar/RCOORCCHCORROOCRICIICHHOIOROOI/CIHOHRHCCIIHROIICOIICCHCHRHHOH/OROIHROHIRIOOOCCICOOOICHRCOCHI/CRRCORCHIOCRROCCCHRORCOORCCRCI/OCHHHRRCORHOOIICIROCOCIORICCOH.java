package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 38
)
@Mixin({Tesselator.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH implements IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   @Final
   @Shadow
   public BufferBuilder builder$v1_16_1;
   @Unique
   private double bridge$translationX;
   @Unique
   private double bridge$translationY;
   @Unique
   private double bridge$translationZ;
   @Unique
   private BufferBuilder bridge$builder$v1_21_0 = null;

   @Shadow
   public abstract void end$v1_16_1();

   @Shadow
   public abstract BufferBuilder begin$v1_21_0(Mode var1, VertexFormat var2);

   @Unique
   private <T extends BufferBuilder & VertexConsumer> T bridge$getBuilder() {
      return (T)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 ? this.bridge$builder$v1_21_0 : this.builder$v1_16_1);
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$pos(float var1, float var2, float var3) {
      double var4 = this.bridge$translationX + (double)var1;
      double var6 = this.bridge$translationY + (double)var2;
      double var8 = this.bridge$translationZ + (double)var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.bridge$getBuilder().addVertex$v1_21_0((float)var4, (float)var6, (float)var8);
      } else {
         ((VertexConsumer)this.bridge$getBuilder()).vertex$v1_16_1(var4, var6, var8);
      }

      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$pos(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      float var2,
      float var3,
      float var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         Pose var5 = Pose.newInstance();
         ((RCOORCCHCORROOCRICIICHHOIOROOI)var5).bridge$setPose$v1_19_3((Matrix4f)var1);
         ((VertexConsumer)this.bridge$getBuilder()).addVertex$v1_21_0(var5, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         ((VertexConsumer)this.bridge$getBuilder()).addVertex$v1_21_0(Pose.newInstance$v1_19_3((Matrix4f)var1, new Matrix3f()), var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         ((VertexConsumer)this.bridge$getBuilder()).vertex$v1_16_1((com.mojang.math.Matrix4f)var1, var2, var3, var4);
      } else {
         ((VertexConsumer)this.bridge$getBuilder()).vertex$v1_19_3((Matrix4f)var1, var2, var3, var4);
      }

      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$normal(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.bridge$getBuilder().setNormal$v1_21_0(var1, var2, var3);
      } else {
         ((VertexConsumer)this.bridge$getBuilder()).normal$v1_16_1(var1, var2, var3);
      }

      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$normal(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      float var2,
      float var3,
      float var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         Pose var5 = Pose.newInstance();
         ((RCOORCCHCORROOCRICIICHHOIOROOI)var5).bridge$setNormal$v1_19_3((Matrix3f)var1);
         ((VertexConsumer)this.bridge$getBuilder()).setNormal$v1_21_0(var5, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         ((VertexConsumer)this.bridge$getBuilder()).setNormal$v1_21_0(Pose.newInstance$v1_19_3(new Matrix4f(), (Matrix3f)var1), var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ((VertexConsumer)this.bridge$getBuilder()).normal$v1_20_5(Pose.newInstance$v1_19_3(new Matrix4f(), (Matrix3f)var1), var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         ((VertexConsumer)this.bridge$getBuilder()).normal$v1_19_3((Matrix3f)var1, var2, var3, var4);
      } else {
         ((VertexConsumer)this.bridge$getBuilder()).normal$v1_16_1((com.mojang.math.Matrix3f)var1, var2, var3, var4);
      }

      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$color(float var1, float var2, float var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         ((VertexConsumer)this.bridge$getBuilder()).setColor$v1_21_0(var1, var2, var3, var4);
      } else {
         ((VertexConsumer)this.bridge$getBuilder()).color$v1_16_1(var1, var2, var3, var4);
      }

      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$uv(float var1, float var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.bridge$getBuilder().setUv$v1_21_0(var1, var2);
      } else {
         ((VertexConsumer)this.bridge$getBuilder()).uv$v1_16_1(var1, var2);
      }

      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$lightmap(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.bridge$getBuilder().setLight$v1_21_0(var1);
      } else {
         ((VertexConsumer)this.bridge$getBuilder()).uv2$v1_16_1(var1);
      }

      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$endVertex() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 24) {
         this.bridge$getBuilder().endVertex$v1_16_1();
      }

      return this;
   }

   public void bridge$end() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         this.end$v1_16_1();
      }

      throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   public boolean bridge$isDrawing() {
      return this.bridge$getBuilder().building;
   }

   public void bridge$begin(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.bridge$builder$v1_21_0 = this.begin$v1_21_0(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1
            ),
            (VertexFormat)var2
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.bridge$getBuilder()
            .begin$v1_17_0(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1
               ),
               (VertexFormat)var2
            );
      } else {
         this.bridge$getBuilder().begin$v1_16_1(var1.getGLMode(false), (VertexFormat)var2);
      }
   }

   public void bridge$setTranslation(double var1, double var3, double var5) {
      this.bridge$translationX = var1;
      this.bridge$translationY = var3;
      this.bridge$translationZ = var5;
   }
}
