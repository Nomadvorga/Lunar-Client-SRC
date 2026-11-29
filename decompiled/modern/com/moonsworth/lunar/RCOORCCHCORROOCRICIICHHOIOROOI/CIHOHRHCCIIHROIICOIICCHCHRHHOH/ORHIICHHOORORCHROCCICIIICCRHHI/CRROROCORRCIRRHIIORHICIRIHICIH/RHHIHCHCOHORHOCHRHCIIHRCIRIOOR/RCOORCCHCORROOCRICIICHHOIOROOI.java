package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Optional;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer_v26_2;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer_v26_2.Submit;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({ItemFeatureRenderer_v26_2.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @WrapOperation(
      method = {"prepareOutlineSubmit"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderType;outline()Ljava/util/Optional;"
      )}
   )
   private Optional<RenderType> lunar$depthifyItemOutline(RenderType var1, Operation<Optional<RenderType>> var2, @Local(argsOnly = true) Submit var3) {
      Optional var4 = (Optional)var2.call(new Object[]{var1});
      return ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var3).lunar$isGlowWithDepth()
         ? var4.map(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI::OROIHROHIRIOOOCCICOOOICHRCOCHI
         )
         : var4;
   }
}
