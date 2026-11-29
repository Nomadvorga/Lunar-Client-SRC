package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.opengl.GlBackend;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36,
   max = 39
)
@Mixin({GlBackend.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"setWindowHints"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwWindowHint(II)V",
         ordinal = 0
      )}
   )
   private void lunar$addContextHints(CallbackInfo var1) {
      if (System.getProperty("lunar.opengl.debug", "false").equalsIgnoreCase("true")) {
         GLFW.glfwDefaultWindowHints();
         System.out.println("Enabling OpenGL Debug Context");
         GLFW.glfwWindowHint(139271, 1);
      } else {
         if (CRORHCOICCROICICCIOHROHOCIROOR.CHHRCOIICRCOHROIRICOHCCCOIHIRI()) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               "Enabling OpenGL No Error Context", new Object[0]
            );
            GLFW.glfwWindowHint(139274, 1);
         }
      }
   }
}
