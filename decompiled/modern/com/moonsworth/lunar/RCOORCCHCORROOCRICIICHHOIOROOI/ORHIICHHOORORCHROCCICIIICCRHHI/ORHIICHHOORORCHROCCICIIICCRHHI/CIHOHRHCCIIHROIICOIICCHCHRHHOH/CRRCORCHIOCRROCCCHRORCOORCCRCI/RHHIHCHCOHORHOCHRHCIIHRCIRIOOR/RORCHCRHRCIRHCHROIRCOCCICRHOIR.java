package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.feature.MovingBlockFeatureRenderer;
import net.minecraft.client.renderer.feature.MovingBlockFeatureRenderer.Submit;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.world.level.block.BarrierBlock;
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
   min = 39
)
@Mixin({MovingBlockFeatureRenderer.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @Shadow
   public PoseStack poseStack;

   @Shadow
   public abstract void putBakedQuad(PoseStack var1, float var2, float var3, float var4, BakedQuad var5, QuadInstance var6, ChunkSectionLayer var7, int var8);

   @ModifyArgs(
      method = {"buildGroup"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/ModelBlockRenderer;tesselateBlock$v26_1(Lnet/minecraft/client/renderer/block/BlockQuadOutput;FFFLnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/client/renderer/block/dispatch/BlockStateModel;J)V"
      )}
   )
   private void lunar$clearGlassHook$v26_2(Args var1, @Local Submit var2) {
      BlockState var3 = (BlockState)var1.get(6);
      if (lunar$doTranslucent(var3)) {
         var1.set(
            0,
            (BlockQuadOutput)(var2x, var3x, var4, var5, var6) -> this.putBakedQuad(
                  this.poseStack, var2x, var3x, var4, var5, var6, ChunkSectionLayer.TRANSLUCENT, var2.outlineColor()
               )
         );
      }
   }

   @Unique
   private static boolean lunar$doTranslucent(BlockState var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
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
