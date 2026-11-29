package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.Serializable;

public abstract class IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   public static final IIRRCOIICHHCIOHHOOIOHIHIHHCHCR CHICRCHICICRIHHHROCCOICHHCHHHC = new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI();

   protected IIRRCOIICHHCIOHHOOIOHIHIHHCHCR() {
   }

   public static IIRRCOIICHHCIOHHOOIOHIHIHHCHCR CCIROOOHIHOICOORHICRIORICOICIO(final String var0, final String var1) {
      boolean var2 = var0 != null && !var0.isEmpty();
      boolean var3 = var1 != null && !var1.isEmpty();
      if (var2) {
         return var3 ? new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR() {
            @Override
            public String HIICCIHHOOICHCIRIHIICHIOOIOIOI(String var1x) {
               return var0 + var1x + var1;
            }

            @Override
            public String reverse(String var1x) {
               if (var1x.startsWith(var0)) {
                  String var2 = var1x.substring(var0.length());
                  if (var2.endsWith(var1)) {
                     return var2.substring(0, var2.length() - var1.length());
                  }
               }

               return null;
            }

            @Override
            public String toString() {
               return "[PreAndSuffixTransformer('" + var0 + "','" + var1 + "')]";
            }
         } : new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR() {
            @Override
            public String HIICCIHHOOICHCIRIHIICHIOOIOIOI(String var1) {
               return var0 + var1;
            }

            @Override
            public String reverse(String var1) {
               return var1.startsWith(var0) ? var1.substring(var0.length()) : null;
            }

            @Override
            public String toString() {
               return "[PrefixTransformer('" + var0 + "')]";
            }
         };
      } else {
         return var3 ? new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR() {
            @Override
            public String HIICCIHHOOICHCIRIHIICHIOOIOIOI(String var1x) {
               return var1x + var1;
            }

            @Override
            public String reverse(String var1x) {
               return var1x.endsWith(var1) ? var1x.substring(0, var1x.length() - var1.length()) : null;
            }

            @Override
            public String toString() {
               return "[SuffixTransformer('" + var1 + "')]";
            }
         } : CHICRCHICICRIHHHROCCOICHHCHHHC;
      }
   }

   public static IIRRCOIICHHCIOHHOOIOHIHIHHCHCR RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var0, IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1) {
      return new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
   }

   public abstract String HIICCIHHOOICHCIRIHIICHIOOIOIOI(String var1);

   public abstract String reverse(String var1);

   protected static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends IIRRCOIICHHCIOHHOOIOHIHIHHCHCR implements Serializable {
      private static final long HHCIIIIORCRRRRHORCCCOIROOCOCOC = 1L;

      @Override
      public String HIICCIHHOOICHCIRIHIICHIOOIOIOI(String var1) {
         return var1;
      }

      @Override
      public String reverse(String var1) {
         return var1;
      }
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends IIRRCOIICHHCIOHHOOIOHIHIHHCHCR implements Serializable {
      private static final long HRHORRHRRICHRIIHORCOROHOCCRCIO = 1L;
      protected final IIRRCOIICHHCIOHHOOIOHIHIHHCHCR HCIOIHIHRCHHHOOHIRIOIRIRIROCRH;
      protected final IIRRCOIICHHCIOHHOOIOHIHIHHCHCR HHCRRHOOOIOHCHOCRHOCOORCOIRCIR;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1, IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var2) {
         this.HCIOIHIHRCHHHOOHIRIOIRIRIROCRH = var1;
         this.HHCRRHOOOIOHCHOCRHOCOORCOIRCIR = var2;
      }

      @Override
      public String HIICCIHHOOICHCIRIHIICHIOOIOIOI(String var1) {
         return this.HCIOIHIHRCHHHOOHIRIOIRIRIROCRH.HIICCIHHOOICHCIRIHIICHIOOIOIOI(this.HHCRRHOOOIOHCHOCRHOCOORCOIRCIR.HIICCIHHOOICHCIRIHIICHIOOIOIOI(var1));
      }

      @Override
      public String reverse(String var1) {
         var1 = this.HCIOIHIHRCHHHOOHIRIOIRIRIROCRH.reverse(var1);
         if (var1 != null) {
            var1 = this.HHCRRHOOOIOHCHOCRHOCOORCOIRCIR.reverse(var1);
         }

         return var1;
      }

      @Override
      public String toString() {
         return "[ChainedTransformer(" + this.HCIOIHIHRCHHHOOHIRIOIRIRIROCRH + ", " + this.HHCRRHOOOIOHCHOCRHOCOORCOIRCIR + ")]";
      }
   }
}
