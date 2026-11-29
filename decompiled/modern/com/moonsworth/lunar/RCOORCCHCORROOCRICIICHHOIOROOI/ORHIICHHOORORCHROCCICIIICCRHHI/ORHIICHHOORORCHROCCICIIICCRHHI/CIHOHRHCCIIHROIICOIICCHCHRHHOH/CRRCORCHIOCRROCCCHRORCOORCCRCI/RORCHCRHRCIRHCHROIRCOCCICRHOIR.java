package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.world.level.block.BarrierBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 35
)
@Mixin({ItemBlockRenderTypes.class})
public class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Inject(
      method = {"getChunkRenderType$v1_16_1"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void lunar$clearGlassHook$v1_16_1(BlockState var0, CallbackInfoReturnable<RenderType> var1) {
      if (lunar$doTranslucent(var0)) {
         var1.setReturnValue(RenderType.translucent$v1_16_1());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"getChunkRenderType$v1_21_6"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void lunar$clearGlassHook$v1_21_6(BlockState var0, CallbackInfoReturnable<ChunkSectionLayer> var1) {
      if (lunar$doTranslucent(var0)) {
         var1.setReturnValue(ChunkSectionLayer.TRANSLUCENT);
      }
   }

   @Unique
   private static boolean lunar$doTranslucent(BlockState var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null) {
         return false;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         if (!var1.CIHHCIHOCCIIHICHOHIOOHOOCHCIRR() || !(var0.getBlock() instanceof StainedGlassBlock) && !(var0.getBlock() instanceof StainedGlassPaneBlock)) {
            return !var1.HHHOOIICIIIIHOOORIHIOCHCHCCOHO()
                  || var0.getBlock() != Blocks.GLASS
                     && var0.getBlock() != Blocks.GLASS_PANE
                     && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8 || var0.getBlock() != Blocks.TINTED_GLASS$v1_17_0)
               ? var1.HIHCHHHOCIRHIIROCRRCIHICHHRCCC() && var0.getBlock() instanceof BarrierBlock
               : true;
         } else {
            return true;
         }
      }
   }
}
