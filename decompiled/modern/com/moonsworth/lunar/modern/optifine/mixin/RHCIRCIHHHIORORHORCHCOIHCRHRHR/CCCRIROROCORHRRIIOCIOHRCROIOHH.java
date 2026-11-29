package com.moonsworth.lunar.modern.optifine.mixin.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.optifine.reflect.ReflectorMethod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({ReflectorMethod.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @WrapWithCondition(
      method = {"getTargetMethod"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/optifine/Log;log(Ljava/lang/String;)V"
      )}
   )
   private boolean lunar$optifine$silentReflectorLog(String var1) {
      return false;
   }
}
