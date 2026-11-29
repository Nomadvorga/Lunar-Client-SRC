package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin({GlStateManager.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Inject(
      method = {"_glUseProgram"},
      at = {@At("HEAD")}
   )
   private static void lunar$glUseProgram(int var0, CallbackInfo var1) {
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOICIIIOHCHRIHOHOCRHHHHCHRCORO = var0;
   }
}
