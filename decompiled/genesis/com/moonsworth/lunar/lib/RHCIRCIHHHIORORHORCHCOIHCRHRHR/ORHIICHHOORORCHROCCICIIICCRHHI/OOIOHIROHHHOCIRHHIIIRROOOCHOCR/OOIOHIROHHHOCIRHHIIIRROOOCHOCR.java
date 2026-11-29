package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR implements Serializable {
   private static final long OIORCIHIOHHRHOHOIHHRROIIHIRHII = 1L;
   private static final String[] RORCRIHHOCICCOCRHCCIOCOIOHCRCO = new String[0];
   private static final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] ICCIHHIIRRCROIRCOHRHRHCRHIRICC = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[0];
   private static final OOIOHIROHHHOCIRHHIIIRROOOCHOCR RORRHIIOHHRIRHOIHCHRHIIOOOHHRO = new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
      RORCRIHHOCICCOCRHCCIOCOIOHCRCO, ICCIHHIIRRCROIRCOHRHRHCRHIRICC, null
   );
   private final String[] HOHRHICHICCHRCCHRIHRRCHCHCCRRR;
   private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] ORHROICHCOHCIOIICCROOHIOHRHROR;
   private final String[] CIIRHCCHHCOCHIROHHRCHRROCHORRH;
   private final int IRROOHHHROHHCRROHRCIRHCHIIIOHC;

   private OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
      String[] var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var2,
      String[] var3
   ) {
      this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR = var1 == null ? RORCRIHHOCICCOCRHCCIOCOIOHCRCO : var1;
      this.ORHROICHCOHCIOIICCROOHIOHRHROR = var2 == null ? ICCIHHIIRRCROIRCOHRHRHCRHIRICC : var2;
      if (this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR.length != this.ORHROICHCOHCIOIICCROOHIOHRHROR.length) {
         throw new IllegalArgumentException(
            "Mismatching names (" + this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR.length + "), types (" + this.ORHROICHCOHCIOIICCROOHIOHRHROR.length + ")"
         );
      } else {
         this.CIIRHCCHHCOCHIROHHRCHRROCHORRH = var3;
         this.IRROOHHHROHHCRROHRCIRHCHIIIOHC = Arrays.hashCode((Object[])this.ORHROICHCOHCIOIICCROOHIOHRHROR);
      }
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR CHCORIROHOHHHCOOICCRCIORIOCIIH() {
      return RORRHIIOHHRIRHOIHCHRHIIOOOHHRO;
   }

   protected Object readResolve() {
      return this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR != null && this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR.length != 0 ? this : RORRHIIOHHRIRHOIHCHRHIIOOOHHRO;
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Class<?> var0, List<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var1
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var2 = var1 != null
            && !var1.isEmpty()
         ? var1.toArray(ICCIHHIIRRCROIRCOHRHRHCRHIRICC)
         : ICCIHHIIRRCROIRCOHRHRHCRHIRICC;
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var2);
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Class<?> var0, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var1
   ) {
      if (var1 == null) {
         var1 = ICCIHHIIRRCROIRCOHRHRHCRHIRICC;
      } else {
         switch (var1.length) {
            case 1:
               return CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1[0]);
            case 2:
               return ORHIICHHOORORCHROCCICIIICCRHHI(var0, var1[0], var1[1]);
         }
      }

      TypeVariable[] var2 = var0.getTypeParameters();
      String[] var3;
      if (var2 != null && var2.length != 0) {
         int var4 = var2.length;
         var3 = new String[var4];

         for (int var5 = 0; var5 < var4; var5++) {
            var3[var5] = var2[var5].getName();
         }
      } else {
         var3 = RORCRIHHOCICCOCRHCCIOCOIOHCRCO;
      }

      if (var3.length != var1.length) {
         throw new IllegalArgumentException(
            "Cannot create TypeBindings for class "
               + var0.getName()
               + " with "
               + var1.length
               + " type parameter"
               + (var1.length == 1 ? "" : "s")
               + ": class expects "
               + var3.length
         );
      } else {
         return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var3, var1, null);
      }
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR CCCRIROROCORHRRIIOCIOHRCROIOHH(
      Class<?> var0, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      TypeVariable[] var2 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRROCCCCIRRCRCIHRRCOIOHCCOHHIH(var0);
      int var3 = var2 == null ? 0 : var2.length;
      if (var3 != 1) {
         throw new IllegalArgumentException("Cannot create TypeBindings for class " + var0.getName() + " with 1 type parameter: class expects " + var3);
      } else {
         return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
            new String[]{var2[0].getName()},
            new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[]{var1},
            null
         );
      }
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR ORHIICHHOORORCHROCCICIIICCRHHI(
      Class<?> var0,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      TypeVariable[] var3 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var0);
      int var4 = var3 == null ? 0 : var3.length;
      if (var4 != 2) {
         throw new IllegalArgumentException("Cannot create TypeBindings for class " + var0.getName() + " with 2 type parameters: class expects " + var4);
      } else {
         return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
            new String[]{var3[0].getName(), var3[1].getName()},
            new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[]{var1, var2},
            null
         );
      }
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR RCOORCCHCORROOCRICIICHHOIOROOI(
      List<String> var0, List<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var1
   ) {
      return var0 != null && !var0.isEmpty() && var1 != null && !var1.isEmpty()
         ? new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var0.toArray(RORCRIHHOCICCOCRHCCIOCOIOHCRCO), var1.toArray(ICCIHHIIRRCROIRCOHRHRHCRHIRICC), null)
         : RORRHIIOHHRIRHOIHCHRHIIOOOHHRO;
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR RCOORCCHCORROOCRICIICHHOIOROOI(
      Class<?> var0, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      TypeVariable[] var2 = var0.getTypeParameters();
      int var3 = var2 == null ? 0 : var2.length;
      if (var3 == 0) {
         return RORRHIIOHHRIRHOIHCHRHIIOOOHHRO;
      } else if (var3 != 1) {
         throw new IllegalArgumentException("Cannot create TypeBindings for class " + var0.getName() + " with 1 type parameter: class expects " + var3);
      } else {
         return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
            new String[]{var2[0].getName()},
            new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[]{var1},
            null
         );
      }
   }

   public static OOIOHIROHHHOCIRHHIIIRROOOCHOCR OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Class<?> var0, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var1
   ) {
      TypeVariable[] var2 = var0.getTypeParameters();
      if (var2 != null && var2.length != 0) {
         if (var1 == null) {
            var1 = ICCIHHIIRRCROIRCOHRHRHCRHIRICC;
         }

         int var3 = var2.length;
         String[] var4 = new String[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            var4[var5] = var2[var5].getName();
         }

         if (var4.length != var1.length) {
            throw new IllegalArgumentException(
               "Cannot create TypeBindings for class "
                  + var0.getName()
                  + " with "
                  + var1.length
                  + " type parameter"
                  + (var1.length == 1 ? "" : "s")
                  + ": class expects "
                  + var4.length
            );
         } else {
            return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var4, var1, null);
         }
      } else {
         return RORRHIIOHHRIRHOIHCHRHIIOOOHHRO;
      }
   }

   public OOIOHIROHHHOCIRHHIIIRROOOCHOCR RRCCHCIOCICIIRRIORROORCROIOOCH(String var1) {
      int var2 = this.CIIRHCCHHCOCHIROHHRCHRROCHORRH == null ? 0 : this.CIIRHCCHHCOCHIROHHRCHRROCHORRH.length;
      String[] var3 = var2 == 0 ? new String[1] : Arrays.copyOf(this.CIIRHCCHHCOCHIROHHRCHRROCHORRH, var2 + 1);
      var3[var2] = var1;
      return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR, this.ORHROICHCOHCIOIICCROOHIOHRHROR, var3);
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IHHHCHIRCICIOCHCRCCHRORHRRHOHR(
      String var1
   ) {
      int var2 = 0;

      for (int var3 = this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR.length; var2 < var3; var2++) {
         if (var1.equals(this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR[var2])) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4 = this.ORHROICHCOHCIOIICCROOHIOHRHROR[var2];
            if (var4 instanceof IHCOHCICCORIIRCIRIORIICICHOIRC) {
               IHCOHCICCORIIRCIRIORIICICHOIRC var5 = (IHCOHCICCORIIRCIRIORIICICHOIRC)var4;
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var6 = var5.IHORCIROIHIICIORCRIICIOCHRIRCO();
               if (var6 != null) {
                  var4 = var6;
               }
            }

            return var4;
         }
      }

      return null;
   }

   private boolean HIHHHOHOIIRCHHORHOCRORHORIIOHO() {
      for (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4 : this.ORHROICHCOHCIOIICCROOHIOHRHROR) {
         if (var4 instanceof RCOORCCHCORROOCRICIICHHOIOROOI) {
            return true;
         }
      }

      return false;
   }

   public boolean isEmpty() {
      return this.ORHROICHCOHCIOIICCROOHIOHRHROR.length == 0;
   }

   public int size() {
      return this.ORHROICHCOHCIOIICCROOHIOHRHROR.length;
   }

   public String IORICOIRRCHROOHIRCRCOROIICHCIO(int var1) {
      return var1 >= 0 && var1 < this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR.length ? this.HOHRHICHICCHRCCHRIHRRCHCHCCRRR[var1] : null;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI HRRCRHIOHHCOCIOCHHHROHHIICHROI(
      int var1
   ) {
      return var1 >= 0 && var1 < this.ORHROICHCOHCIOIICCROOHIOHRHROR.length ? this.ORHROICHCOHCIOIICCROOHIOHRHROR[var1] : null;
   }

   public List<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> RHCCOIOHCIIIRHICOIOROIRCIORRIR() {
      return this.ORHROICHCOHCIOIICCROOHIOHRHROR.length == 0 ? Collections.emptyList() : Arrays.asList(this.ORHROICHCOHCIOIICCROOHIOHRHROR);
   }

   public boolean ICIRROCRCOIOOOHHOCIRCOHIROCORR(String var1) {
      if (this.CIIRHCCHHCOCHIROHHRCHRROCHORRH != null) {
         int var2 = this.CIIRHCCHHCOCHIROHHRCHRROCHORRH.length;

         while (--var2 >= 0) {
            if (var1.equals(this.CIIRHCCHHCOCHIROHHRCHRROCHORRH[var2])) {
               return true;
            }
         }
      }

      return false;
   }

   public Object RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(Class<?> var1) {
      return this.HIHHHOHOIIRCHHORHOCRORHORIIOHO()
         ? null
         : new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.ORHROICHCOHCIOIICCROOHIOHRHROR, this.IRROOHHHROHHCRROHRCIRHCHIIIOHC);
   }

   @Override
   public String toString() {
      if (this.ORHROICHCOHCIOIICCROOHIOHRHROR.length == 0) {
         return "<>";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append('<');
         int var2 = 0;

         for (int var3 = this.ORHROICHCOHCIOIICCROOHIOHRHROR.length; var2 < var3; var2++) {
            if (var2 > 0) {
               var1.append(',');
            }

            String var4 = this.ORHROICHCOHCIOIICCROOHIOHRHROR[var2].getGenericSignature();
            var1.append(var4);
         }

         var1.append('>');
         return var1.toString();
      }
   }

   @Override
   public int hashCode() {
      return this.IRROOHHHROHHCRROHRCIRHCHIIIOHC;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         var1, this.getClass()
      )) {
         return false;
      } else {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2 = (OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var1;
         return this.IRROOHHHROHHCRROHRCIRHCHIIIOHC == var2.IRROOHHHROHHCRROHRCIRHCHIIIOHC
            && Arrays.equals((Object[])this.ORHROICHCOHCIOIICCROOHIOHRHROR, (Object[])var2.ORHROICHCOHCIOIICCROOHIOHRHROR);
      }
   }

   protected com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] CORRORHCHIIIICRCCOCHOOIHOIROCI() {
      return this.ORHROICHCOHCIOIICCROOHIOHRHROR;
   }

   static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private static final TypeVariable<?>[] IIIOIHOIOCCIIIORIRRIHHIHRHIIIC = AbstractList.class.getTypeParameters();
      private static final TypeVariable<?>[] IROROOCHCHCHIHCOOOHIHHRIRHIOHH = Collection.class.getTypeParameters();
      private static final TypeVariable<?>[] OCICROIOIHOIROIIIOOCCCOIRRRIOI = Iterable.class.getTypeParameters();
      private static final TypeVariable<?>[] RCICICHHOORHRICCHHRICCIOIIHIOI = List.class.getTypeParameters();
      private static final TypeVariable<?>[] HIIOOCHCCOIIOOCOHOCRCCIRHICHCR = ArrayList.class.getTypeParameters();
      private static final TypeVariable<?>[] HOHCHHRIOHCHCIIIIIOCOCCCCRRCHR = Map.class.getTypeParameters();
      private static final TypeVariable<?>[] IIHIRHIROOORRIOIHOOHIHRCIIIIIO = HashMap.class.getTypeParameters();
      private static final TypeVariable<?>[] HHHCCRIICCRHORCRCHOHHRHCHHOICO = LinkedHashMap.class.getTypeParameters();

      public static TypeVariable<?>[] IRROCCCCIRRCRCIHRRCOIOHCCOHHIH(Class<?> var0) {
         if (var0 == Collection.class) {
            return IROROOCHCHCHIHCOOOHIHHRIRHIOHH;
         } else if (var0 == List.class) {
            return RCICICHHOORHRICCHHRICCIOIIHIOI;
         } else if (var0 == ArrayList.class) {
            return HIIOOCHCCOIIOOCOHOCRCCIRHICHCR;
         } else if (var0 == AbstractList.class) {
            return IIIOIHOIOCCIIIORIRRIHHIHRHIIIC;
         } else {
            return var0 == Iterable.class ? OCICROIOIHOIROIIIOOCCCOIRRRIOI : var0.getTypeParameters();
         }
      }

      public static TypeVariable<?>[] RHRCOIOIHCOCRCIORROCCOCRIRHCIH(Class<?> var0) {
         if (var0 == Map.class) {
            return HOHCHHRIOHCHCIIIIIOCOCCCCRRCHR;
         } else if (var0 == HashMap.class) {
            return IIHIRHIROOORRIOIHOOHIHRCIIIIIO;
         } else {
            return var0 == LinkedHashMap.class ? HHHCCRIICCRHORCRCHOHHRHCHHOICO : var0.getTypeParameters();
         }
      }
   }

   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final Class<?> HRCIHCCCCCHOOOHHHHRRHRCRCIROIH;
      private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] RHROICIIHIOOROCRIIIOCHOOIHCIRR;
      private final int ORIHHRRCRHOHIROCORCIIHRORHIORC;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Class<?> var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var2, int var3
      ) {
         this.HRCIHCCCCCHOOOHHHHRRHRCRCIROIH = var1;
         this.RHROICIIHIOOROCRIIIOCHOOIHCIRR = var2;
         this.ORIHHRRCRHOHIROCORCIIHRORHIORC = 31 * var1.hashCode() + var3;
      }

      @Override
      public int hashCode() {
         return this.ORIHHRRCRHOHIROCORCIIHRORHIORC;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (var1.getClass() != this.getClass()) {
            return false;
         } else {
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            if (this.ORIHHRRCRHOHIROCORCIIHRORHIORC == var2.ORIHHRRCRHOHIROCORCIIHRORHIORC
               && this.HRCIHCCCCCHOOOHHHHRRHRCRCIROIH == var2.HRCIHCCCCCHOOOHHHHRRHRCRCIROIH) {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var3 = var2.RHROICIIHIOOROCRIIIOCHOOIHCIRR;
               int var4 = this.RHROICIIHIOOROCRIIIOCHOOIHCIRR.length;
               if (var4 == var3.length) {
                  for (int var5 = 0; var5 < var4; var5++) {
                     if (!this.RHROICIIHIOOROCRIIIOCHOOIHCIRR[var5].equals(var3[var5])) {
                        return false;
                     }
                  }

                  return true;
               }
            }

            return false;
         }
      }

      @Override
      public String toString() {
         return this.HRCIHCCCCCHOOOHHHHRRHRCRCIROIH.getName() + "<>";
      }
   }
}
