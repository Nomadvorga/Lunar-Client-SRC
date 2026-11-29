package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 12,
   max = 32
)
@Mixin(
   targets = {"net.minecraft.client.gui.components.DebugScreenOverlay$AllocationRateCalculator"}
)
public class IROORICIORORHHCIRCHOCRHIOOCHHR {
   @Inject(
      method = {"bytesAllocatedPerSecond"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$trackAllocatedBytes(long var1, CallbackInfoReturnable<Long> var3) {
      if (com.moonsworth.lunar.client.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.isEnabled()) {
         var3.setReturnValue(com.moonsworth.lunar.client.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIHOIOHRORROHRIIIOOCRHIIIIHRCH());
      }
   }
}
