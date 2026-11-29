package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeStorage.ModelPartSubmit;
import net.minecraft.client.renderer.feature.ModelPartFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33,
   max = 38
)
@Mixin({ModelPartFeatureRenderer.class})
public class OCHHHRRCORHOOIICIROCOCIORICCOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapOperation(
      method = {"render$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;getBuffer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$setDepthifyBuffer$1_21_9(OutlineBufferSource var1, RenderType var2, Operation<VertexConsumer> var3, @Local ModelPartSubmit var4) {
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
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;getBuffer$v1_21_11(Lnet/minecraft/client/renderer/rendertype/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$setDepthifyBuffer$1_21_11(
      OutlineBufferSource var1, net.minecraft.client.renderer.rendertype.RenderType var2, Operation<VertexConsumer> var3, @Local ModelPartSubmit var4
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
}
