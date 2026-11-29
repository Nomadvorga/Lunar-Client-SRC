package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import net.minecraft.client.renderer.SubmitNodeStorage.TranslucentModelSubmit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33,
   max = 38
)
@Mixin({TranslucentModelSubmit.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI {
   @Unique
   private boolean lunar$glowWithDepth = false;

   @Override
   public boolean lunar$isGlowWithDepth() {
      return this.lunar$glowWithDepth;
   }

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void lunar$loadGlowDepth(CallbackInfo var1) {
      this.lunar$glowWithDepth = com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHOCOICOHRCORHHOOOCIICRCIHCRCI;
   }
}
