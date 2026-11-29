package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

public final class IROORICIORORHHCIRCHOCRHIOOCHHR extends CRROROCORRCIRRHIIORHICIRIHICIH {
   private static final long RHOHOORHCRROHIROIOHHOOOHRORRRR = 1L;
   protected final OOIOHIROHHHOCIRHHIIIRROOOCHOCR IRHHOHCOIHHHRROOCRCCIHHOIICOOO;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI HROICICCHRHCOOCICICRICHCORIHOI;
   protected final int CIIROOIIOOORHRRHOHORIOHHICRICO;

   public IROORICIORORHHCIRCHOCRHIOOCHHR(
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3,
      OHOICORIHCIHIRCCHHCIRHIIICOOIH var4,
      int var5
   ) {
      super(var3, var4);
      this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO = var1;
      this.HROICICCHRHCOOCICICRICHCORIHOI = var2;
      this.CIIROOIIOOORHRRHOHORIOHHICRICO = var5;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR CCCRIROROCORHRRIIOCIOHRCROIOHH(OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      return var1 == this.RHRRRICIIRHCHCOOHHOCHHRRIROCOO
         ? this
         : this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.CIIROOIIOOORHRRHOHORIOHHICRICO, var1);
   }

   @Override
   public AnnotatedElement HOOOCOIHROHCICIOHHIHOOOHRORICC() {
      return null;
   }

   @Override
   public int getModifiers() {
      return this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO.getModifiers();
   }

   @Override
   public String getName() {
      return "";
   }

   @Override
   public Class<?> getRawType() {
      return this.HROICICCHRHCOOCICICRICHCORIHOI.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getType() {
      return this.HROICICCHRHCOOCICICRICHCORIHOI;
   }

   @Override
   public Class<?> getDeclaringClass() {
      return this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO.getDeclaringClass();
   }

   @Override
   public Member RCHROOCIORIHIOCCHOHHCCRIHHHOOC() {
      return this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO.RCHROOCIORIHIOCCHOHHCCRIHHHOOC();
   }

   @Override
   public void HOHIHIIOOCICCHCHRCOIRRHIHICOHO(Object var1, Object var2) {
      throw new UnsupportedOperationException("Cannot call setValue() on constructor parameter of " + this.getDeclaringClass().getName());
   }

   @Override
   public Object getValue(Object var1) {
      throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of " + this.getDeclaringClass().getName());
   }

   public Type HOCOOOHCORRIOCCIOIHCOHHICRCROO() {
      return this.HROICICCHRHCOOCICICRICHCORIHOI;
   }

   public OOIOHIROHHHOCIRHHIIIRROOOCHOCR HCHICOROORROROROHRRHCHIOCIIRCI() {
      return this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO;
   }

   public int getIndex() {
      return this.CIIROOIIOOORHRRHOHORIOHHICRICO;
   }

   @Override
   public int hashCode() {
      return this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO.hashCode() + this.CIIROOIIOOORHRRHOHORIOHHICRICO;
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
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
         return var2.IRHHOHCOIHHHRROOCRCCIHHOIICOOO.equals(this.IRHHOHCOIHHHRROOCRCCIHHOIICOOO)
            && var2.CIIROOIIOOORHRRHOHORIOHHICRICO == this.CIIROOIIOOORHRRHOHORIOHHICRICO;
      }
   }

   @Override
   public String toString() {
      return "[parameter #" + this.getIndex() + ", annotations: " + this.RHRRRICIIRHCHCOOHHOCHHRRIROCOO + "]";
   }
}
