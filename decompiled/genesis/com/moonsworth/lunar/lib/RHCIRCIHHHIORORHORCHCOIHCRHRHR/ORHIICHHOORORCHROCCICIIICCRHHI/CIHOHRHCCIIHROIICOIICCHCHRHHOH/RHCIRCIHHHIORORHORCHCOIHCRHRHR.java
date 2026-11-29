package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import java.util.Collection;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   private static final long CORRRIOIOOHRCCRCORHORCIHCRICOO = 1L;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, String var2, RORCHCRHRCIRHCHROIRCOCCICRHOIR var3, Class<?> var4, String var5, Collection<Object> var6
   ) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Deprecated
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR var2, Class<?> var3, String var4, Collection<Object> var5) {
      super(var1, var2, var3, var4, var5);
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0, Object var1, String var2, Collection<Object> var3
   ) {
      Class var4;
      if (var1 instanceof Class) {
         var4 = (Class)var1;
      } else {
         var4 = var1.getClass();
      }

      String var5 = String.format("Ignored field \"%s\" (class %s) encountered; mapper configured not to allow this", var2, var4.getName());
      CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var5, var0.OHHOHOCCCIIORIOHICIHRROCCOCRRR(), var4, var2, var3
      );
      var6.CRROROCORRCIRRHIIORHICIRIHICIH(var1, var2);
      return var6;
   }
}
