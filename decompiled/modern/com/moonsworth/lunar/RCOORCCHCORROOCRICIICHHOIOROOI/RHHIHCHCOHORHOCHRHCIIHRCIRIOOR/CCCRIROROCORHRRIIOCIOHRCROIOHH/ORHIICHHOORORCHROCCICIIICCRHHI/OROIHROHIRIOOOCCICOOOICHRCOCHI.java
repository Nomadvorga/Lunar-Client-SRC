package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.jetbrains.annotations.NotNull;

public final class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public final ModelPart IIHROCIROIHCHOIRHICCHOCIROCHRO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCRICHCCCIICCCOOCIICHRIRHOHHOC;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         List var3 = CubeListBuilder.create()
            .texOffs(0, 0)
            .addBox(-5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, CubeDeformation.NONE, 1.0F, 1.0F)
            .getCubes()
            .stream()
            .map(var2x -> var2x.bake(var1, var2))
            .collect(Collectors.toList());
         this.IIHROCIROIHCHOIRHICCHOCIROCHRO = new ModelPart(var3, new HashMap());
      } else {
         this.IIHROCIROIHCHOIRHICCHOCIROCHRO = new ModelPart(var1, var2, 0, 0);
         this.IIHROCIROIHCHOIRHICCHOCIROCHRO.addBox$v1_16_1(-5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, 0.0625F);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RRORRIHRORHIOIOCIIRCCHORHHIHCO() {
      if (this.HCRICHCCCIICCCOOCIICHRIRHOHHOC == null) {
         this.HCRICHCCCIICCCOOCIICHRIRHOHHOC = new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IIHROCIROIHCHOIRHICCHOCIROCHRO);
      }

      return this.HCRICHCCCIICCCOOCIICHRIRHOHHOC;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ModelPart var1, PoseStack var2, MultiBufferSource var3, int var4, int var5, UUID var6, RROHRHCCHOHRRRCIOHHIICIRHRICCC var7
   ) {
      if (var1 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.xScale$v1_19_pre = var1.xScale$v1_19_pre;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.yScale$v1_19_pre = var1.yScale$v1_19_pre;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.zScale$v1_19_pre = var1.zScale$v1_19_pre;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.xRot = var1.xRot;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.yRot = var1.yRot;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.zRot = var1.zRot;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.x = var1.x;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.y = var1.y;
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.z = var1.z;
         } else {
            this.IIHROCIROIHCHOIRHICCHOCIROCHRO.copyFrom$v1_16_1(var1);
         }
      }

      IOIRIHROHRCHIICHIOHOIOCRCIIHOO();
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IOCCICOCIIROOHCOIIHROCHHOHOIOC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var3
            ),
            var2x -> RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IIHROCIROIHCHOIRHICCHOCIROCHRO, var2, var2x),
            var6,
            var7
         );
      RenderType var8 = (RenderType)RCOORCCHCORROOCRICIICHHOIOROOI.HIOIIOOHHRIOHRRIOHORHOHCIORHCI.get(var7);
      VertexConsumer var9 = var3.getBuffer$v1_16_1(var8);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .CIRICHOIRHOIHICCHOHCRIOHORROOH()
            .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
      }

      this.IIHROCIROIHCHOIRHICCHOCIROCHRO.render(var2, var9, var4, var5);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, float var2, RROHRHCCHOHRRRCIOHHIICIRHRICCC var3, UUID var4) {
      CCCRIROROCORHRRIIOCIOHRCROIOHH var5 = var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR();
      this.IIHROCIROIHCHOIRHICCHOCIROCHRO.xRot = 0.0F;
      this.IIHROCIROIHCHOIRHICCHOCIROCHRO.yRot = 0.0F;
      this.IIHROCIROIHCHOIRHICCHOCIROCHRO.zRot = 0.0F;
      this.IIHROCIROIHCHOIRHICCHOCIROCHRO.x = 0.0F;
      this.IIHROCIROIHCHOIRHICCHOCIROCHRO.y = 0.0F;
      this.IIHROCIROIHCHOIRHICCHOCIROCHRO.z = 0.0F;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         this.IIHROCIROIHCHOIRHICCHOCIROCHRO.xScale$v1_19_pre = 1.0F;
         this.IIHROCIROIHCHOIRHICCHOCIROCHRO.yScale$v1_19_pre = 1.0F;
         this.IIHROCIROIHCHOIRHICCHOCIROCHRO.zScale$v1_19_pre = 1.0F;
      }

      IOIRIHROHRCHIICHIOHOIOCRCIIHOO();
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IOCCICOCIIROOHCOIIHROCHHOHOIOC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1),
            var2x -> RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IIHROCIROIHCHOIRHICCHOCIROCHRO, (PoseStack)var5, var2x),
            var4,
            var3
         );
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var6 = RCOORCCHCORROOCRICIICHHOIOROOI.HIOIIOOHHRIOHRRIOHORHOHCIORHCI.get(var3);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO()
         .CIHOHRHCCIIHROIICOIICCHCHRHHOH(var6)
         .orElseThrow();
      this.IIHROCIROIHCHOIRHICCHOCIROCHRO
         .render(
            (PoseStack)var5,
            (VertexConsumer)var7,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR(),
            OverlayTexture.NO_OVERLAY
         );
      var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().ORHIICHHOORORCHROCCICIIICCRHHI(var6);
   }

   public void OOCOOOCOORRHIRHOROOCHIOIROCHOC() {
      IOIRIHROHRCHIICHIOHOIOCRCIIHOO();
   }

   public static void IOIRIHROHRCHIICHIOHOIOCRCIIHOO() {
      if (com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHCIIOCRIHHOIROOHHRCCIIRCOOIIO()
         )
       {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOHCRHHCIHIOROICRIIRCORRHOHCCR
               .set(RenderSystem.getModelViewStack$v1_20_5());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOHCRHHCIHIOROICRIIRCORRHOHCCR
               .set(RenderSystem.getModelViewStack$v1_17_0().last().pose$v1_19_3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOHCRHHCIHIOROICRIIRCORRHOHCCR
               .set(
                  ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.getModelViewStack$v1_17_0()
                        .last()
                        .pose$v1_16_1)
                     .bridge$toJoml()
               );
            com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOHCRHHCIHIOROICRIIRCORRHOHCCR
               .transpose();
         } else {
            com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOHCRHHCIHIOROICRIIRCORRHOHCCR
               .set(GlStateManager.MATRIX_BUFFER$v1_16_1);
         }
      }
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ModelPart var0, PoseStack var1, ORHIICHHOORORCHROCCICIIICCRHHI var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.hasModule("sodium")) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, OROIHROHIRIOOOCCICOOOICHRCOCHI(var2));
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 24) {
            var0.render$v1_16_1(var1, OROIHROHIRIOOOCCICOOOICHRCOCHI(var2), 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            var0.render$v1_21_0(var1, OROIHROHIRIOOOCCICOOOICHRCOCHI(var2), 0, 0, 0);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 23
   )
   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ModelPart var0, PoseStack var1, VertexConsumer var2) {
      if (var0.visible && (!var0.cubes$v1_17_0.isEmpty() || !var0.children$v1_17_0.isEmpty())) {
         var1.pushPose();
         var0.translateAndRotate(var1);
         if (!var0.skipDraw$v1_19_pre) {
            for (Cube var4 : var0.cubes$v1_17_0) {
               var4.compile$v1_17_0(var1.last(), var2, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
            }
         }

         for (ModelPart var6 : var0.children$v1_17_0.values()) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var1, var2);
         }

         var1.popPose();
      }
   }

   public static VertexConsumer OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      final com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0
      );
      return new VertexConsumer() {
         public VertexConsumer vertex$v1_16_1(double var1x, double var3, double var5) {
            var1.RIRRCHOIOCHORHCHRROCHHRORCRCRO();
            var1.COCRRIIORICRHHIIIIORHRCHRIOCHR((float)var1x, (float)var3, (float)var5);
            return this;
         }

         public VertexConsumer color$v1_16_1(int var1x, int var2, int var3, int var4) {
            return this;
         }

         public VertexConsumer uv$v1_16_1(float var1x, float var2) {
            var1.CIRIOCHRORICRCHOICCHCOICRCHIIR(var1x, var2);
            return this;
         }

         public VertexConsumer overlayCoords$v1_16_1(int var1x, int var2) {
            return this;
         }

         public VertexConsumer uv2$v1_16_1(int var1x, int var2) {
            return this;
         }

         public VertexConsumer normal$v1_16_1(float var1x, float var2, float var3) {
            var1.HCCOHCHROCCHIOOHCORCHCOORICRIO(var1x, var2, var3);
            return this;
         }

         public void endVertex$v1_16_1() {
         }

         public void defaultColor$v1_17_0(int var1x, int var2, int var3, int var4) {
         }

         public void unsetDefaultColor$v1_17_0() {
         }

         public VertexConsumer addVertex$v1_21_0(float var1x, float var2, float var3) {
            var1.RIRRCHOIOCHORHCHRROCHHRORCRCRO();
            var1.COCRRIIORICRHHIIIIORHRCHRIOCHR(var1x, var2, var3);
            return this;
         }

         public VertexConsumer setColor$v1_21_0(int var1x, int var2, int var3, int var4) {
            return this;
         }

         public VertexConsumer setUv$v1_21_0(float var1x, float var2) {
            var1.CIRIOCHRORICRCHOICCHCOICRCHIIR(var1x, var2);
            return this;
         }

         public VertexConsumer setUv1$v1_21_0(int var1x, int var2) {
            return this;
         }

         public VertexConsumer setUv2$v1_21_0(int var1x, int var2) {
            return this;
         }

         public VertexConsumer setUv3$v26_3(float var1x, float var2) {
            return this;
         }

         public VertexConsumer setNormal$v1_21_0(float var1x, float var2, float var3) {
            var1.HCCOHCHROCCHIOOHCORCHCOORICRIO(var1x, var2, var3);
            return this;
         }

         public VertexConsumer setColor$v1_21_0(int var1x) {
            return this;
         }

         public VertexConsumer setLineWidth$v1_21_11(float var1x) {
            return this;
         }
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends PlayerCapeModel {
      private final ModelPart ICCRIHIICOHOCCRCIROOIHICOIRCHH;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(ModelPart var1) {
         super(Minecraft.getInstance().modelManager$v1_19_3.entityModelSet$v1_21_4.bakeLayer(ModelLayers.PLAYER_CAPE$v1_21_2));
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH = var1;
         this.body.children$v1_17_0.remove("cape");
         this.body.children$v1_17_0.put("cape", var1);
      }

      public void renderToBuffer(@NotNull PoseStack var1, @NotNull VertexConsumer var2, int var3, int var4, int var5) {
         this.IIRICOCCRIRCOOCOROIHOCIICHOROI();
         super.root.render$v1_21_0(var1, var2, var3, var4, var5);
      }

      private void IIRICOCCRIRCOOCOROIHOCIICHOROI() {
         ModelPart var1 = this.cape;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.xScale$v1_19_pre = var1.xScale$v1_19_pre;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.yScale$v1_19_pre = var1.yScale$v1_19_pre;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.zScale$v1_19_pre = var1.zScale$v1_19_pre;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.xRot = var1.xRot;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.yRot = var1.yRot;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.zRot = var1.zRot;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.x = var1.x;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.y = var1.y;
         this.ICCRIHIICOHOCCRCIROOIHICOIRCHH.z = var1.z;
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         AvatarRenderState var1,
         PoseStack var2,
         Pose var3,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4
      ) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var4));
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         AvatarRenderState var1,
         PoseStack var2,
         Pose var3,
         com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
      ) {
         OROIHROHIRIOOOCCICOOOICHRCOCHI.IOIRIHROHRCHIICHIOHOIOCRCIIHOO();
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IOCCICOCIIROOHCOIIHROCHHOHOIOC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var4,
               var4x -> {
                  var2.pushPose();
                  var2.last().set$v1_21_5(var3);
                  this.setupAnim(var1);
                  this.IIRICOCCRIRCOOCOROIHOCIICHOROI();
                  OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(super.root, var2, var4x);
                  var2.popPose();
               },
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
            );
      }
   }
}
