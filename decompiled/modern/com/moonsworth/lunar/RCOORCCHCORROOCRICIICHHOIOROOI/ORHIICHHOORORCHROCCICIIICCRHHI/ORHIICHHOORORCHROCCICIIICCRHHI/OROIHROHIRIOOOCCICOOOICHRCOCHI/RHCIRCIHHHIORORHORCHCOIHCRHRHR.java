package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.lunarclient.gameipc.browser.v1.OpenUrlRequest.Initiator;
import com.mojang.blaze3d.Blaze3D;
import com.moonsworth.lunar.client.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Blaze3D.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"openUri$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$useLauncherOpenUrl$v26_3(URI var0, CallbackInfo var1) {
      try {
         URL var2 = var0.toURL();
         if (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, Initiator.INITIATOR_UNSPECIFIED)) {
            var1.cancel();
         }
      } catch (MalformedURLException var3) {
      }
   }
}
