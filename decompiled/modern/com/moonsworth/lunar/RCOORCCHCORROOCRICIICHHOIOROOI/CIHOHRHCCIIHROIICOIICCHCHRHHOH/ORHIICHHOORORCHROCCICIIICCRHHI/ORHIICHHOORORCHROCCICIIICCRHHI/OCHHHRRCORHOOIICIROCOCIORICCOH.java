package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({GuiRenderer.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"draw$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;getMainRenderTarget$v1_16_1()Lcom/mojang/blaze3d/pipeline/RenderTarget;"
      )}
   )
   private RenderTarget lunar$resolveOutput$v1_21_6(RenderTarget var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         var1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyExpressionValue(
      method = {"draw$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;mainRenderTarget$v26_2()Lcom/mojang/blaze3d/pipeline/RenderTarget;"
      )}
   )
   private RenderTarget lunar$resolveOutput$v26_2(RenderTarget var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         var1
      );
   }

   @Inject(
      method = {"render$v1_21_6", "render$v26_2"},
      at = {@At("RETURN")}
   )
   private void lunar$afterRender(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuTexture var3 = ((RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget()).getDepthTexture$v26_3();
         RenderSystem.getDevice$v26_3().createCommandEncoder().clearDepthTexture(var3, 0.0);
      } else {
         com.mojang.blaze3d.textures.GpuTexture var2 = ((RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .bridge$getMainRenderTarget())
            .getDepthTexture$v1_21_5();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(var2, 0.0);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(var2, 1.0);
         } else {
            RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearDepthTexture(var2, 1.0);
         }
      }
   }
}
