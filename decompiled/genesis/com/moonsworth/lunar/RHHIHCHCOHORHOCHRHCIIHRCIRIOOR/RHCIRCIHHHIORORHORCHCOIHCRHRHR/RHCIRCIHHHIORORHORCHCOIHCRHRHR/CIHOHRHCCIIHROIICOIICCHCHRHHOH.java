package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.lang.ref.SoftReference;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends CRRCORCHIOCRROCCCHRORCOORCCRCI {
   private final Path COCRHRRICROHCIICRHRHIIRHHCORHI;
   private final boolean CCOCIOOIHCCIHHHHCOICIIORHCHROO;
   private static final Map<String, SoftReference<byte[]>> HHOORHIICOHOOOCORICOHIOIHROIHC = new ConcurrentHashMap<>();

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(Path var1) {
      this(var1, "true".equals(System.getProperty("mx.offline")));
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(Path var1, boolean var2) {
      try {
         this.COCRHRRICROHCIICRHRHIIRHHCORHI = var1;
         this.CCOCIOOIHCCIHHHHCOICIIORHCHROO = var2;
         Files.createDirectories(var1);
      } catch (Throwable var4) {
         throw var4;
      }
   }

   @Override
   public Optional<com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RCOORCCHCORROOCRICIICHHOIOROOI var1,
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      String var3 = var2.url();
      if (var3 == null) {
         return Optional.empty();
      } else if (var3.contains("${")) {
         return Optional.empty();
      } else {
         String var4 = this.OOHIRCHORRCCCCRRRRROOOHRHIHCHC(var3);
         Path var5 = this.COCRHRRICROHCIICRHRHIIRHHCORHI.resolve(var4);
         SoftReference var6 = HHOORHIICOHOOOCORICOHIOIHROIHC.get(var4);
         byte[] var7 = var6 != null ? (byte[])var6.get() : null;

         try {
            if (var7 == null) {
               if (Files.exists(var5) && !var2.RIHIICORRRCHOHROIOOCIIRIHIOIRC()) {
                  long var14 = System.currentTimeMillis();
                  var7 = Files.readAllBytes(var5);
                  long var15 = System.currentTimeMillis() - var14;
                  if (var15 > 100L) {
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIIOROOHCOORHROIHRHORCHIRICCIO.info("Reading from file " + var5 + " took " + var15 + "ms");
                  }
               } else {
                  if (this.CCOCIOOIHCCIHHHHCOICIIORHCHROO) {
                     return Optional.empty();
                  }

                  long var8 = System.currentTimeMillis();

                  try {
                     var7 = OCHHHRRCORHOOIICIROCOCIORICCOH.RHRHRIROHHOROCCHCHHRHRROROHOOO(var3);
                  } catch (com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12) {
                  }

                  if (var7 == null) {
                     return Optional.empty();
                  }

                  long var10 = System.currentTimeMillis() - var8;
                  if (var10 > 100L) {
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIIOROOHCOORHROIHRHORCHIRICCIO.info("Reading from URL " + var3 + " took " + var10 + "ms");
                  }

                  if (!var2.RIHIICORRRCHOHROIOOCIIRIHIOIRC()) {
                     Files.write(var5, var7);
                  }
               }

               HHOORHIICOHOOOCORICOHIOIHROIHC.put(var4, new SoftReference<>(var7));
            }

            return Optional.of(
               new com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var7)
            );
         } catch (Exception var13) {
            return Optional.empty();
         }
      }
   }

   private String OOHIRCHORRCCCCRRRRROOOHRHIHCHC(String var1) {
      return var1.replaceAll("[^a-zA-Z0-9-_.]", "_");
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RCOORCCHCORROOCRICIICHHOIOROOI var1,
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
   }
}
