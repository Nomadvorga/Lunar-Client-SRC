package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.net.InetAddress;
import java.text.ParseException;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private final String HOORHHRIOCHRHCORRIOROHRIHORCRH;

   private OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1) {
      this.HOORHHRIOCHRHCORRIOROHRIHORCRH = var1;
   }

   public static OROIHROHIRIOOOCCICOOOICHRCOCHI ICIHHOIHHCIRIIORCCRORHICORHCIC(String var0) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHOCRIIHROICRROIOCROHRIIOHRIIO(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var1.hasPort());
      String var2 = var1.getHost();
      InetAddress var3 = null;

      try {
         var3 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.forString(var2);
      } catch (IllegalArgumentException var5) {
      }

      if (var3 != null) {
         return new OROIHROHIRIOOOCCICOOOICHRCOCHI(CIHOHRHCCIIHROIICOIICCHCHRHHOH.toUriString(var3));
      } else {
         CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = CCCRIROROCORHRRIIOCIOHRCROIOHH.RIIIIRICICCIRORHIROCHHIOOOHIOR(var2);
         if (var4.hasPublicSuffix()) {
            return new OROIHROHIRIOOOCCICOOOICHRCOCHI(var4.toString());
         } else {
            throw new IllegalArgumentException("Domain name does not have a recognized public suffix: " + var2);
         }
      }
   }

   public static OROIHROHIRIOOOCCICOOOICHRCOCHI OIHOOOHHIOOOHHHCHCCICCIOICIOHO(String var0) {
      try {
         return ICIHHOIHHCIRIIORCCRORHICORHCIC(var0);
      } catch (IllegalArgumentException var3) {
         ParseException var2 = new ParseException("Invalid host specifier: " + var0, 0);
         var2.initCause(var3);
         throw var2;
      }
   }

   public static boolean isValid(String var0) {
      try {
         ICIHHOIHHCIRIIORCCRORHICORHCIC(var0);
         return true;
      } catch (IllegalArgumentException var2) {
         return false;
      }
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI) {
         OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
         return this.HOORHHRIOCHRHCORRIOROHRIHORCRH.equals(var2.HOORHHRIOCHRHCORRIOROHRIHORCRH);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.HOORHHRIOCHRHCORRIOROHRIHORCRH.hashCode();
   }

   @Override
   public String toString() {
      return this.HOORHHRIOCHRHCORRIOROHRIHORCRH;
   }
}
