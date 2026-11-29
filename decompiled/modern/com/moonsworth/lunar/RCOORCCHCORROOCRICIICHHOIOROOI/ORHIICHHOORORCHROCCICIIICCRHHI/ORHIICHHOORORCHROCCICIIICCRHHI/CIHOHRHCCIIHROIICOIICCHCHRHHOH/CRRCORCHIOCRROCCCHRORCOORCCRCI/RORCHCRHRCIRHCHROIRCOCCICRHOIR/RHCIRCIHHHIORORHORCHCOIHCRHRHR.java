package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.renderer.RenderType.CompositeRenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 34
)
@Mixin(
   value = {CompositeRenderType.class},
   priority = 1001
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @ModifyExpressionValue(
      method = {"draw$v1_21_5", "method_60895"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;outputColorTextureOverride$v1_21_6:Lcom/mojang/blaze3d/textures/GpuTextureView;",
         opcode = 178
      )}
   )
   private GpuTextureView lunar$removePictureInPictureOverrideColor(GpuTextureView var1, @Local RenderTarget var2) {
      return var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? null
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @ModifyExpressionValue(
      method = {"draw$v1_21_5", "method_60895"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;outputDepthTextureOverride$v1_21_6:Lcom/mojang/blaze3d/textures/GpuTextureView;",
         opcode = 178
      )}
   )
   private GpuTextureView lunar$removePictureInPictureOverrideDepth(GpuTextureView var1, @Local RenderTarget var2) {
      return var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? null
         : var1;
   }
}
