package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.optifine.CustomColors;
import net.optifine.CustomColors.IColorizer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({CustomColors.class})
public class OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Final
   @Shadow
   public static IColorizer COLORIZER_WATER;

   @ModifyVariable(
      method = {"getFluidColor"},
      at = {@At("STORE")},
      ordinal = 0
   )
   private static IColorizer lunar$changeLavaToWaterColor(IColorizer var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OCHHHRRCORHOOIICIROCOCIORICCOH var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .IIRIIIOHIIORHOCICRIIOIOIRRIHHH();
      return var1.IRCRIICHCOOROOORIHRCCRHRROIHCC() ? COLORIZER_WATER : var0;
   }
}
