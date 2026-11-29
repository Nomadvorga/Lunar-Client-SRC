package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.ModelBlockRenderer.CommonRenderStorage;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockModelPart;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({ModelBlockRenderer.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @Unique
   private static final int lunar$VERTEX_STRIDE = 8;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @Inject(
      method = {"tesselateWithAO$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$tesselateWithAO$v1_16_1(
      BlockAndTintGetter var1,
      BakedModel var2,
      BlockState var3,
      BlockPos var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      Random var8,
      long var9,
      int var11,
      CallbackInfoReturnable<Boolean> var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var13.isEnabled()
         && var13.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
         && !var13.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
            .contains((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock())) {
         var12.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 28
   )
   @Inject(
      method = {"tesselateWithAO$v1_19_pre"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$tesselateWithAO$v1_19_pre(
      BlockAndTintGetter var1,
      BakedModel var2,
      BlockState var3,
      BlockPos var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      RandomSource var8,
      long var9,
      int var11,
      CallbackInfo var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var13.isEnabled()
         && var13.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
         && !var13.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
            .contains((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock())) {
         var12.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 35
   )
   @Inject(
      method = {"tesselateWithAO$v1_21_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$tesselateWithAO$v1_21_5(
      BlockAndTintGetter var1,
      List<BlockModelPart> var2,
      BlockState var3,
      BlockPos var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      int var8,
      CallbackInfo var9
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var10.isEnabled()
         && var10.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
         && !var10.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
            .contains((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock())) {
         var9.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"tesselateBlock$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$tesselateWithAO$v26_1(
      BlockQuadOutput var1,
      float var2,
      float var3,
      float var4,
      net.minecraft.client.renderer.block.BlockAndTintGetter var5,
      BlockPos var6,
      BlockState var7,
      BlockStateModel var8,
      long var9,
      CallbackInfo var11
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var12.isEnabled()
         && var12.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
         && !var12.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
            .contains((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7.getBlock())) {
         var11.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 35
   )
   @ModifyExpressionValue(
      method = {"putQuadData$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/model/BakedQuad;tintIndex$v1_21_5()I"
      )}
   )
   private int lunar$changeDungeonBlockColorCondition$v1_21_5(int var1, @Local(argsOnly = true) BlockState var2) {
      if (var1 != -1) {
         return var1;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HIRHCCRCHOORCORIHHROORRRIROHCC()
            .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
         return !var3.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()
            ? -1
            : var3.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.getBlock()
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @ModifyArgs(
      method = {"putQuadData$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;putBulkData$v1_20_5(Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/renderer/block/model/BakedQuad;[FFFFF[IIZ)V"
      )}
   )
   private void lunar$changeDungeonBlockColor$v1_21_5(
      Args var1, BlockAndTintGetter var2, BlockState var3, BlockPos var4, VertexConsumer var5, Pose var6, BakedQuad var7, CommonRenderStorage var8, int var9
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (var10.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         int var11 = var10.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock()
         );
         if (var11 != -1) {
            float var12 = (float)(var11 >> 16 & 0xFF) / 255.0F;
            float var13 = (float)(var11 >> 8 & 0xFF) / 255.0F;
            float var14 = (float)(var11 & 0xFF) / 255.0F;
            var1.set(3, var12);
            var1.set(4, var13);
            var1.set(5, var14);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @ModifyArgs(
      method = {"putQuadData$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;putBulkData$v1_21_11(Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/renderer/block/model/BakedQuad;[FFFFF[II)V"
      )}
   )
   private void lunar$changeDungeonBlockColor$v1_21_11(
      Args var1, BlockAndTintGetter var2, BlockState var3, BlockPos var4, VertexConsumer var5, Pose var6, BakedQuad var7, CommonRenderStorage var8, int var9
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (var10.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         int var11 = var10.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock()
         );
         if (var11 != -1) {
            float var12 = (float)(var11 >> 16 & 0xFF) / 255.0F;
            float var13 = (float)(var11 >> 8 & 0xFF) / 255.0F;
            float var14 = (float)(var11 & 0xFF) / 255.0F;
            var1.set(3, var12);
            var1.set(4, var13);
            var1.set(5, var14);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyExpressionValue(
      method = {"putQuadWithTint$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;tintIndex()I"
      )}
   )
   private int lunar$changeDungeonBlockColorCondition$v26_1(int var1, @Local(argsOnly = true) BlockState var2) {
      if (var1 != -1) {
         return var1;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HIRHCCRCHOORCORIHHROORRRIROHCC()
            .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
         if (!var3.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
            return -1;
         } else {
            return var3.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.getBlock()
                  )
                  != -1
               ? 0
               : -1;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"putQuadWithTint$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/ModelBlockRenderer;getTintColor$v26_1(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;I)I"
      )}
   )
   private int lunar$changeDungeonBlockColor$v26_1(
      ModelBlockRenderer var1, net.minecraft.client.renderer.block.BlockAndTintGetter var2, BlockState var3, BlockPos var4, int var5, Operation<Integer> var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (!var7.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         return (Integer)var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         int var8 = var7.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock()
         );
         return var8 == -1 ? (Integer)var6.call(new Object[]{var1, var2, var3, var4, var5}) : var8;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @WrapMethod(
      method = {"tesselateWithoutAO$v1_21_5"}
   )
   private void lunar$lowerFireHeight$v1_21_5(
      BlockAndTintGetter var1,
      List<BlockModelPart> var2,
      BlockState var3,
      BlockPos var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      int var8,
      Operation<Void> var9
   ) {
      if (var3.getBlock() instanceof BaseFireBlock) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         int var11 = var2.size();

         for (int var12 = 0; var12 < var11; var12++) {
            BlockModelPart var13 = (BlockModelPart)var2.get(var12);
            lunar$scaleQuads(var13.getQuads(null), var10);

            for (int var14 = 0; var14 < Direction.VALUES.length; var14++) {
               lunar$scaleQuads(var13.getQuads(Direction.VALUES[var14]), var10);
            }
         }
      }

      var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @Unique
   private static void lunar$scaleQuads(
      List<BakedQuad> var0,
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      if (var0 != null && !var0.isEmpty()) {
         int var2 = var0.size();

         for (int var3 = 0; var3 < var2; var3++) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, ((BakedQuad)var0.get(var3)).vertices$v1_16_1, 8
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapMethod(
      method = {"tesselateWithoutAO$v1_21_5"}
   )
   private void lunar$lowerFireHeight$v1_21_11(
      BlockAndTintGetter var1,
      List<BlockModelPart> var2,
      BlockState var3,
      BlockPos var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      int var8,
      Operation<Void> var9
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var3.getBlock() instanceof BaseFireBlock && var10.OOIOIRICOICOIICORROOOCIRIHRCOC()) {
         ArrayList var11 = new ArrayList();
         ArrayList var12 = new ArrayList();
         int var13 = var2.size();

         for (int var14 = 0; var14 < var13; var14++) {
            BlockModelPart var15 = (BlockModelPart)var2.get(var14);
            (lunar$isTallFirePart(var15) ? var11 : var12).add(var15);
         }

         if (!var12.isEmpty()) {
            var9.call(new Object[]{var1, var12, var3, var4, var5, var6, var7, var8});
         }

         if (!var11.isEmpty()) {
            var5.pushPose();
            var5.scale(1.0F, (Float)var10.CORRHOIHOHICIRRCRRIHORROIOHHRH().get(), 1.0F);
            var9.call(new Object[]{var1, var11, var3, var4, var5, var6, var7, var8});
            var5.popPose();
         }
      } else {
         var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Unique
   private static boolean lunar$isTallFirePart(BlockModelPart var0) {
      float[] var1 = new float[]{Float.MAX_VALUE, Float.MIN_VALUE};
      lunar$computeMinMaxY(var0.getQuads(null), var1);

      for (int var2 = 0; var2 < Direction.VALUES.length; var2++) {
         lunar$computeMinMaxY(var0.getQuads(Direction.VALUES[var2]), var1);
      }

      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
         var1[0], var1[1]
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Unique
   private static void lunar$computeMinMaxY(List<BakedQuad> var0, float[] var1) {
      if (var0 != null) {
         int var2 = var0.size();

         for (int var3 = 0; var3 < var2; var3++) {
            BakedQuad var4 = (BakedQuad)var0.get(var3);

            for (int var5 = 0; var5 < 4; var5++) {
               float var6 = var4.position$v1_21_11(var5).y();
               if (var6 < var1[0]) {
                  var1[0] = var6;
               }

               if (var6 > var1[1]) {
                  var1[1] = var6;
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"tesselateBlock$v26_1"}
   )
   private void lunar$lowerFireHeight$v26_1(
      BlockQuadOutput var1,
      float var2,
      float var3,
      float var4,
      net.minecraft.client.renderer.block.BlockAndTintGetter var5,
      BlockPos var6,
      BlockState var7,
      BlockStateModel var8,
      long var9,
      Operation<Void> var11
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var12.OOIOIRICOICOIICORROOOCIRIHRCOC() && var7.getBlock() instanceof BaseFireBlock) {
         var1 = (var2x, var3x, var4x, var5x, var6x) -> var1.put(var2x, var3x, var4x, lunar$scaleFireQuad(var5x, var12), var6x);
      }

      var11.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private static net.minecraft.client.resources.model.geometry.BakedQuad lunar$scaleFireQuad(
      net.minecraft.client.resources.model.geometry.BakedQuad var0,
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      Vector3fc var2 = var0.position(0);
      Vector3fc var3 = var0.position(1);
      Vector3fc var4 = var0.position(2);
      Vector3fc var5 = var0.position(3);
      float var6 = Math.min(Math.min(var2.y(), var3.y()), Math.min(var4.y(), var5.y()));
      float var7 = Math.max(Math.max(var2.y(), var3.y()), Math.max(var4.y(), var5.y()));
      return !com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
            var6, var7
         )
         ? var0
         : new net.minecraft.client.resources.model.geometry.BakedQuad(
            new Vector3f(
               var2.x(),
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var2.y(), var6
               ),
               var2.z()
            ),
            new Vector3f(
               var3.x(),
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var3.y(), var6
               ),
               var3.z()
            ),
            new Vector3f(
               var4.x(),
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var4.y(), var6
               ),
               var4.z()
            ),
            new Vector3f(
               var5.x(),
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var5.y(), var6
               ),
               var5.z()
            ),
            var0.packedUV(0),
            var0.packedUV(1),
            var0.packedUV(2),
            var0.packedUV(3),
            var0.direction(),
            var0.materialInfo()
         );
   }
}
