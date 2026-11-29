package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.opengl.GlStateManager;
import org.lwjgl.opengl.GL33C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin({GlStateManager.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Inject(
      method = {"_glBindFramebuffer"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$fastFrameBuffer(int var0, int var1, CallbackInfo var2) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.FAST_FRAMEBUFFER
            .isEnabled()
         && var0 == 36160
         && GlStateManager.readFbo != var1
         && GlStateManager.writeFbo != var1) {
         GL33C.glBindFramebuffer(36160, var1);
         GlStateManager.readFbo = var1;
         GlStateManager.writeFbo = var1;
         var2.cancel();
      }
   }
}
