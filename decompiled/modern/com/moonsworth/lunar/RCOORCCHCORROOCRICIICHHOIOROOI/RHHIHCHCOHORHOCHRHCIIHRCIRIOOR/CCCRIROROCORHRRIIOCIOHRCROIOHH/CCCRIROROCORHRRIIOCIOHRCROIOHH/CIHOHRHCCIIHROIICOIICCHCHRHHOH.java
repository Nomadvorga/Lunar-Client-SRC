package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.entity.ItemEntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.ItemEntityRenderer_v1_21_2;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector3d;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private static final Random OHHOOCHRRHHIHRRHCCIIICCHORCIHR = new Random();
   private static final Identifier CHRCCCRRIRROHRIHHOIOOHICCIRRII = Identifier.newInstance("minecraft", "item/splash_potion");
   private static final Identifier HHHOIIHRIRIROICCRCOCRORROCHORC = Identifier.newInstance("minecraft", "item/potion");
   private static final Identifier CCOCRIIICCRIICHCRCOOCHICIOOOHH = Identifier.newInstance("minecraft", "item/lingering_potion");
   private static final Identifier ORRHIIRORHROHIHOHOHOHHROIHOIOO = Identifier.newInstance("minecraft", "item/spawn_egg_overlay");
   private static final Identifier ORCCCHHCRCCRROOIHOIRIOOCCOCIII = Identifier.newInstance("minecraft", "item/firework_star_overlay");
   private static final Identifier RIRCHCCCICRROCRIOHOHHOICHRIROC = Identifier.newInstance("minecraft", "item/tipped_arrow_base");
   private static final Identifier HOHCCCROOHIORCRCOCCICRHIRRHHCO = Identifier.newInstance("minecraft", "item/tipped_arrow_head");
   private static final List<Identifier> IRCHCRCIIRIHRRORRIORCHHHCICHCO = ImmutableList.of(
         Identifier.newInstance("minecraft", "item/leather_helmet_overlay"),
         Identifier.newInstance("minecraft", "item/leather_chestplate_overlay"),
         Identifier.newInstance("minecraft", "item/leather_leggings_overlay"),
         Identifier.newInstance("minecraft", "item/leather_boots_overlay")
      )
      .reverse();

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var3,
      PoseStack var4,
      int var5,
      float var6,
      boolean var7,
      Vector3d var8
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = var3.bridge$getItemState();
      int var10 = var3.bridge$renderCount();
      var4.pushPose();
      float var11;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var11 = var3.bridge$ageInTicks();
      } else {
         var11 = var3.bridge$ageInTicks() + var6;
      }

      float var12;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var12 = Mth.sin$v1_21_11((double)(var11 / 10.0F + var3.bridge$getBobOffset())) * 0.1F + 0.1F;
      } else {
         var12 = Mth.sin$v1_16_1(var11 / 10.0F + var3.bridge$getBobOffset()) * 0.1F + 0.1F;
      }

      var4.translate(0.0, (double)var12, 0.0);

      for (int var13 = 0; var13 < var10; var13++) {
         var4.pushPose();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var13, var7, var8);
         float var14 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3);
         if (var14 > 1.0F) {
            var4.scale(var14, var14, var14);
         }

         if (var9.bridge$getLunarItemType()
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SHIELD
            )
          {
            var4.translate(-0.115, 0.0, 0.0);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            ((ItemStackRenderState)var9)
               .submit$v1_21_9(var4, (SubmitNodeCollector)var1.RRCIHRIIRIIRHHOHCROOIRORCOIHHI().orElseThrow(), var5, OverlayTexture.NO_OVERLAY, 0);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            ItemStackRenderState var15 = (ItemStackRenderState)var3.bridge$getItemState();
            var15.render$v1_21_4(var4, (MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow(), var5, OverlayTexture.NO_OVERLAY);
         } else {
            BakedModel var17 = Minecraft.getInstance().getItemRenderer$v1_16_1().itemModelShaper$v1_16_1.getItemModel((ItemStack)var9);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               ItemEntityRenderer_v1_21_2 var16 = (ItemEntityRenderer_v1_21_2)var2;
               var16.itemRenderer$v1_21_2
                  .render$v1_19_4(
                     (ItemStack)var9,
                     ItemDisplayContext.GROUND,
                     false,
                     var4,
                     (MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow(),
                     var5,
                     OverlayTexture.NO_OVERLAY,
                     var17
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
               ItemEntityRenderer_v1_16_1 var18 = (ItemEntityRenderer_v1_16_1)var2;
               var18.itemRenderer
                  .render$v1_19_4(
                     (ItemStack)var9,
                     ItemDisplayContext.GROUND,
                     false,
                     var4,
                     (MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow(),
                     var5,
                     OverlayTexture.NO_OVERLAY,
                     var17
                  );
            } else {
               ItemEntityRenderer_v1_16_1 var19 = (ItemEntityRenderer_v1_16_1)var2;
               var19.itemRenderer
                  .render$v1_16_1(
                     (ItemStack)var9,
                     TransformType.GROUND,
                     false,
                     var4,
                     (MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow(),
                     var5,
                     OverlayTexture.NO_OVERLAY,
                     var17
                  );
            }
         }

         var4.popPose();
      }

      var4.popPose();
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var3,
      double var4,
      double var6,
      double var8
   ) {
      OHHOOCHRRHHIHRRHCCIIICCHORCIHR.setSeed((long)var3.bridge$renderSeed());
      PoseStack var10 = (PoseStack)var1.HOCOHICHOHIORIOCHOCOHOIRIOIORR();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var11 = var3.bridge$getItemState();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var12 = var11.bridge$getLunarItemType();
      if (var12
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.BLOCK
         || var12
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SKULL
         || var12
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SHIELD
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OIOOIIRHHRCORHCRIIIRICIRHHRHCC()
               .OOOCRORCCIHRHHHHRRRIIORRRIRHIC()
               .get()
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HICIOHHOROCHOCRHOHCCHHOCCIHOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.MODEL
         )
       {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            var2,
            var3,
            var10,
            (Integer)var1.HIOCIIIIORROOROIHOIORRIRRROHOC().orElseThrow(),
            var1.IOHHHIRRHCOHIHRIICIHICHCHHCRIH(),
            false,
            new Vector3d(var4, var6, var8)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            var2,
            var3,
            var10,
            (Integer)var1.HIOCIIIIORROOROIHOIORRIRRROHOC().orElseThrow(),
            var1.IOHHHIRRHCOHIHRIICIHICHCHHCRIH(),
            true,
            new Vector3d(var4, var6, var8)
         );
      } else {
         boolean var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8;
         int var14 = var3.bridge$renderCount();
         float var15;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            var15 = var3.bridge$ageInTicks();
         } else {
            var15 = var3.bridge$ageInTicks() + var1.IOHHHIRRHCOHIHRIICIHICHCHHCRIH();
         }

         float var16 = Mth.sin$v1_16_1(var15 / 10.0F + var3.bridge$getBobOffset()) * 0.1F + 0.1F;
         boolean var17 = var12
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.ARMOR;
         RenderType var18 = (RenderType)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)Minecraft.getInstance()
               .renderBuffers$v1_16_1())
            .bridge$getSpriteItemType(var13);
         VertexConsumer var19 = ((MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow()).getBuffer$v1_16_1(var18);
         var10.pushPose();
         var10.translate(0.0, (double)var16 + 0.1, 0.0);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var20 = var11.bridge$getArmorState();

            for (int var21 = 0; var21 < var14; var21++) {
               var10.pushPose();
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var21);
               float var22 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3);
               var10.scale(var22, var22, var22);
               var10.scale(0.5F, 0.5F, 0.5F);

               for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var26 : var11.bridge$layers()) {
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var27 = var26.bridge$model();
                  if (var27 != null) {
                     Optional var28 = var27.bridge$getParticleTexture();
                     if (var28.isPresent()) {
                        int var29;
                        if (var20 != null && var20.OHIOOCCRHRCOHCCRHICRHCCCOIHHHC()) {
                           var29 = var20.getColor();
                        } else {
                           int[] var30 = var26.bridge$tintLayers();
                           var29 = var30.length > 0 ? var30[0] : 16777215;
                        }

                        int var43 = var29 >> 16 & 0xFF;
                        int var31 = var29 >> 8 & 0xFF;
                        int var32 = var29 & 0xFF;
                        this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19, var10, (TextureAtlasSprite)var28.get(), var43, var31, var32, true);
                     }
                  }
               }

               var10.popPose();
            }
         } else {
            BakedModel var33 = (BakedModel)var3.bridge$getBakedModel();
            TextureAtlasSprite var34 = var33.getParticleIcon();
            int var35 = -1;
            if (var17
               || var12 != null && var12.isAnyPotion()
               || var12
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SPAWN_EGG
               || var12
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.TIPPED_ARROW
               )
             {
               var13 = true;
               var35 = Minecraft.getInstance().itemColors$v1_16_1.getColor((ItemStack)var11, 0);
            }

            int var36 = var35 >> 16 & 0xFF;
            int var37 = var35 >> 8 & 0xFF;
            int var38 = var35 & 0xFF;

            for (int var39 = 0; var39 < var14; var39++) {
               var10.pushPose();
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var39);
               float var40 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3);
               var10.scale(var40, var40, var40);
               var10.scale(0.5F, 0.5F, 0.5F);
               if (this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var11)) {
                  TextureAtlasSprite var41 = (TextureAtlasSprite)Minecraft.getInstance()
                     .getTextureAtlas$v1_16_1(TextureAtlas.LOCATION_BLOCKS)
                     .apply(Objects.requireNonNull(this.RCOORCCHCORROOCRICIICHHOIOROOI(var11)));
                  int var42 = Minecraft.getInstance().itemColors$v1_16_1.getColor((ItemStack)var3.bridge$getItemState(), 1);
                  int var44 = var42 >> 16 & 0xFF;
                  int var45 = var42 >> 8 & 0xFF;
                  int var46 = var42 & 0xFF;
                  this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19, var10, var41, var44, var45, var46, true);
               }

               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19, var10, var34, var36, var37, var38, var13);
               var10.popPose();
            }
         }

         var10.popPose();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(VertexConsumer var1, PoseStack var2, TextureAtlasSprite var3, int var4, int var5, int var6, boolean var7) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         Matrix4f var8 = var2.last().pose$v1_19_3();
         var1.addVertex$v1_21_0(var8, -0.5F, -0.25F, 0.0F)
            .setColor$v1_21_0(var4, var5, var6, 255)
            .setUv$v1_21_0(var3.getU0(), var3.getV1())
            .setNormal$v1_21_0(0.0F, 0.0F, 1.0F);
         var1.addVertex$v1_21_0(var8, 0.5F, -0.25F, 0.0F)
            .setColor$v1_21_0(var4, var5, var6, 255)
            .setUv$v1_21_0(var3.getU1(), var3.getV1())
            .setNormal$v1_21_0(0.0F, 0.0F, 1.0F);
         var1.addVertex$v1_21_0(var8, 0.5F, 0.75F, 0.0F)
            .setColor$v1_21_0(var4, var5, var6, 255)
            .setUv$v1_21_0(var3.getU1(), var3.getV0())
            .setNormal$v1_21_0(0.0F, 0.0F, 1.0F);
         var1.addVertex$v1_21_0(var8, -0.5F, 0.75F, 0.0F)
            .setColor$v1_21_0(var4, var5, var6, 255)
            .setUv$v1_21_0(var3.getU0(), var3.getV0())
            .setNormal$v1_21_0(0.0F, 0.0F, 1.0F);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Matrix4f var9 = var2.last().pose$v1_19_3();
         var1.vertex$v1_19_3(var9, -0.5F, -0.25F, 0.0F)
            .uv$v1_16_1(var3.getU0(), var3.getV1())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
         var1.vertex$v1_19_3(var9, 0.5F, -0.25F, 0.0F)
            .uv$v1_16_1(var3.getU1(), var3.getV1())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
         var1.vertex$v1_19_3(var9, 0.5F, 0.75F, 0.0F)
            .uv$v1_16_1(var3.getU1(), var3.getV0())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
         var1.vertex$v1_19_3(var9, -0.5F, 0.75F, 0.0F)
            .uv$v1_16_1(var3.getU0(), var3.getV0())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         com.mojang.math.Matrix4f var10 = var2.last().pose$v1_16_1();
         var1.vertex$v1_16_1(var10, -0.5F, -0.25F, 0.0F)
            .uv$v1_16_1(var3.getU0(), var3.getV1())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
         var1.vertex$v1_16_1(var10, 0.5F, -0.25F, 0.0F)
            .uv$v1_16_1(var3.getU1(), var3.getV1())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
         var1.vertex$v1_16_1(var10, 0.5F, 0.75F, 0.0F)
            .uv$v1_16_1(var3.getU1(), var3.getV0())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
         var1.vertex$v1_16_1(var10, -0.5F, 0.75F, 0.0F)
            .uv$v1_16_1(var3.getU0(), var3.getV0())
            .color$v1_16_1(var4, var5, var6, 255)
            .normal$v1_16_1(0.0F, 0.0F, 1.0F)
            .endVertex$v1_16_1();
      } else {
         com.mojang.math.Matrix4f var11 = var2.last().pose$v1_16_1();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.vertex$v1_16_1(var11, -0.5F, -0.25F, 0.0F).uv$v1_16_1(var3.getU0(), var3.getV1()), var4, var5, var6, var7)
            .normal$v1_16_1(0.0F, 1.0F, 0.0F)
            .endVertex$v1_16_1();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.vertex$v1_16_1(var11, 0.5F, -0.25F, 0.0F).uv$v1_16_1(var3.getU1(), var3.getV1()), var4, var5, var6, var7)
            .normal$v1_16_1(0.0F, 1.0F, 0.0F)
            .endVertex$v1_16_1();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.vertex$v1_16_1(var11, 0.5F, 0.75F, 0.0F).uv$v1_16_1(var3.getU1(), var3.getV0()), var4, var5, var6, var7)
            .normal$v1_16_1(0.0F, 1.0F, 0.0F)
            .endVertex$v1_16_1();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.vertex$v1_16_1(var11, -0.5F, 0.75F, 0.0F).uv$v1_16_1(var3.getU0(), var3.getV0()), var4, var5, var6, var7)
            .normal$v1_16_1(0.0F, 1.0F, 0.0F)
            .endVertex$v1_16_1();
      }
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(PoseStack var1, int var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, false, null);
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(PoseStack var1, int var2, boolean var3, Vector3d var4) {
      if (var2 > 0) {
         float var5 = (OHHOOCHRRHHIHRRHCCIIICCHORCIHR.nextFloat() * 2.0F - 1.0F) * 0.3F;
         float var6 = (OHHOOCHRRHHIHRRHCCIIICCHORCIHR.nextFloat() * 2.0F - 1.0F) * 0.3F;
         float var7 = (OHHOOCHRRHHIHRRHCCIIICCHORCIHR.nextFloat() * 2.0F - 1.0F) * 0.3F;
         var1.translate((double)var5, (double)var6, (double)var7);
      }

      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
      if (var3) {
         Vector3d var15 = var4.normalize();
         double var17 = Math.sqrt(var15.x * var15.x + var15.z * var15.z);
         double var9 = Math.atan2(var15.y, var17);
         double var11 = Math.atan2(var15.x, var15.z);
         var13.bridge$rotate(0.0F, (float)var11, 0.0F);
         var13.bridge$rotate((float)(-var9), 0.0F, 0.0F);
      } else {
         float var14 = -Minecraft.getInstance().entityRenderDispatcher.camera.xRot;
         float var16 = 180.0F - Minecraft.getInstance().entityRenderDispatcher.camera.yRot;
         var13.bridge$rotateDegrees(0.0F, var16, 0.0F);
         var13.bridge$rotateDegrees(var14, 0.0F, 0.0F);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   private boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var2 = var1.bridge$getLunarItemType();
      if ((var2 == null || !var2.isAnyPotion())
         && var2
            != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SPAWN_EGG
         && var2
            != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.FIREWORK_STAR
         && var2
            != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.TIPPED_ARROW
         )
       {
         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.ARMOR
            )
          {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1)
               .bridge$getItem();
            return var3.bridge$getArmorMaterial()
               == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LEATHER;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   private Identifier RCOORCCHCORROOCRICIICHHOIOROOI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      if (this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1)) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var2 = var1.bridge$getLunarItemType();
         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.POTION
            )
          {
            return HHHOIIHRIRIROICCRCOCRORROCHORC;
         }

         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SPLASH_POTION
            )
          {
            return CHRCCCRRIRROHRIHHOIOOHICCIRRII;
         }

         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.LINGERING_POTION
            )
          {
            return CCOCRIIICCRIICHCRCOOCHICIOOOHH;
         }

         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SPAWN_EGG
            )
          {
            return ORRHIIRORHROHIHOHOHOHHROIHOIOO;
         }

         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.FIREWORK_STAR
            )
          {
            return ORCCCHHCRCCRROOIHOIRIOOCCOCIII;
         }

         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.TIPPED_ARROW
            )
          {
            return RIRCHCCCICRROCRIOHOHHOICHRIROC;
         }

         if (var2
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.ARMOR
            )
          {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1)
               .bridge$getItem();
            return IRCHCRCIIRIHRRORRIORCHHHCICHCO.get(var3.bridge$getArmorIndex());
         }
      }

      return null;
   }

   private VertexConsumer RHCIRCIHHHIORORHORCHCOIHCRHRHR(VertexConsumer var1, int var2, int var3, int var4, boolean var5) {
      if (var5) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
            var1.setColor$v1_21_0(var2, var3, var4, 255);
         } else {
            var1.color$v1_16_1(var2, var3, var4, 255);
         }
      }

      return var1;
   }

   private float RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var2
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC(
                  var1, var2.bridge$getItemState(), true, false
               )
         );
      return var3 == null ? 1.0F : var3.getScale();
   }
}
