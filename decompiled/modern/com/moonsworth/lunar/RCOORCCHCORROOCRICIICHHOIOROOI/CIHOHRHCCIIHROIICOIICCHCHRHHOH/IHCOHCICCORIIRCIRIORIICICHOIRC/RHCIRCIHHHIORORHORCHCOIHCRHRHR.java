package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.mojang.logging.LogUtils;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.spi.ExtendedLogger;
import org.apache.logging.slf4j.Log4jLogger;
import org.apache.logging.slf4j.Log4jMarkerFactory;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
@Mixin({LogUtils.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   private static StackWalker STACK_WALKER;

   @Overwrite
   public static Logger getLogger() {
      Log4jMarkerFactory var0 = new Log4jMarkerFactory();
      Class var1 = STACK_WALKER.getCallerClass();
      ExtendedLogger var2 = (ExtendedLogger)LogManager.getLogger(var1);
      return new Log4jLogger(var0, var2, var1.getName());
   }
}
