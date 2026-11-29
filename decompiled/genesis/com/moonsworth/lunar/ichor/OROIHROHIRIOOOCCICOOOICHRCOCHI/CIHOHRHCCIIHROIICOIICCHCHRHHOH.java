package com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import org.cadixdev.bombe.provider.ClassProvider;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements ORHIICHHOORORCHROCCICIIICCRHHI, RCOORCCHCORROOCRICIICHHOIOROOI, ClassProvider {
   private static CIHOHRHCCIIHROIICOIICCHCHRHHOH IHHHHIHIOOROHCIRCIRIRRCCOCCIIC = null;
   private final CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR HICRROOOHORIIRHHCHIOHHCCCCOIIR;

   private CIHOHRHCCIIHROIICOIICCHCHRHHOH(ClassLoader var1) {
      this.HICRROOOHORIIRHHCHIOHHCCCCOIIR = new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(new URL[0], var1);
   }

   @Override
   public void loadIchor(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
   }

   @Override
   public byte[] get(String var1) {
      try {
         String var2 = var1.concat(".class");

         byte[] var4;
         try (InputStream var3 = this.HICRROOOHORIIRHHCHIOHHCCCCOIIR.getResourceAsStream(var2)) {
            if (var3 == null) {
               return null;
            }

            var4 = var3.readAllBytes();
         }

         return var4;
      } catch (Exception var8) {
         return null;
      }
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      return this.HICRROOOHORIIRHHCHIOHHCCCCOIIR.getResourceAsStream(var1);
   }

   @Override
   public URL findResource(String var1) {
      return this.HICRROOOHORIIRHHCHIOHHCCCCOIIR.findResource(var1);
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassLoader var0, CRRCORCHIOCRROCCCHRORCOORCCRCI var1, URL var2) {
      if (IHHHHIHIOOROHCIRCIRIRRCCOCCIIC == null) {
         IHHHHIHIOOROHCIRCIRIRRCCOCCIIC = new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0);
         var1.ORHIICHHOORORCHROCCICIIICCRHHI(IHHHHIHIOOROHCIRCIRIRRCCOCCIIC);
      }

      IHHHHIHIOOROHCIRCIRIRRCCOCCIIC.HICRROOOHORIIRHHCHIOHHCCCCOIIR.addURL(var2);
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends URLClassLoader {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(URL[] var1, ClassLoader var2) {
         super(var1, var2);
      }

      @Override
      public void addURL(URL var1) {
         super.addURL(var1);
      }
   }
}
