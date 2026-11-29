package com.moonsworth.lunar.modern.optifine.mixin;

import com.lunarclient.gameipc.browser.v1.OpenUrlRequest.Initiator;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.net.URI;
import net.optifine.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Config.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Overwrite
   public static void startVersionCheckThread() {
   }

   @Inject(
      method = {"openWebLink"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$useLauncherOpenUrl(URI var0, CallbackInfoReturnable<Boolean> var1) {
      try {
         if (com.moonsworth.lunar.client.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.toURL(), Initiator.INITIATOR_UNSPECIFIED)) {
            var1.setReturnValue(true);
         }
      } catch (Exception var3) {
      }
   }

   @Inject(
      method = {"dbg"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$rewindDoNotLogWhenReplaying(CallbackInfo var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var0.cancel();
      }
   }
}
