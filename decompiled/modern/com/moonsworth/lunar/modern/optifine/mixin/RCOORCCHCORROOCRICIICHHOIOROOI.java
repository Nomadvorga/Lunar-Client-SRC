package com.moonsworth.lunar.modern.optifine.mixin;

import net.minecraft.client.player.AbstractClientPlayer;
import net.optifine.player.CapeUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({CapeUtils.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @ModifyConstant(
      method = {"downloadCape"},
      constant = {@Constant(
         stringValue = "http://s.optifine.net/capes/"
      )},
      require = 0,
      expect = 0
   )
   private static String impl$proxyOptiFineUrl(String var0) {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIHORHCOOHICHOIOORCRCIRRRRHIOI() + "/capes/";
   }

   @Inject(
      method = {"downloadCape"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void impl$download(AbstractClientPlayer var0, CallbackInfo var1) {
      if (!com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SHOW_OPTIFINE_CAPES
         .isEnabled()) {
         var1.cancel();
      }
   }
}
