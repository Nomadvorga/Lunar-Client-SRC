package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import java.util.Random;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher.RenderChunk;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher.RenderChunk.RebuildTask;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 18
)
@RCOORCCHCORROOCRICIICHHOIOROOI(
   absent = {"optifine"}
)
@Mixin({RebuildTask.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public RenderChunk this$1;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @WrapOperation(
      method = {"compile$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/BlockRenderDispatcher;renderBatched$v1_16_1(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/BlockAndTintGetter;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;ZLjava/util/Random;)Z"
      )}
   )
   private boolean lunar$onRebuildBlock$v1_16_1(
      BlockRenderDispatcher var1,
      BlockState var2,
      BlockPos var3,
      BlockAndTintGetter var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      Random var8,
      Operation<Boolean> var9
   ) {
      boolean var10 = (Boolean)var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      if (var10) {
         this.lunar$trackLightLevel(var2, var3, var4);
      }

      return var10;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @WrapOperation(
      method = {"compile$v1_19_pre"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/BlockRenderDispatcher;renderBatched$v1_19_pre(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/BlockAndTintGetter;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;ZLnet/minecraft/util/RandomSource;)V"
      )}
   )
   private void lunar$onRebuildBlock$v1_19(
      BlockRenderDispatcher var1,
      BlockState var2,
      BlockPos var3,
      BlockAndTintGetter var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      RandomSource var8,
      Operation<Void> var9
   ) {
      var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      this.lunar$trackLightLevel(var2, var3, var4);
   }

   @Inject(
      method = {"compile$v1_16_1", "compile$v1_19_pre"},
      at = {@At("HEAD")}
   )
   private void lunar$onRebuild(CallbackInfoReturnable var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CHCRRRHICORRHCHROCHIOHRROIRCRR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOOCRIRRHIICCRRHRCORHCIRRCHHOI();
      if (var2.isEnabled()) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1)
            .bridge$lightOverlayTracker()
            .reset();
      } else {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1)
            .bridge$lightOverlayTracker()
            .clear();
      }
   }

   @Inject(
      method = {"compile$v1_16_1", "compile$v1_19_pre"},
      at = {@At("RETURN")}
   )
   private void lunar$onRebuildPost(CallbackInfoReturnable var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOOCRIRRHIICCRRHRCORHCIRRCHHOI()
         .RHROCRIRICCORHOOORCIROIHOORHCO(true);
   }

   @Unique
   private void lunar$trackLightLevel(BlockState var1, BlockPos var2, BlockAndTintGetter var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CHCRRRHICORRHCHROCHIOHRROIRCRR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOOCRIRRHIICCRRHRCORHCIRRCHHOI();
      if (var4.isEnabled()) {
         BlockPos var5 = var2.offset(Direction.UP.normal);
         boolean var6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 7) {
            var6 = Block.shouldRenderFace$v1_17_0(var1, var3, var2, Direction.UP, var5);
         } else {
            var6 = Block.shouldRenderFace$v1_16_1(var1, var3, var2, Direction.UP);
         }

         if (var6
            && var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var2,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1,
               var3
            )) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1)
               .bridge$lightOverlayTracker();
            var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1.origin,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var5,
               var3.getBrightness(LightLayer.BLOCK, var5),
               var3.getBrightness(LightLayer.SKY, var5)
            );
         }
      }
   }
}
