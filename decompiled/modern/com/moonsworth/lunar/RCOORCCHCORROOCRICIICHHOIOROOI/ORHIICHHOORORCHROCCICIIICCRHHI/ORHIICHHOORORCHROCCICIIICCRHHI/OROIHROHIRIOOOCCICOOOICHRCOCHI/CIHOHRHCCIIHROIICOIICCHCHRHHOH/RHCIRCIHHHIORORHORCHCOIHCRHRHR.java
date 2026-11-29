package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8,
   max = 39
)
@Mixin({GlslPreprocessor.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @ModifyExpressionValue(
      method = {"processImports"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/preprocessor/GlslPreprocessor;applyImport(ZLjava/lang/String;)Ljava/lang/String;"
      )}
   )
   @Nullable
   private String lunar$terminateImport$v1_17_0(@Nullable String var1) {
      return var1 != null && !var1.isEmpty() && !var1.endsWith("\n") ? var1 + "\n" : var1;
   }
}
