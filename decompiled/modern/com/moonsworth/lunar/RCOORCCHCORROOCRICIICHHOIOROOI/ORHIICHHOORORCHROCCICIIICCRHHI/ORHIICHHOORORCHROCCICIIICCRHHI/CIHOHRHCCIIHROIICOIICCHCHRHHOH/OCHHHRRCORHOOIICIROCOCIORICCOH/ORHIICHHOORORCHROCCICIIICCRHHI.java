package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 19
)
@Mixin({PlayerSkin.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @ModifyReturnValue(
      method = {"secure"},
      at = {@At("RETURN")}
   )
   private boolean lunar$unsecureHostedWorldSkins(boolean var1) {
      if (var1) {
         return true;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
               && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC() != null
            ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().IIIRICICIHOROCIHRHRIRCICIROCRC()
               || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().IHORCRROCCRIICCICCORIHOCOIHCOO()
            : false;
      }
   }
}
