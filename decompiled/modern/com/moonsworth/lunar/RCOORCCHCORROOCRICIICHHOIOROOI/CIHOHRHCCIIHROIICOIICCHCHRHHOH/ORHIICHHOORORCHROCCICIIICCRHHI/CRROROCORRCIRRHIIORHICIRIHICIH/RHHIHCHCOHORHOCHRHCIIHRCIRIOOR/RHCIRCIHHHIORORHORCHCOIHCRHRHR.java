package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeStorage.BlockModelSubmit;
import net.minecraft.client.renderer.SubmitNodeStorage.BlockSubmit;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.feature.BlockFeatureRenderer;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33,
   max = 38
)
@Mixin({BlockFeatureRenderer.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapOperation(
      method = {"render$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/BlockRenderDispatcher;renderSingleBlock(Lnet/minecraft/world/level/block/state/BlockState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
         ordinal = 1
      )}
   )
   private void lunar$setDepthifyBuffer(
      BlockRenderDispatcher var1, BlockState var2, PoseStack var3, MultiBufferSource var4, int var5, int var6, Operation<Void> var7, @Local BlockSubmit var8
   ) {
      if (var4 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var9
         )
       {
         var9.lunar$setDepthifyRenderTypesOnOutlineBufferSource(
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var8).lunar$isGlowWithDepth()
         );
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         var9.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
      } else {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapOperation(
      method = {"render$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;getBuffer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
         ordinal = 0
      )}
   )
   private VertexConsumer lunar$setDepthifyBuffer$1_21_9(
      OutlineBufferSource var1, RenderType var2, Operation<VertexConsumer> var3, @Local BlockModelSubmit var4
   ) {
      VertexConsumer var5;
      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var6
         )
       {
         var6.lunar$setDepthifyRenderTypesOnOutlineBufferSource(
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var4).lunar$isGlowWithDepth()
         );
         var5 = (VertexConsumer)var3.call(new Object[]{var1, var2});
         var6.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
      } else {
         var5 = (VertexConsumer)var3.call(new Object[]{var1, var2});
      }

      return var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"render$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;getBuffer$v1_21_11(Lnet/minecraft/client/renderer/rendertype/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
         ordinal = 0
      )}
   )
   private VertexConsumer lunar$setDepthifyBuffer$1_21_11(
      OutlineBufferSource var1, net.minecraft.client.renderer.rendertype.RenderType var2, Operation<VertexConsumer> var3, @Local BlockModelSubmit var4
   ) {
      VertexConsumer var5;
      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var6
         )
       {
         var6.lunar$setDepthifyRenderTypesOnOutlineBufferSource(
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var4).lunar$isGlowWithDepth()
         );
         var5 = (VertexConsumer)var3.call(new Object[]{var1, var2});
         var6.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
      } else {
         var5 = (VertexConsumer)var3.call(new Object[]{var1, var2});
      }

      return var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"renderBlockModelSubmits$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/BlockFeatureRenderer;putPartQuads$v26_1(Lnet/minecraft/client/renderer/block/dispatch/BlockStateModelPart;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/QuadInstance;[ILcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V"
      )}
   )
   private void lunar$setDepthifyBuffer$26_1(
      BlockStateModelPart var1,
      Pose var2,
      QuadInstance var3,
      int[] var4,
      VertexConsumer var5,
      VertexConsumer var6,
      Operation<Void> var7,
      @Local BlockModelSubmit var8
   ) {
      if (var6 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var9
         )
       {
         var9.lunar$setDepthifyRenderTypesOnOutlineBufferSource(
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var8).lunar$isGlowWithDepth()
         );
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         var9.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
      } else {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }
}
