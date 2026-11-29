package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

public final class CRRCORCHIOCRROCCCHRORCOORCCRCI extends CRROROCORRCIRRHIIORHICIRIHICIH implements Serializable {
   private static final long OOHROCRIHRHHRHRRCRCHIHIRHCCHRC = 1L;
   protected final transient Field RRHCCOIRICIRHHORCCRRCHHOCHIHRO;
   protected CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RCOCHRCHIOCHIIIIOIRCHHIIIRORCC;

   public CRRCORCHIOCRROCCCHRORCOORCCRCI(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Field var2, OHOICORIHCIHIRCCHHCIRHIIICOOIH var3) {
      super(var1, var3);
      this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO = var2;
   }

   public CRRCORCHIOCRROCCCHRORCOORCCRCI ORHIICHHOORORCHROCCICIIICCRHHI(OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI, this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO, var1);
   }

   protected CRRCORCHIOCRROCCCHRORCOORCCRCI(CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      super(null, null);
      this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO = null;
      this.RCOCHRCHIOCHIIIIOIRCHHIIIRORCC = var1;
   }

   public Field IOOIHCCIRCCIICIHIRHIRRROIRCHOO() {
      return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO;
   }

   @Override
   public int getModifiers() {
      return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.getModifiers();
   }

   @Override
   public String getName() {
      return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.getName();
   }

   @Override
   public Class<?> getRawType() {
      return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.getType();
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getType() {
      return this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI.IHCOHCICCORIIRCIRIORIICICHOIRC(this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.getGenericType());
   }

   @Override
   public Class<?> getDeclaringClass() {
      return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.getDeclaringClass();
   }

   @Override
   public Member RCHROOCIORIHIOCCHOHHCCRIHHHOOC() {
      return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO;
   }

   @Override
   public void HOHIHIIOOCICCHCHRCOIRRHIHICOHO(Object var1, Object var2) {
      try {
         this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.set(var1, var2);
      } catch (IllegalAccessException var4) {
         throw new IllegalArgumentException("Failed to setValue() for field " + this.getFullName() + ": " + var4.getMessage(), var4);
      }
   }

   @Override
   public Object getValue(Object var1) {
      try {
         return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.get(var1);
      } catch (IllegalAccessException var3) {
         throw new IllegalArgumentException("Failed to getValue() for field " + this.getFullName() + ": " + var3.getMessage(), var3);
      }
   }

   public int getAnnotationCount() {
      return this.RHRRRICIIRHCHCOOHHOCHHRRIROCOO.size();
   }

   public boolean OOHOCCRORRROOIRRRHRROCHHCHCOIH() {
      return Modifier.isTransient(this.getModifiers());
   }

   @Override
   public int hashCode() {
      return this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.getName().hashCode();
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
         CRRCORCHIOCRROCCCHRORCOORCCRCI var2 = (CRRCORCHIOCRROCCCHRORCOORCCRCI)var1;
         return var2.RRHCCOIRICIRHHORCCRRCHHOCHIHRO == null
            ? this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO == null
            : var2.RRHCCOIRICIRHHORCCRRCHHOCHIHRO.equals(this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO);
      }
   }

   @Override
   public String toString() {
      return "[field " + this.getFullName() + "]";
   }

   Object writeReplace() {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RRHCCOIRICIRHHORCCRRCHHOCHIHRO));
   }

   Object readResolve() {
      Class var1 = this.RCOCHRCHIOCHIIIIOIRCHHIIIRORCC.clazz;

      try {
         Field var2 = var1.getDeclaredField(this.RCOCHRCHIOCHIIIIOIRCHHIIIRORCC.name);
         if (!var2.isAccessible()) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2, false
            );
         }

         return new CRRCORCHIOCRROCCCHRORCOORCCRCI(null, var2, null);
      } catch (Exception var3) {
         throw new IllegalArgumentException("Could not find method '" + this.RCOCHRCHIOCHIIIIOIRCHHIIIRORCC.name + "' from Class '" + var1.getName());
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
      private static final long CHRCICOIHOIOHRHOCRIICIOIROHHIH = 1L;
      protected Class<?> clazz;
      protected String name;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Field var1) {
         this.clazz = var1.getDeclaringClass();
         this.name = var1.getName();
      }
   }
}
