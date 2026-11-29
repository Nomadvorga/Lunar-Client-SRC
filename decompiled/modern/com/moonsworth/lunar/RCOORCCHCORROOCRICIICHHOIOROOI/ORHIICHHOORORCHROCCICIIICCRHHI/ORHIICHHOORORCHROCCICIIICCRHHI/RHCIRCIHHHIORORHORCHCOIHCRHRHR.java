package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.lunarclient.gameipc.browser.v1.OpenUrlRequest.Initiator;
import com.moonsworth.lunar.client.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import net.minecraft.util.Util.OS_v1_16_1;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 34
)
@Mixin({OS_v1_16_1.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @Inject(
      method = {"openUrl$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$useLauncherOpenUrl(URL var1, CallbackInfo var2) {
      if (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, Initiator.INITIATOR_UNSPECIFIED)) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Inject(
      method = {"openUri(Ljava/net/URI;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$useLauncherOpenUrl$v1_21(URI var1, CallbackInfo var2) {
      try {
         URL var3 = var1.toURL();
         if (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, Initiator.INITIATOR_UNSPECIFIED)) {
            var2.cancel();
         }
      } catch (MalformedURLException var4) {
      }
   }
}
