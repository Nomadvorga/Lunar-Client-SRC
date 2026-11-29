package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Item.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Inject(
      method = {"isFoil"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$isFoil(ItemStack var1, CallbackInfoReturnable<Boolean> var2) {
      if (this instanceof PotionItem) {
         var2.setReturnValue(
            com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HRCCORRROIIIRCCRCCIICIOIIIHRII()
               .isEnabled()
         );
      }
   }
}
