package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;

import com.moonsworth.lunar.ichor.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import net.minecraft.server.Bootstrap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Bootstrap.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"wrapStreams"},
      at = {@At("HEAD")}
   )
   private static void lunar$unwrapStreams(CallbackInfo var0) {
      if (System.out instanceof RORCHCRHRCIRHCHROIRCOCCICRHOIR var1) {
         System.setOut(var1.RHOCHOHIIRCIROCIOORCIIRCRIIIOC());
      }

      if (System.err instanceof RORCHCRHRCIRHCHROIRCOCCICRHOIR var3) {
         System.setErr(var3.RHOCHOHIIRCIROCIOORCIIRCRIIIOC());
      }
   }
}
