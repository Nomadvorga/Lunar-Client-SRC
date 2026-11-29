package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   private static final int OHCIOHCCCHRCHROIRCCHRHHHIRICII = 786432;
   private final ByteBufferBuilder ORIRRCRCHOIHOIRCCIOOHHCOROHOIC;
   @Nullable
   private static RHCIRCIHHHIORORHORCHCOIHCRHRHR HCRIHIICIHRCHCRHCIROIIRRHHCHRO;
   private double bridge$translationX;
   private double bridge$translationY;
   private double bridge$translationZ;
   private BufferBuilder HICCRHRORHCHHCHRRCCRIHIIRRHHIH = null;

   public static void init() {
      if (HCRIHIICIHRCHCRHCIROIIRRHHCHRO != null) {
         throw new IllegalStateException("Tesselator has already been initialized");
      } else {
         HCRIHIICIHRCHCRHCIROIIRRHHCHRO = new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR HRRCIIICROHOCCIROHORHCIOCRIRHC() {
      if (HCRIHIICIHRCHCRHCIROIIRRHHCHRO == null) {
         throw new IllegalStateException("Tesselator has not been initialized");
      } else {
         return HCRIHIICIHRCHCRHCIROIIRRHHCHRO;
      }
   }

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1) {
      this.ORIRRCRCHOIHOIRCCIOOHHCOROHOIC = new ByteBufferBuilder(var1);
   }

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      this(786432);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   public BufferBuilder RHCIRCIHHHIORORHORCHCOIHCRHRHR(PrimitiveTopology var1, VertexFormat var2) {
      return new BufferBuilder(this.ORIRRCRCHOIHOIRCCIOOHHCOROHOIC, var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public BufferBuilder RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.mojang.renderpearl.api.pipeline.PrimitiveTopology var1, com.mojang.renderpearl.api.vertex.VertexFormat var2
   ) {
      return new BufferBuilder(this.ORIRRCRCHOIHOIRCCIOOHHCOROHOIC, var1, var2);
   }

   public ByteBufferBuilder HIHHHIOCHIRROROORICOHHHCIICIOR() {
      return this.ORIRRCRCHOIHOIRCCIOOHHCOROHOIC;
   }

   public void clear() {
      this.ORIRRCRCHOIHOIRCCIOOHHCOROHOIC.clear();
   }

   @Unique
   private <T extends BufferBuilder & VertexConsumer> T bridge$getBuilder() {
      return (T)this.HICCRHRORHCHHCHRRCCRIHIIRRHHIH;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$pos(float var1, float var2, float var3) {
      double var4 = this.bridge$translationX + (double)var1;
      double var6 = this.bridge$translationY + (double)var2;
      double var8 = this.bridge$translationZ + (double)var3;
      this.bridge$getBuilder().addVertex$v1_21_0((float)var4, (float)var6, (float)var8);
      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$pos(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      float var2,
      float var3,
      float var4
   ) {
      Pose var5 = Pose.newInstance();
      var5.pose$v1_19_3.set((Matrix4f)var1);
      ((VertexConsumer)this.bridge$getBuilder()).addVertex$v1_21_0(var5, var2, var3, var4);
      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$normal(float var1, float var2, float var3) {
      this.bridge$getBuilder().setNormal$v1_21_0(var1, var2, var3);
      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$normal(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      float var2,
      float var3,
      float var4
   ) {
      Pose var5 = Pose.newInstance();
      var5.normal$v1_19_3.set((Matrix3f)var1);
      ((VertexConsumer)this.bridge$getBuilder()).setNormal$v1_21_0(var5, var2, var3, var4);
      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$color(float var1, float var2, float var3, float var4) {
      ((VertexConsumer)this.bridge$getBuilder()).setColor$v1_21_0(var1, var2, var3, var4);
      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$uv(float var1, float var2) {
      this.bridge$getBuilder().setUv$v1_21_0(var1, var2);
      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$lightmap(int var1) {
      this.bridge$getBuilder().setLight$v1_21_0(var1);
      return this;
   }

   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$endVertex() {
      return this;
   }

   public void bridge$end() {
      throw new CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   public boolean bridge$isDrawing() {
      return this.bridge$getBuilder().building;
   }

   public void bridge$begin(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      ORHIICHHOORORCHROCCICIIICCRHHI var2
   ) {
      this.HICCRHRORHCHHCHRRCCRIHIIRRHHIH = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1), (VertexFormat)var2
      );
   }

   public void bridge$setTranslation(double var1, double var3, double var5) {
      this.bridge$translationX = var1;
      this.bridge$translationY = var3;
      this.bridge$translationZ = var5;
   }
}
