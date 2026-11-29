package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GL11.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"glGenTextures()I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$batchGenTextures(CallbackInfoReturnable<Integer> var0) {
      int var1 = ORHIICHHOORORCHROCCICIIICCRHHI.ICRORHIHHCRHOHRCCIIORRCRCOOICC.IIHCRRRORCCHCOCRHOIHICRHROHRHO(GL11::glGenTextures);
      var0.setReturnValue(var1);
   }
}
