package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class OHOICORIHCIHIRCCHHCIRHIIICOOIH implements Serializable {
   private static final long IHHOOCCHCRHOHIHIOCRCORICIHRCOO = 1L;
   protected final CIORRIHHOHCOOOHRIIRORCORIIOIRH CIHRRRICOORIROOOCRHIRRHHCIHHIR;

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1) {
      this.CIHRRRICOORIROOOCRHIRRHHCIHHIR = var1;
   }

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1) {
      return var1 == this.CIHRRRICOORIROOOCRHIRRHHCIHHIR ? this : new OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1);
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CHIOOHRCOHCCRCOHRRCIHIHIRIHCRO(
      String var1
   ) {
      OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = new OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.trim());
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var2
      );
      if (var2.hasMoreTokens()) {
         throw this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, "Unexpected tokens after complete type");
      } else {
         return var3;
      }
   }

   protected com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      if (!var1.hasMoreTokens()) {
         throw this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, "Unexpected end-of-string");
      } else {
         Class var2 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.nextToken(), var1);
         if (var1.hasMoreTokens()) {
            String var3 = var1.nextToken();
            if ("<".equals(var3)) {
               List var4 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var4);
               return this.CIHRRRICOORIROOOCRHIRRHHCIHHIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, var2, var5);
            }

            var1.RHHCOIHOOOOOOOCHOHRHCRCHRCOCIH(var3);
         }

         return this.CIHRRRICOORIROOOCRHIRRHHCIHHIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, var2, OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CHCORIROHOHHHCOOICCRCIORIOCIIH());
      }
   }

   protected List<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      ArrayList var2 = new ArrayList();

      while (var1.hasMoreTokens()) {
         var2.add(this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1));
         if (!var1.hasMoreTokens()) {
            break;
         }

         String var3 = var1.nextToken();
         if (">".equals(var3)) {
            return var2;
         }

         if (!",".equals(var3)) {
            throw this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, "Unexpected token '" + var3 + "', expected ',' or '>')");
         }
      }

      throw this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, "Unexpected end-of-string");
   }

   protected Class<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2) {
      try {
         return this.CIHRRRICOORIROOOCRHIRRHHCIHHIR.findClass(var1);
      } catch (Exception var4) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
            var4
         );
         throw this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, "Cannot locate class '" + var1 + "', problem: " + var4.getMessage());
      }
   }

   protected IllegalArgumentException RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, String var2) {
      return new IllegalArgumentException(
         String.format("Failed to parse type '%s' (remaining: '%s'): %s", var1.OIICRCHOIORCROIRCOIIHCHIICOCIR(), var1.RIOIOIOHRROICORCCCCOOOIIRRIORO(), var2)
      );
   }

   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends StringTokenizer {
      protected final String RIRIRCHOOIHOCRIHIOHIICOHRROORI;
      protected int _index;
      protected String OICIORORRRHIIIHIRROHIHOIIOOCOO;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1) {
         super(var1, "<,>", true);
         this.RIRIRCHOOIHOCRIHIOHIICOHRROORI = var1;
      }

      @Override
      public boolean hasMoreTokens() {
         return this.OICIORORRRHIIIHIRROHIHOIIOOCOO != null || super.hasMoreTokens();
      }

      @Override
      public String nextToken() {
         String var1;
         if (this.OICIORORRRHIIIHIRROHIHOIIOOCOO != null) {
            var1 = this.OICIORORRRHIIIHIRROHIHOIIOOCOO;
            this.OICIORORRRHIIIHIRROHIHOIIOOCOO = null;
         } else {
            var1 = super.nextToken();
            this._index = this._index + var1.length();
            var1 = var1.trim();
         }

         return var1;
      }

      public void RHHCOIHOOOOOOOCHOHRHCRCHRCOCIH(String var1) {
         this.OICIORORRRHIIIHIRROHIHOIIOOCOO = var1;
      }

      public String OIICRCHOIORCROIRCOIIHCHIICOCIR() {
         return this.RIRIRCHOOIHOCRIHIOHIICOHRROORI;
      }

      public String RIOIOIOHRROICORCCCCOOOIIRRIORO() {
         return this.RIRIRCHOOIHOCRIHIOHIICOHRROORI.substring(this._index);
      }
   }
}
