package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 28
)
@Mixin({SimpleBakedModel.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Unique
   private static final int lunar$VERTEX_STRIDE = 8;

   @Inject(
      method = {"getQuads$v1_16_1", "getQuads$v1_19_pre"},
      at = {@At("RETURN")}
   )
   private void lunar$lowerFireHeight(CallbackInfoReturnable<List<BakedQuad>> var1, @Local(argsOnly = true) BlockState var2) {
      List var3 = (List)var1.getReturnValue();
      if (var3 != null && !var3.isEmpty() && var2 != null && var2.getBlock() instanceof BaseFireBlock) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         int var5 = var3.size();

         for (int var6 = 0; var6 < var5; var6++) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var4, ((BakedQuad)var3.get(var6)).vertices$v1_16_1, 8
            );
         }
      }
   }
}
