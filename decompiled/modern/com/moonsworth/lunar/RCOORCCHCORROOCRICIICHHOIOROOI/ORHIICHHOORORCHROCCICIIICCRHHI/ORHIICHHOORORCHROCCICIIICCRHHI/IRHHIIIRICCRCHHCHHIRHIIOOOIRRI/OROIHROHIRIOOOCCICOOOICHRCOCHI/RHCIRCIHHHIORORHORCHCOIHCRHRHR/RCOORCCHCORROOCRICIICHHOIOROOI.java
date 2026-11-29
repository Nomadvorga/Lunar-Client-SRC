package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.backend.opengl.GlStateManager;
import com.mojang.renderpearl.backend.opengl.GlSurface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({GlSurface.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Inject(
      method = {"present"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/sdl/SDLVideo;SDL_GL_SwapWindow(J)Z"
      )}
   )
   private static void lunar$bindFrameBufferZeroBeforeSwapBuffer$26_3(CallbackInfo var0) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_UNBIND_FRAME_BUFFER
         .isEnabled()) {
         GlStateManager._glBindFramebuffer(36160, 0);
      }
   }

   @WrapOperation(
      method = {"present"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/sdl/SDLVideo;SDL_GL_SwapWindow(J)Z"
      )}
   )
   private boolean lunar$skipSwapWhileMinimized$v26_3(long var1, Operation<Boolean> var3) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIORCICRCICRRIORHICHHHROHOCOCO(
            var1
         )
         && (Boolean)var3.call(new Object[]{var1});
   }
}
