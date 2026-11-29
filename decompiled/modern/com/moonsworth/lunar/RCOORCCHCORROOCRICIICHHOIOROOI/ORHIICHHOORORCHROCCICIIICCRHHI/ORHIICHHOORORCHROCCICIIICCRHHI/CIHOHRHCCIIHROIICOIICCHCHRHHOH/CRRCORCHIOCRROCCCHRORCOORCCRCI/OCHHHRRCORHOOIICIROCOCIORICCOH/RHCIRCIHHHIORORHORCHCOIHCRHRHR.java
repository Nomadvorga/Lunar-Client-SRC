package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.ArrowLayer_v1_16_1;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({ArrowLayer_v1_16_1.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"renderStuckItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void lunar$onRender(PoseStack var1, MultiBufferSource var2, int var3, Entity var4, float var5, float var6, float var7, float var8, CallbackInfo var9) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IIIROCOCIIRCORIOOHIOCCRRRRIIIH()) {
         var9.cancel();
      }
   }
}
