package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.lunarclient.gameipc.browser.v1.OpenUrlRequest.Initiator;
import com.moonsworth.lunar.client.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import net.minecraft.util.Util.OS_v1_21_11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin({OS_v1_21_11.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"openUri$v1_21_11(Ljava/net/URI;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$useLauncherOpenUrl$v1_21_11(URI var1, CallbackInfo var2) {
      try {
         URL var3 = var1.toURL();
         if (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, Initiator.INITIATOR_UNSPECIFIED)) {
            var2.cancel();
         }
      } catch (MalformedURLException var4) {
      }
   }
}
