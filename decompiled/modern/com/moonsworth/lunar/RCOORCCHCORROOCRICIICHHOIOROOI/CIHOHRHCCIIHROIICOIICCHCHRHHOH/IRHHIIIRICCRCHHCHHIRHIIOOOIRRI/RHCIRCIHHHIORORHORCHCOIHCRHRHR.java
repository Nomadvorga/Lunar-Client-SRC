package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"vavi.sound.LimitedInputStream"},
   remap = false
)
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"check"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$allowShortReadsAtEof(int var1, CallbackInfo var2) {
      var2.cancel();
   }
}
