package com.moonsworth.lunar.ichor.util;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class RORCHCRHRCIRHCHROIRCOCCICRHOIR extends PrintStream {
   private final PrintStream CROHRCCIROROIOCRRIICHHHHOHRHHI;
   private final boolean OCCHIRCCCOOHHORRCHIOHCOHICORHH;
   private final Path OOICOCRIOCOCHOCIROOHRHHICCOROC;

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR(PrintStream var1, String var2, boolean var3) {
      super(var1);
      this.CROHRCCIROROIOCRRIICHHHHOHRHHI = var1;
      this.OCCHIRCCCOOHHORRCHIOHCOHICORHH = System.out == var1;
      this.OOICOCRIOCOCHOCIROOHRHHICCOROC = new File(var2).toPath();

      try {
         Files.createDirectories(this.OOICOCRIOCOCHOCIROOHRHHICCOROC.getParent());
         if (!var3) {
            Files.write(this.OOICOCRIOCOCHOCIROOHRHHICCOROC, new byte[0], StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
         } else if (!Files.exists(this.OOICOCRIOCOCHOCIROOHRHHICCOROC)) {
            Files.createFile(this.OOICOCRIOCOCHOCIROOHRHHICCOROC);
         }
      } catch (IOException var5) {
         throw new RuntimeException("Failed to create log file", var5);
      }
   }

   @Override
   public void println(@Nullable String var1) {
      super.println(var1);
      this.HCCCHOHOHIRIHIROHOCROOIRICCCHR("\n");
   }

   @Override
   public void println(Object var1) {
      super.println(var1);
      this.HCCCHOHOHIRIHIROHOCROOIRICCCHR("\n");
   }

   @Override
   public void print(String var1) {
      super.print(var1);
      this.HCCCHOHOHIRIHIROHOCROOIRICCCHR(var1);
   }

   @Override
   public void print(Object var1) {
      super.print(var1);
      this.HCCCHOHOHIRIHIROHOCROOIRICCCHR(String.valueOf(var1));
   }

   protected void HCCCHOHOHIRIHIROHOCROOIRICCCHR(@Nullable String var1) {
      if (var1 != null) {
         if ((!this.OCCHIRCCCOOHHORRCHIOHCOHICORHH || System.out instanceof RORCHCRHRCIRHCHROIRCOCCICRHOIR)
            && (this.OCCHIRCCCOOHHORRCHIOHCOHICORHH || System.err instanceof RORCHCRHRCIRHCHROIRCOCCICRHOIR)) {
            try {
               Files.write(this.OOICOCRIOCOCHOCIROOHRHHICCOROC, var1.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException var3) {
               throw new RuntimeException(var3);
            }
         }
      }
   }

   @Generated
   public PrintStream RHOCHOHIIRCIROCIOORCIIRCRIIIOC() {
      return this.CROHRCCIROROIOCRRIICHHHHOHRHHI;
   }
}
