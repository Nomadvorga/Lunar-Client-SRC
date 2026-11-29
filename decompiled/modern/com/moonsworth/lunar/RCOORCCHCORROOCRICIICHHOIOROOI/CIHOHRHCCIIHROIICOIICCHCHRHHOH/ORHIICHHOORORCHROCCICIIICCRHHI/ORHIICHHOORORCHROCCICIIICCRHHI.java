package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.ClientClockManager.ClientClockInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({ClientClockInstance.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Unique
   private long lunar$fakeTicks = -1L;

   public long bridge$getFakeTicks() {
      return this.lunar$fakeTicks;
   }

   public void bridge$setFakeTicks(long var1) {
      this.lunar$fakeTicks = var1;
   }

   @Inject(
      method = {"totalTicks"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$returnFakeTicks(CallbackInfoReturnable<Long> var1) {
      long var2 = this.bridge$getFakeTicks();
      if (var2 != -1L
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().OHOOHIIOOCHHOOROCCOOHIORCIIOIO().isEnabled()) {
         var1.setReturnValue(var2);
      }
   }
}
