package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import java.util.Collection;
import java.util.Map;

public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI extends IROORICIORORHHCIRCHOCRHIOOCHHR {
   private static final long RHOCIRCROCHOORHCIOHCHRRHHIHOOR = 1L;

   protected IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(Class<?> var1) {
      this(var1, OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CHCORIROHOHHHCOOICCRCIORIOCIIH(), null, null);
   }

   protected IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
      Class<?> var1,
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var4
   ) {
      this(var1, var2, var3, var4, null, null, false);
   }

   protected IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      super(var1);
   }

   protected IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
      Class<?> var1,
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var4,
      Object var5,
      Object var6,
      boolean var7
   ) {
      super(var1, var2, var3, var4, (var2 == null ? OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CHCORIROHOHHHCOOICCRCIORIOCIIH() : var2).hashCode(), var5, var6, var7);
   }

   protected IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
      Class<?> var1,
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var4,
      int var5,
      Object var6,
      Object var7,
      boolean var8
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RIRRRRHROROHICHICRORICRCRHORCO(Class<?> var0) {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0, null, null, null, null, null, false);
   }

   @Deprecated
   public static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CIHIORCICOOCHOHOIRIICICOIRRRHI(Class<?> var0) {
      if (Map.class.isAssignableFrom(var0)) {
         throw new IllegalArgumentException("Cannot construct SimpleType for a Map (class: " + var0.getName() + ")");
      } else if (Collection.class.isAssignableFrom(var0)) {
         throw new IllegalArgumentException("Cannot construct SimpleType for a Collection (class: " + var0.getName() + ")");
      } else if (var0.isArray()) {
         throw new IllegalArgumentException("Cannot construct SimpleType for an array (class: " + var0.getName() + ")");
      } else {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CHCORIROHOHHHCOOICCRCIORIOCIIH();
         return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0, var1, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.getSuperclass(), var1), null, null, null, false);
      }
   }

   @Deprecated
   @Override
   protected com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OHOIRHHIIHOICOHCOCICHIOHICCCOH(
      Class<?> var1
   ) {
      if (this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR == var1) {
         return this;
      } else if (!this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR.isAssignableFrom(var1)) {
         return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
            var1,
            this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
            this,
            this.RORRCCCRHHIHHHCOOOOCOCRROOHHOO,
            this.OCICOICOROOOCIRHIOCOOICCRHHORO,
            this.HHIIHHHOCRIOOHROORHHOHCICRRCHR,
            this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
         );
      } else {
         Class var2 = var1.getSuperclass();
         if (var2 == this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR) {
            return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
               var1,
               this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
               this,
               this.RORRCCCRHHIHHHCOOOOCOCRROOHHOO,
               this.OCICOICOROOOCIRHIOCOOICCRHHORO,
               this.HHIIHHHOCRIOOHROORHHOHCICRRCHR,
               this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
            );
         } else if (var2 != null && this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR.isAssignableFrom(var2)) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var9 = this.OHOIRHHIIHOICOHCOCICHIOHICCCOH(
               var2
            );
            return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
               var1,
               this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
               var9,
               null,
               this.OCICOICOROOOCIRHIOCOOICCRHHORO,
               this.HHIIHHHOCRIOOHROORHHOHCICRRCHR,
               this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
            );
         } else {
            Class[] var3 = var1.getInterfaces();

            for (Class var7 : var3) {
               if (var7 == this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR) {
                  return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                     var1,
                     this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
                     null,
                     new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[]{this},
                     this.OCICOICOROOOCIRHIOCOOICCRHHORO,
                     this.HHIIHHHOCRIOOHROORHHOHCICRRCHR,
                     this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
                  );
               }

               if (this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR.isAssignableFrom(var7)) {
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var8 = this.OHOIRHHIIHOICOHCOCICHIOHICCCOH(
                     var7
                  );
                  return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                     var1,
                     this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
                     null,
                     new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[]{var8},
                     this.OCICOICOROOOCIRHIOCOOICCRHHORO,
                     this.HHIIHHHOCRIOOHROORHHOHCICRRCHR,
                     this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
                  );
               }
            }

            throw new IllegalArgumentException(
               "Internal error: Cannot resolve sub-type for Class " + var1.getName() + " to " + this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR.getName()
            );
         }
      }
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CRRCORCHIOCRROCCCHRORCOORCCRCI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OCHCIHOHOCCOORRICCIIICIIIHCCCI(Object var1) {
      return this.HHIIHHHOCRIOOHROORHHOHCICRRCHR == var1
         ? this
         : new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
            this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR,
            this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
            this.ICCHHRORHRCRHIOICRIRIRHCCRRHIR,
            this.RORRCCCRHHIHHHCOOOOCOCRROOHHOO,
            this.OCICOICOROOOCIRHIOCOOICCRHHORO,
            var1,
            this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
         );
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IHICHIROICICHRRHOCORCHHOHCICHI(
      Object var1
   ) {
      throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI COIRIHOIHCIRIIRCOCRHCCRRCCCRIH(Object var1) {
      return var1 == this.OCICOICOROOOCIRHIOCOOICCRHHORO
         ? this
         : new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
            this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR,
            this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
            this.ICCHHRORHRCRHIOICRIRIRHCCRRHIR,
            this.RORRCCCRHHIHHHCOOOOCOCRROOHHOO,
            var1,
            this.HHIIHHHOCRIOOHROORHHOHCICRRCHR,
            this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
         );
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI COHCHIIOORIOIHOORRHORCCICIHCHO(Object var1) {
      throw new IllegalArgumentException("Simple types have no content types; cannot call withContenValueHandler()");
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CRHOORCCOOCOCICIRORHCOOOCRIIOI() {
      return this.ICCRCCRORORORRHIHRIHHCOIRRIOOC
         ? this
         : new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
            this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR,
            this.IRICCICIROHRRHOHRIRIORIRCIHOCI,
            this.ICCHHRORHRCRHIOICRIRIRHCCRRHIR,
            this.RORRCCCRHHIHHHCOOOOCOCRROOHHOO,
            this.OCICOICOROOOCIRHIOCOOICCRHHORO,
            this.HHIIHHHOCRIOOHROORHHOHCICRRCHR,
            true
         );
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Class<?> var1,
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI[] var4
   ) {
      return null;
   }

   @Override
   protected String CRCIIHRRIHHRCOCOHCOIORIIHCCHCC() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR.getName());
      int var2 = this.IRICCICIROHRRHOHRIRIORIRCIHOCI.size();
      if (var2 > 0 && this.RHIHIHRRHCCCROCOORRCHCOICHRIOI(var2)) {
         var1.append('<');

         for (int var3 = 0; var3 < var2; var3++) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4 = this.OCORIRCIIOIOICRCCROCRIHROORICH(
               var3
            );
            if (var3 > 0) {
               var1.append(',');
            }

            var1.append(var4.CRCRCRROOCIIRIICIRIICRORRCIRHO());
         }

         var1.append('>');
      }

      return var1.toString();
   }

   @Override
   public boolean CICRHOCRHCIRORIHRRRROHCIIHOCHO() {
      return false;
   }

   @Override
   public boolean IIICHCRHIHRICHOIIIICRRORIICIII() {
      return false;
   }

   @Override
   public StringBuilder RCOORCCHCORROOCRICIICHHOIOROOI(StringBuilder var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR, var1, true);
   }

   @Override
   public StringBuilder CCCRIROROCORHRRIIOCIOHRCROIOHH(StringBuilder var1) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR, var1, false);
      int var2 = this.IRICCICIROHRRHOHRIRIORIRCIHOCI.size();
      if (var2 > 0) {
         var1.append('<');

         for (int var3 = 0; var3 < var2; var3++) {
            var1 = this.OCORIRCIIOIOICRCCROCRIHROORICH(var3).CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
         }

         var1.append('>');
      }

      var1.append(';');
      return var1;
   }

   private static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Class<?> var0, OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1
   ) {
      if (var0 == null) {
         return null;
      } else if (var0 == Object.class) {
         return CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIROIRIHIOOHHHHCCRROHOHRCRHCOO();
      } else {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0.getSuperclass(), var1
         );
         return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0, var1, var2, null, null, null, false);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(40);
      var1.append("[simple type, class ").append(this.CRCIIHRRIHHRCOCOHCOIORIIHCCHCC()).append(']');
      return var1.toString();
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
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var1;
         if (var2.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR != this.RIHHHRRRHIHCOOIRHRRIOOHHIICIOR) {
            return false;
         } else {
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR var3 = this.IRICCICIROHRRHOHRIRIORIRCIHOCI;
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4 = var2.IRICCICIROHRRHOHRIRIORIRCIHOCI;
            return var3.equals(var4);
         }
      }
   }
}
