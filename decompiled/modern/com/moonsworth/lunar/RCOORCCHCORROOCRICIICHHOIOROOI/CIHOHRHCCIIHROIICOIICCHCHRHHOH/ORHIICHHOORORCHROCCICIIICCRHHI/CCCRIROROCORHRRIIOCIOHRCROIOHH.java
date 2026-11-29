package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.ClientClockManager;
import net.minecraft.client.ClientClockManager.ClockInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({ClientClockManager.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"getTotalTicks$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/ClientClockManager$ClockInstance;totalTicks:J",
         opcode = 180
      )}
   )
   private long bridge$returnFakeTicks(ClockInstance var1, Operation<Long> var2) {
      long var3 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1)
         .bridge$getFakeTicks();
      return var3 != -1L
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().OHOOHIIOOCHHOOROCCOOHIORCIIOIO().isEnabled()
         ? var3
         : (Long)var2.call(new Object[]{var1});
   }
}
