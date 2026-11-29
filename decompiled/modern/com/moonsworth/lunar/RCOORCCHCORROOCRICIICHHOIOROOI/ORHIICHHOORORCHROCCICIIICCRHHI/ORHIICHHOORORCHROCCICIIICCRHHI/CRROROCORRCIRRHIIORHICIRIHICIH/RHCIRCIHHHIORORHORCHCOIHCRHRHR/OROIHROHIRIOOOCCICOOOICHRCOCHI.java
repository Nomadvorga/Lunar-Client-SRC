package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI;
import org.lwjgl.opengl.GL45;
import org.lwjgl.opengl.GL45C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GL45C.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Inject(
      method = {"glCreateBuffers()I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$batchBufferCreate(CallbackInfoReturnable<Integer> var0) {
      int var1 = ORHIICHHOORORCHROCCICIIICCRHHI.OICOICHOHHOOIOOHHICCOROOICICRC.IIHCRRRORCCHCOCRHOIHICRHROHRHO(GL45::glCreateBuffers);
      var0.setReturnValue(var1);
   }

   @Inject(
      method = {"glCreateFramebuffers()I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$batchFramebufferCreate(CallbackInfoReturnable<Integer> var0) {
      int var1 = ORHIICHHOORORCHROCCICIIICCRHHI.HCRHCOICIRCHCORROHRICHOCOIOORC.IIHCRRRORCCHCOCRHOIHICRHROHRHO(GL45::glCreateFramebuffers);
      var0.setReturnValue(var1);
   }
}
