package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import net.minecraft.client.KeyMapping.Category;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({Category.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Final
   @Shadow
   public Identifier id;

   @Inject(
      method = {"label"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$fixCategoryName(CallbackInfoReturnable<Component> var1) {
      if (this.id.namespace.equals("lunarclient")) {
         var1.setReturnValue(Component.translatable$v1_19_pre(this.id.path));
      }
   }
}
