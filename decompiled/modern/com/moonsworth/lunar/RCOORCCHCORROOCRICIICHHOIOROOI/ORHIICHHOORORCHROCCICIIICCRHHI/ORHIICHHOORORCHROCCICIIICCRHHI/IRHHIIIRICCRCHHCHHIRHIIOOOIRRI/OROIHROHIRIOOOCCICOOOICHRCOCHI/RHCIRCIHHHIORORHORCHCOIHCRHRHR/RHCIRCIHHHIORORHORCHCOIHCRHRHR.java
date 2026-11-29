package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.renderpearl.backend.opengl.GlBackend;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import org.lwjgl.sdl.SDLVideo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({GlBackend.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"createWindow"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/sdl/SDLVideo;SDL_CreateWindow(Ljava/lang/CharSequence;IIJ)J"
      )}
   )
   private void lunar$addDebugContext(CallbackInfoReturnable<Long> var1) {
      if (System.getProperty("lunar.opengl.debug", "false").equalsIgnoreCase("true")) {
         System.out.println("Enabling OpenGL Debug Context");
         SDLVideo.SDL_GL_SetAttribute(19, 3);
      } else {
         if (CRORHCOICCROICICCIOHROHOCIROOR.CHHRCOIICRCOHROIRICOHCCCOIHIRI()) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               "Enabling OpenGL No Error Context", new Object[0]
            );
            SDLVideo.SDL_GL_SetAttribute(25, 1);
         }
      }
   }
}
