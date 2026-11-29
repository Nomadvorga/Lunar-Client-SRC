package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.player.ItemActivation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({ItemActivation.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public int ticks;
   @Shadow
   @Nullable
   public ItemStack item;

   @Inject(
      method = {"activate"},
      at = {@At("RETURN")}
   )
   private void lunar$onDisplayItemActivation(ItemStack var1, RandomSource var2, CallbackInfo var3) {
      if (this.lunar$isTotemAnimationOverriden()) {
         this.ticks = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .CCOCOHIHROHHORCOHRCIOOCOHIOHIR()
            .HCHORIRCHHRRHRHIRRHCHIIHCOOOIH();
      }
   }

   @Unique
   private boolean lunar$isTotemAnimationOverriden() {
      if (this.item != null && this.item.getItem() == Items.TOTEM_OF_UNDYING) {
         CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         return var1.isEnabled() && var1.CCOCOHIHROHHORCOHRCIOOCOHIOHIR().isEnabled();
      } else {
         return false;
      }
   }
}
