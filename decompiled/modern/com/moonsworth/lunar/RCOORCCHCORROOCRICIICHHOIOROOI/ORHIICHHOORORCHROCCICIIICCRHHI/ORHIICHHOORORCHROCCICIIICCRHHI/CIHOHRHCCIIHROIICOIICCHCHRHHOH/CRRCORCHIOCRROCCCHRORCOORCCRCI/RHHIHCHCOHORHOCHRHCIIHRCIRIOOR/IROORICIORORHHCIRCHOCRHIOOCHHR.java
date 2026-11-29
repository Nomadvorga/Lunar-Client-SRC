package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer.Group;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({Group.class})
public class IROORICIORORHHCIRCHOCRHIOOCHHR {
   @Shadow
   public RenderType lastRenderType;

   @Inject(
      method = {"getVertexBuilder"},
      at = {@At("HEAD")}
   )
   private void lunar$renderTargetAware(RenderType var1, CallbackInfoReturnable<VertexConsumer> var2) {
      if (this.lastRenderType != null
         && this.lastRenderType == var1
         && this.lastRenderType.canConsolidateConsecutiveGeometry()
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget()
            != Minecraft.getInstance().gameRenderer.mainRenderTarget$v26_2) {
         this.lastRenderType = null;
      }
   }
}
