package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import java.util.Collection;

public class CRRCORCHIOCRROCCCHRORCOORCCRCI extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   private static final long RCOROHROOHIRORRIRIIOHCOCCRCHHC = 1L;

   public CRRCORCHIOCRROCCCHRORCOORCCRCI(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, String var2, RORCHCRHRCIRHCHROIRCOCCICRHOIR var3, Class<?> var4, String var5, Collection<Object> var6
   ) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Deprecated
   public CRRCORCHIOCRROCCCHRORCOORCCRCI(String var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR var2, Class<?> var3, String var4, Collection<Object> var5) {
      super(var1, var2, var3, var4, var5);
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI OROIHROHIRIOOOCCICOOOICHRCOCHI(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0, Object var1, String var2, Collection<Object> var3
   ) {
      Class var4;
      if (var1 instanceof Class) {
         var4 = (Class)var1;
      } else {
         var4 = var1.getClass();
      }

      String var5 = String.format("Unrecognized field \"%s\" (class %s), not marked as ignorable", var2, var4.getName());
      CRRCORCHIOCRROCCCHRORCOORCCRCI var6 = new CRRCORCHIOCRROCCCHRORCOORCCRCI(var0, var5, var0.OHHOHOCCCIIORIOHICIHRROCCOCRRR(), var4, var2, var3);
      var6.CRROROCORRCIRRHIIORHICIRIHICIH(var1, var2);
      return var6;
   }
}
