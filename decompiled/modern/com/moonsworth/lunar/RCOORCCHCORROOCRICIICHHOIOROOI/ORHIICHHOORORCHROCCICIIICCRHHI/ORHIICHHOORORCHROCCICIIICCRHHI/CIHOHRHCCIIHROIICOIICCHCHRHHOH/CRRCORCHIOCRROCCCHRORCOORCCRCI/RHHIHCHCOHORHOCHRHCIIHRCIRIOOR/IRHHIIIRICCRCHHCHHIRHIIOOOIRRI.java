package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.feature.QuadParticleFeatureRenderer;
import net.minecraft.client.renderer.feature.QuadParticleFeatureRenderer.PreparedGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({QuadParticleFeatureRenderer.class})
public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"executeGroup$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;getDevice$v26_1()Lcom/mojang/blaze3d/systems/GpuDevice_v26_1;"
      )},
      cancellable = true
   )
   private void lunar$skipEmptyGroups$v26_2(CallbackInfo var1, @Local(name = {"group"}) PreparedGroup var2) {
      if (var2.layers().isEmpty()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"executeGroup$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/RenderPass;pushDebugGroup(Ljava/util/function/Supplier;)V"
      )},
      cancellable = true
   )
   private void lunar$skipEmptyGroups$v26_3(CallbackInfo var1, @Local(name = {"group"}) PreparedGroup var2) {
      if (var2.layers().isEmpty()) {
         var1.cancel();
      }
   }
}
