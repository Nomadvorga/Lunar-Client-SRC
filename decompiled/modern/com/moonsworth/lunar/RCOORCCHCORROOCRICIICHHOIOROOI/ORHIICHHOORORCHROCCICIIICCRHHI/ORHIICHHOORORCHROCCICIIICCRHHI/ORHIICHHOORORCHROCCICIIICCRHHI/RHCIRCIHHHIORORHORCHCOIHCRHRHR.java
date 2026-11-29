package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.brigadier.tree.CommandNode;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 7
)
@Mixin({CommandNode.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"addChild"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Map;entrySet()Ljava/util/Set;"
      )},
      cancellable = true
   )
   private void lunar$skipChildrenSort$v1_16_5(CommandNode<?> var1, CallbackInfo var2) {
      var2.cancel();
   }
}
