package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public final class RORCHCRHRCIRHCHROIRCOCCICRHOIR extends OOIOHIROHHHOCIRHHIIIRROOOCHOCR implements Serializable {
   private static final long HIHROORRCIORHOOCORHOIHOROROIOH = 1L;
   protected final transient Method OOHIORHHRCRCCRIHIOHOIOIHCCHCOO;
   protected Class<?>[] OOCCOCIOOHRHCCCHRHHROROOHCOIRH;
   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CHROHORIRHHIHRRIRCHHRIOCROROHI;

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Method var2, OHOICORIHCIHIRCCHHCIRHIIICOOIH var3, OHOICORIHCIHIRCCHHCIRHIIICOOIH[] var4
   ) {
      super(var1, var3, var4);
      if (var2 == null) {
         throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
      } else {
         this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO = var2;
      }
   }

   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      super(null, null, null);
      this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO = null;
      this.CHROHORIRHHIHRRIRCHHRIOCROROHI = var1;
   }

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR CIHOHRHCCIIHROIICOIICCHCHRHHOH(OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI, this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO, var1, this.CCRROIIROOHIOHIHIIHOROOCRHIRHC
      );
   }

   public Method OHCCCCOHICICCCIHCORIOORCHHRICI() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO;
   }

   @Override
   public int getModifiers() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getModifiers();
   }

   @Override
   public String getName() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getName();
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getType() {
      return this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI.IHCOHCICCORIIRCIRIORIICICHOIRC(this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getGenericReturnType());
   }

   @Override
   public Class<?> getRawType() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getReturnType();
   }

   @Override
   public final Object call() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.invoke(null);
   }

   @Override
   public final Object call(Object[] var1) {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.invoke(null, var1);
   }

   @Override
   public final Object RCHIOHOOCOICOCIIHOIRCRIHIOHICC(Object var1) {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.invoke(null, var1);
   }

   public final Object OHOICRCHCHRCHHRROHIHRHRIHOOCHR(Object var1) {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.invoke(var1, (Object[])null);
   }

   public final Object IHCOHCICCORIIRCIRIORIICICHOIRC(Object var1, Object... var2) {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.invoke(var1, var2);
   }

   @Override
   public int ICCRCCORHIIHIIOIIRCRCHCIROCIHH() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getParameterCount();
   }

   @Override
   public Class<?> RHIROORRROHOCICORHHOHHIOIIIOOO(int var1) {
      Class[] var2 = this.CIOIIHOCHIOCHROOCCCICHRROOOCOC();
      return var1 >= var2.length ? null : var2[var1];
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CHOOHCHCORCRHCHHIRCCHRIHHIOCCO(
      int var1
   ) {
      Type[] var2 = this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getGenericParameterTypes();
      return var1 >= var2.length ? null : this.HOORIRHHRRHCOCHCIRRROIHCCRCOOI.IHCOHCICCORIIRCIRIORIICICHOIRC(var2[var1]);
   }

   @Deprecated
   @Override
   public Type CIHCIRRCHIORCCRIRIOOHRCHICOIHI(int var1) {
      Type[] var2 = this.getGenericParameterTypes();
      return var1 >= var2.length ? null : var2[var1];
   }

   @Override
   public Class<?> getDeclaringClass() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getDeclaringClass();
   }

   public Method ROHCORRHOIHHICOHRCOOROCRCCHRIR() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO;
   }

   @Override
   public void HOHIHIIOOCICCHCHRCOIRRHIHICOHO(Object var1, Object var2) {
      try {
         this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.invoke(var1, var2);
      } catch (InvocationTargetException | IllegalAccessException var4) {
         throw new IllegalArgumentException(
            "Failed to setValue() with method "
               + this.getFullName()
               + ": "
               + com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RROHRHCCHOHRRRCIOHHIICIRHRICCC(
                  var4
               ),
            var4
         );
      }
   }

   @Override
   public Object getValue(Object var1) {
      try {
         return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.invoke(var1, (Object[])null);
      } catch (InvocationTargetException | IllegalAccessException var3) {
         throw new IllegalArgumentException(
            "Failed to getValue() with method "
               + this.getFullName()
               + ": "
               + com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RROHRHCCHOHRRRCIOHHIICIRHRICCC(
                  var3
               ),
            var3
         );
      }
   }

   @Override
   public String getFullName() {
      String var1 = super.getFullName();
      switch (this.ICCRCCORHIIHIIOIIRCRCHCIROCIHH()) {
         case 0:
            return var1 + "()";
         case 1:
            return var1 + "(" + this.RHIROORRROHOCICORHHOHHIOIIIOOO(0).getName() + ")";
         default:
            return String.format("%s(%d params)", super.getFullName(), this.ICCRCCORHIIHIIOIIRCRCHCIROCIHH());
      }
   }

   public Class<?>[] CIOIIHOCHIOCHROOCCCICHRROOOCOC() {
      if (this.OOCCOCIOOHRHCCCHRHHROROOHCOIRH == null) {
         this.OOCCOCIOOHRHCCCHRHHROROOHCOIRH = this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getParameterTypes();
      }

      return this.OOCCOCIOOHRHCCCHRHHROROOHCOIRH;
   }

   @Deprecated
   public Type[] getGenericParameterTypes() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getGenericParameterTypes();
   }

   public Class<?> RHCCIIHHIHCHHORCCHIOOHCIRICRIO() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getReturnType();
   }

   @Deprecated
   public boolean RIOCICHICCOORCCRCHRCHCOOICOCCC() {
      Class var1 = this.RHCCIIHHIHCHHORCCHIOOHCIRICRIO();
      return var1 != void.class;
   }

   @Override
   public String toString() {
      return "[method " + this.getFullName() + "]";
   }

   @Override
   public int hashCode() {
      return this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.getName().hashCode();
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
         RORCHCRHRCIRHCHROIRCOCCICRHOIR var2 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR)var1;
         return var2.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO == null
            ? this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO == null
            : var2.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO.equals(this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO);
      }
   }

   Object writeReplace() {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOHIORHHRCRCCRIHIOHOIOIHCCHCOO));
   }

   Object readResolve() {
      Class var1 = this.CHROHORIRHHIHRRIRCHHRIOCROROHI.clazz;

      try {
         Method var2 = var1.getDeclaredMethod(this.CHROHORIRHHIHRRIRCHHRIOCROROHI.name, this.CHROHORIRHHIHRRIRCHHRIOCROROHI.HCOHROIRCOOCCHHROIICIRRIRRCIHO);
         if (!var2.isAccessible()) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2, false
            );
         }

         return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(null, var2, null, null);
      } catch (Exception var3) {
         throw new IllegalArgumentException("Could not find method '" + this.CHROHORIRHHIHRRIRCHHRIOCROROHI.name + "' from Class '" + var1.getName());
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
      private static final long HCCRIIHCRHCHIIRCICOOCRICCHCRCC = 1L;
      protected Class<?> clazz;
      protected String name;
      protected Class<?>[] HCOHROIRCOOCCHHROIICIRRIRRCIHO;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Method var1) {
         this.clazz = var1.getDeclaringClass();
         this.name = var1.getName();
         this.HCOHROIRCOOCCHHROIICIRRIRRCIHO = var1.getParameterTypes();
      }
   }
}
