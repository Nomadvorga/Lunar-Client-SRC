package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.SDLEventHandler;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.sdl.SDL_KeyboardEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({SDLEventHandler.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @WrapOperation(
      method = {"handleKeyEvent"},
      at = {@At(
         value = "NEW",
         target = "(III)Lnet/minecraft/client/input/KeyEvent;"
      )}
   )
   private KeyEvent lunar$recoverRightShift$v26_3(int var1, int var2, int var3, Operation<KeyEvent> var4, @Local SDL_KeyboardEvent var5) {
      if (var1 == 0
         && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC(
            var5.raw()
         )) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.COICIROCROOCROCCCRRIRIRHCOCOOH(
            var5.down()
         );
         var1 = 229;
         var2 = 1073742053;
      } else if (var1 == 229) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.COICIROCROOCROCCCRRIRIRHCOCOOH(false);
      }

      return (KeyEvent)var4.call(new Object[]{var1, var2, var3});
   }
}
