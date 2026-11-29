package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.SectionBufferBuilderPack;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.model.BlockModelPart;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.client.renderer.chunk.SectionCompiler.Results;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.BarrierBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 24
)
@Mixin({SectionCompiler.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract BufferBuilder getOrBeginLayer$v1_21_6(Map<ChunkSectionLayer, BufferBuilder> var1, SectionBufferBuilderPack var2, ChunkSectionLayer var3);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @WrapOperation(
      method = {"compile"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/BlockRenderDispatcher;renderBatched$v1_19_pre(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/BlockAndTintGetter;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;ZLnet/minecraft/util/RandomSource;)V"
      )}
   )
   private void lunar$onRebuild$v1_19(
      BlockRenderDispatcher var1,
      BlockState var2,
      BlockPos var3,
      BlockAndTintGetter var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      RandomSource var8,
      Operation<Void> var9,
      @Local(ordinal = 0) Results var10,
      @Local(argsOnly = true) SectionPos var11
   ) {
      var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      this.lunar$trackLightLevel(var2, var4, var3, var10, var11);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 35
   )
   @WrapOperation(
      method = {"compile"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/BlockRenderDispatcher;renderBatched$v1_21_5(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/BlockAndTintGetter;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;ZLjava/util/List;)V"
      )}
   )
   private void lunar$onRebuild$v1_21_5(
      BlockRenderDispatcher var1,
      BlockState var2,
      BlockPos var3,
      BlockAndTintGetter var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      List<BlockModelPart> var8,
      Operation<Void> var9,
      @Local(ordinal = 0) Results var10,
      @Local(argsOnly = true) SectionPos var11
   ) {
      var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      this.lunar$trackLightLevel(var2, var4, var3, var10, var11);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"compile"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/ModelBlockRenderer;tesselateBlock$v26_1(Lnet/minecraft/client/renderer/block/BlockQuadOutput;FFFLnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/client/renderer/block/dispatch/BlockStateModel;J)V"
      )}
   )
   private void lunar$onRebuild$v1_26(
      ModelBlockRenderer var1,
      BlockQuadOutput var2,
      float var3,
      float var4,
      float var5,
      net.minecraft.client.renderer.block.BlockAndTintGetter var6,
      BlockPos var7,
      BlockState var8,
      BlockStateModel var9,
      long var10,
      Operation<Void> var12,
      @Local(ordinal = 0) Results var13,
      @Local(argsOnly = true) SectionPos var14
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
      this.lunar$trackLightLevel(var8, var6, var7, var13, var14);
   }

   @Unique
   private void lunar$trackLightLevel(BlockState var1, Object var2, BlockPos var3, Results var4, SectionPos var5) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var4)
         .bridge$lightOverlayTracker();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CHCRRRHICORRHCHROCHIOHRROIRCRR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOOCRIRRHIICCRRHRCORHCIRRCHHOI();
      if (!var7.isEnabled()) {
         var6.clear();
      } else {
         BlockGetter var8 = (BlockGetter)var2;
         BlockPos var9 = var3.offset(Direction.UP.normal);
         boolean var10;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 25) {
            var10 = Block.shouldRenderFace$v1_21_2(var1, var8.getBlockState(var9), Direction.UP);
         } else {
            var10 = Block.shouldRenderFace$v1_17_0(var1, var8, var3, Direction.UP, var9);
         }

         if (var10
            && var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var3,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1,
               var8
            )) {
            int var11;
            int var12;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               BlockAndLightGetter var13 = (BlockAndLightGetter)var2;
               var11 = var13.getBrightness(LightLayer.BLOCK, var9);
               var12 = var13.getBrightness(LightLayer.SKY, var9);
            } else {
               BlockAndTintGetter var14 = (BlockAndTintGetter)var2;
               var11 = var14.getBrightness(LightLayer.BLOCK, var9);
               var12 = var14.getBrightness(LightLayer.SKY, var9);
            }

            var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var5.origin(),
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var9,
               var11,
               var12
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyArgs(
      method = {"compile"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/ModelBlockRenderer;tesselateBlock$v26_1(Lnet/minecraft/client/renderer/block/BlockQuadOutput;FFFLnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/client/renderer/block/dispatch/BlockStateModel;J)V"
      )}
   )
   private void lunar$clearGlassHook$v26_1(Args var1, @Local(argsOnly = true) SectionBufferBuilderPack var2, @Local Map<ChunkSectionLayer, BufferBuilder> var3) {
      BlockState var4 = (BlockState)var1.get(6);
      if (lunar$doTranslucent(var4)) {
         var1.set(0, (BlockQuadOutput)(var3x, var4x, var5, var6, var7) -> {
            BufferBuilder var8 = this.getOrBeginLayer$v1_21_6(var3, var2, ChunkSectionLayer.TRANSLUCENT);
            ((VertexConsumer)var8).putBlockBakedQuad$v26_1(var3x, var4x, var5, var6, var7);
         });
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private static boolean lunar$doTranslucent(BlockState var0) {
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (!var1.CIHHCIHOCCIIHICHOHIOOHOOCHCIRR() || !(var0.getBlock() instanceof StainedGlassBlock) && !(var0.getBlock() instanceof StainedGlassPaneBlock)) {
         return !var1.HHHOOIICIIIIHOOORIHIOCHCHCCOHO()
               || var0.getBlock() != Blocks.GLASS && var0.getBlock() != Blocks.GLASS_PANE && var0.getBlock() != Blocks.TINTED_GLASS$v1_17_0
            ? var1.HIHCHHHOCIRHIIROCRRCIHICHHRCCC() && var0.getBlock() instanceof BarrierBlock
            : true;
      } else {
         return true;
      }
   }
}
