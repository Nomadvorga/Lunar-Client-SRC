package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

public final class RCOORCCHCORROOCRICIICHHOIOROOI extends OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   private static final long IOCHOOHCOIRHIIORCOOHHHOCIHRIOH = 1L;
   protected final Constructor<?> IOCCRRHHICCCRORIHRCRROOIOOOIHC;
   protected RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OHRRIHHOHOHIOCRHHHICROIOIOHIRR;

   public RCOORCCHCORROOCRICIICHHOIOROOI(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Constructor<?> var2, OHOICORIHCIHIRCCHHCIRHIIICOOIH var3, OHOICORIHCIHIRCCHHCIRHIIICOOIH[] var4
   ) {
      super(var1, var3, var4);
      if (var2 == null) {
         throw new IllegalArgumentException("Null constructor not allowed");
      } else {
         this.IOCCRRHHICCCRORIHRCRROOIOOOIHC = var2;
      }
   }

   protected RCOORCCHCORROOCRICIICHHOIOROOI(RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      super(null, null, null);
      this.IOCCRRHHICCCRORIHRCRROOIOOOIHC = null;
      this.OHRRIHHOHOHIOCRHHHICROIOIOHIRR = var1;
   }

   public RCOORCCHCORROOCRICIICHHOIOROOI RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      return new RCOORCCHCORROOCRICIICHHOIOROOI(
         this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI, this.IOCCRRHHICCCRORIHRCRROOIOOOIHC, var1, this.CCRROIIROOHIOHIHIIHOROOCRHIRHC
      );
   }

   public Constructor<?> COCRRIROCCIIIRRRROCRCRRHICHRCO() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC;
   }

   @Override
   public int getModifiers() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getModifiers();
   }

   @Override
   public String getName() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getName();
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getType() {
      return this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI.IHCOHCICCORIIRCIRIORIICICHOIRC(this.getRawType());
   }

   @Override
   public Class<?> getRawType() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getDeclaringClass();
   }

   @Override
   public int ICCRCCORHIIHIIOIIRCRCHCIROCIHH() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getParameterCount();
   }

   @Override
   public Class<?> RHIROORRROHOCICORHHOHHIOIIIOOO(int var1) {
      Class[] var2 = this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getParameterTypes();
      return var1 >= var2.length ? null : var2[var1];
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CHOOHCHCORCRHCHHIRCCHRIHHIOCCO(
      int var1
   ) {
      Type[] var2 = this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getGenericParameterTypes();
      return var1 >= var2.length ? null : this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI.IHCOHCICCORIIRCIRIORIICICHOIRC(var2[var1]);
   }

   @Deprecated
   @Override
   public Type CIHCIRRCHIORCCRIRIOOHRCHICOIHI(int var1) {
      Type[] var2 = this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getGenericParameterTypes();
      return var1 >= var2.length ? null : var2[var1];
   }

   @Override
   public final Object call() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.newInstance((Object[])null);
   }

   @Override
   public final Object call(Object[] var1) {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.newInstance(var1);
   }

   @Override
   public final Object RCHIOHOOCOICOCIIHOIRCRIHIOHICC(Object var1) {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.newInstance(var1);
   }

   @Override
   public Class<?> getDeclaringClass() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getDeclaringClass();
   }

   @Override
   public Member RCHROOCIORIHIOCCHOHHCCRIHHHOOC() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC;
   }

   @Override
   public void HOHIHIIOOCICCHCHRCOIRRHIHICOHO(Object var1, Object var2) {
      throw new UnsupportedOperationException("Cannot call setValue() on constructor of " + this.getDeclaringClass().getName());
   }

   @Override
   public Object getValue(Object var1) {
      throw new UnsupportedOperationException("Cannot call getValue() on constructor of " + this.getDeclaringClass().getName());
   }

   @Override
   public String toString() {
      int var1 = this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getParameterCount();
      return String.format(
         "[constructor for %s (%d arg%s), annotations: %s",
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
            this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getDeclaringClass()
         ),
         var1,
         var1 == 1 ? "" : "s",
         this.RHRRRICIIRHCHCOOHHOCHHRRIROCOO
      );
   }

   @Override
   public int hashCode() {
      return this.IOCCRRHHICCCRORIHRCRROOIOOOIHC.getName().hashCode();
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
         RCOORCCHCORROOCRICIICHHOIOROOI var2 = (RCOORCCHCORROOCRICIICHHOIOROOI)var1;
         return var2.IOCCRRHHICCCRORIHRCRROOIOOOIHC == null
            ? this.IOCCRRHHICCCRORIHRCRROOIOOOIHC == null
            : var2.IOCCRRHHICCCRORIHRCRROOIOOOIHC.equals(this.IOCCRRHHICCCRORIHRCRROOIOOOIHC);
      }
   }

   Object writeReplace() {
      return new RCOORCCHCORROOCRICIICHHOIOROOI(new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IOCCRRHHICCCRORIHRCRROOIOOOIHC));
   }

   Object readResolve() {
      Class var1 = this.OHRRIHHOHOHIOCRHHHICROIOIOHIRR.clazz;

      try {
         Constructor var2 = var1.getDeclaredConstructor(this.OHRRIHHOHOHIOCRHHHICROIOIOHIRR.HCOHROIRCOOCCHHROIICIRRIRRCIHO);
         if (!var2.isAccessible()) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2, false
            );
         }

         return new RCOORCCHCORROOCRICIICHHOIOROOI(null, var2, null, null);
      } catch (Exception var3) {
         throw new IllegalArgumentException(
            "Could not find constructor with "
               + this.OHRRIHHOHOHIOCRHHHICROIOIOHIRR.HCOHROIRCOOCCHHROIICIRRIRRCIHO.length
               + " args from Class '"
               + var1.getName()
         );
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
      private static final long OOICIRRHCOCCOIROHCHHRHICHCIIRI = 1L;
      protected Class<?> clazz;
      protected Class<?>[] HCOHROIRCOOCCHHROIICIRRIRRCIHO;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Constructor<?> var1) {
         this.clazz = var1.getDeclaringClass();
         this.HCOHROIRCOOCCHHROIICIRRIRRCIHO = var1.getParameterTypes();
      }
   }
}
