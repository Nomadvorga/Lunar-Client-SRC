package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.platform.GlStateManager;
import com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 28
)
@Mixin({GlStateManager.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Inject(
      method = {"_blendFunc"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void impl$blendFunc(int var0, int var1, CallbackInfo var2) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         GlStateManager._blendFuncSeparate(var0, var1, 1, 771);
         var2.cancel();
      }
   }

   @Inject(
      method = {"_blendFuncSeparate"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void impl$blendFuncSeparate(int var0, int var1, int var2, int var3, CallbackInfo var4) {
      if (var0 != 0 || var1 != 0 || var2 != 0 || var3 != 0) {
         if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC() && var3 != 771) {
            GlStateManager._blendFuncSeparate(var0, var1, 1, 771);
            var4.cancel();
         }
      }
   }

   @Inject(
      method = {"_glUseProgram"},
      at = {@At("HEAD")}
   )
   private static void lunar$glUseProgram(int var0, CallbackInfo var1) {
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOICIIIOHCHRIHOHOCRHHHHCHRCORO = var0;
   }
}
