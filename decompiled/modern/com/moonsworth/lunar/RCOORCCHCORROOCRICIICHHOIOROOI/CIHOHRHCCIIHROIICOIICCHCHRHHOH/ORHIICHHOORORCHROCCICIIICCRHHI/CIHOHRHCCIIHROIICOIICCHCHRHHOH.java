package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.ClientClockManager.ClockInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36,
   max = 39
)
@Mixin({ClockInstance.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Unique
   private long lunar$fakeTicks = -1L;

   public long bridge$getFakeTicks() {
      return this.lunar$fakeTicks;
   }

   public void bridge$setFakeTicks(long var1) {
      this.lunar$fakeTicks = var1;
   }
}
