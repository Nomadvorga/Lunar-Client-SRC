package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;

import java.io.OutputStream;
import java.io.PrintStream;
import javax.annotation.Nullable;
import net.minecraft.server.LoggedPrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({LoggedPrintStream.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI extends PrintStream {
   @Final
   @Shadow
   public String name;
   @Unique
   private static final Logger OLD_LOGGER = LogManager.getLogger();

   public ORHIICHHOORORCHROCCICIIICCRHHI(@NotNull OutputStream var1) {
      super(var1);
   }

   @Overwrite
   public void logLine(@Nullable String var1) {
      OLD_LOGGER.info("[{}]: {}", this.name, var1);
   }

   @Override
   public PrintStream printf(@NotNull String var1, Object... var2) {
      if (var1.endsWith("%n")) {
         var1 = var1.substring(0, var1.length() - 2);
      }

      if (var1.endsWith("\n")) {
         var1 = var1.substring(0, var1.length() - 1);
      }

      this.logLine(String.format(var1, var2));
      return this;
   }
}
