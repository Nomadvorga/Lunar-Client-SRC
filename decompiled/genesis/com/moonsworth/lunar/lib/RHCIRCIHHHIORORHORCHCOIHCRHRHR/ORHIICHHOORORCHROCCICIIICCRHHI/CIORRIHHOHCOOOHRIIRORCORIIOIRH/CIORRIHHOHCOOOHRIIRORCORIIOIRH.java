package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var0, Collection<String> var1, Collection<String> var2) {
      if (var1 == null && var2 == null) {
         return false;
      } else if (var2 == null) {
         return var1.contains(var0);
      } else {
         return var1 == null ? !var2.contains(var0) : !var2.contains(var0) || var1.contains(var0);
      }
   }

   public static CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(Set<String> var0, Set<String> var1) {
      return var1 != null || var0 != null && !var0.isEmpty()
         ? CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var0, var1)
         : null;
   }

   public static Set<String> IROORICIORORHHCIRCHOCRHIOOCHHR(Set<String> var0, Set<String> var1) {
      if (var0 == null) {
         return var1;
      } else if (var1 == null) {
         return var0;
      } else {
         HashSet var2 = new HashSet();

         for (String var4 : var1) {
            if (var0.contains(var4)) {
               var2.add(var4);
            }
         }

         return var2;
      }
   }

   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
      private static final long IOIRCIRHROHHORCOHRCIOIIHORIHHR = 1L;
      private final Set<String> RHICIHCIOCROCRRRRROIHOCHOHRICC;
      private final Set<String> COCICCIOIOHHRRCRCICHRRIRHHCHOI;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Set<String> var1, Set<String> var2) {
         if (var1 == null) {
            var1 = Collections.emptySet();
         }

         this.RHICIHCIOCROCRRRRROIHOCHOHRICC = var1;
         this.COCICCIOIOHHRRCRCICHRRIRHHCHOI = var2;
      }

      public static CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR OOIOHIROHHHOCIRHHIIIRROOOCHOCR(Set<String> var0, Set<String> var1) {
         return new CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
      }

      public boolean HICRHOHOCRRIRHRROHCROHCIHRHRII(Object var1) {
         return this.COCICCIOIOHHRRCRCICHRRIRHHCHOI != null && !this.COCICCIOIOHHRRCRCICHRRIRHHCHOI.contains(var1)
            || this.RHICIHCIOCROCRRRRROIHOCHOHRICC.contains(var1);
      }
   }
}
