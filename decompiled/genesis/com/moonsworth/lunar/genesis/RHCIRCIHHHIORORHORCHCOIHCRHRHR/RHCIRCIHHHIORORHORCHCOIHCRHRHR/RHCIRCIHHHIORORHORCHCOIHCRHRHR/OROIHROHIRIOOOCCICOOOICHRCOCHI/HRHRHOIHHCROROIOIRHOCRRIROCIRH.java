package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class HRHRHOIHHCROROIOIRHOCRRIROCIRH {
   private HRHRHOIHHCROROIOIRHOCRRIROCIRH() {
   }

   public static HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Object, String> HRIRICHROCOIRRRRRCOOHIRIHOORIO() {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.INSTANCE;
   }

   public static <E> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<E, E> OOOOCHOCRIIHCHROIIOHORCHIIHRCO() {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.INSTANCE;
   }

   public static <K, V> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<K, V> OORCIIICCRCICIIOORRCHCROCRHCII(Map<K, V> var0) {
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var0);
   }

   public static <K, V> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<K, ? extends V> var0, @Nullable V var1) {
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var0, (V)var1);
   }

   public static <A, B, C> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<A, C> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<B, C> var0, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<A, ? extends B> var1
   ) {
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH.ORHIICHHOORORCHROCCICIIICCRHHI<>(var0, var1);
   }

   public static <T> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<T, Boolean> OROIHROHIRIOOOCCICOOOICHRCOCHI(HCCOHCHROCCHIOOHCORCHCOORICRIO<T> var0) {
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH.RCOORCCHCORROOCRICIICHHOIOROOI<>(var0);
   }

   public static <E> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Object, E> RICOHRRRCCRHCHIIHCROHRHIHROOIH(@Nullable E var0) {
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>((E)var0);
   }

   public static <T> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Object, T> OROIHROHIRIOOOCCICOOOICHRCOCHI(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var0) {
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<>(var0);
   }

   private static enum CCCRIROROCORHRRIIOCIOHRCROIOHH implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Object, Object> {
      INSTANCE;

      @Nullable
      @Override
      public Object apply(@Nullable Object var1) {
         return var1;
      }

      @Override
      public String toString() {
         return "Functions.identity()";
      }
   }

   private static class CIHOHRHCCIIHROIICOIICCHCHRHHOH<K, V> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<K, V>, Serializable {
      final Map<K, V> OHHOCCIRHICRRROCCCCROHROICRHRR;
      private static final long CORCRORRCORORRHCCORIOHRRHIRICH = 0L;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(Map<K, V> var1) {
         this.OHHOCCIRHICRRROCCCCROHROICRHRR = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      public V apply(@Nullable K var1) {
         Object var2 = this.OHHOCCIRHICRRROCCCCROHROICRHRR.get(var1);
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 != null || this.OHHOCCIRHICRRROCCCCROHROICRHRR.containsKey(var1), "Key '%s' not present in map", var1
         );
         return (V)var2;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH) {
            HRHRHOIHHCROROIOIRHOCRRIROCIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (HRHRHOIHHCROROIOIRHOCRRIROCIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
            return this.OHHOCCIRHICRRROCCCCROHROICRHRR.equals(var2.OHHOCCIRHICRRROCCCCROHROICRHRR);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.OHHOCCIRHICRRROCCCCROHROICRHRR.hashCode();
      }

      @Override
      public String toString() {
         return "Functions.forMap(" + this.OHHOCCIRHICRRROCCCCROHROICRHRR + ")";
      }
   }

   private static enum CRRCORCHIOCRROCCCHRORCOORCCRCI implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Object, String> {
      INSTANCE;

      public String apply(Object var1) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         return var1.toString();
      }

      @Override
      public String toString() {
         return "Functions.toStringFunction()";
      }
   }

   private static class ORHIICHHOORORCHROCCICIIICCRHHI<A, B, C> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<A, C>, Serializable {
      private final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<B, C> HHHIHRHCOHRIOOIROOCIIOCRHIRCII;
      private final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<A, ? extends B> RCHIORCIOICRIROOOCHOCOICRIIHOC;
      private static final long ORIOOORCRIIOIRCOHRIRHOCOIORHII = 0L;

      public ORHIICHHOORORCHROCCICIIICCRHHI(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<B, C> var1, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<A, ? extends B> var2) {
         this.HHHIHRHCOHRIOOIROOCIIOCRHIRCII = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.RCHIORCIOICRIROOOCHOCOICRIIHOC = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      }

      @Override
      public C apply(@Nullable A var1) {
         return this.HHHIHRHCOHRIOOIROOCIIOCRHIRCII.apply((B)this.RCHIORCIOICRIROOOCHOCOICRIIHOC.apply((A)var1));
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(var1 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH.ORHIICHHOORORCHROCCICIIICCRHHI)) {
            return false;
         } else {
            HRHRHOIHHCROROIOIRHOCRRIROCIRH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = (HRHRHOIHHCROROIOIRHOCRRIROCIRH.ORHIICHHOORORCHROCCICIIICCRHHI)var1;
            return this.RCHIORCIOICRIROOOCHOCOICRIIHOC.equals(var2.RCHIORCIOICRIROOOCHOCOICRIIHOC)
               && this.HHHIHRHCOHRIOOIROOCIIOCRHIRCII.equals(var2.HHHIHRHCOHRIOOIROOCIIOCRHIRCII);
         }
      }

      @Override
      public int hashCode() {
         return this.RCHIORCIOICRIROOOCHOCOICRIIHOC.hashCode() ^ this.HHHIHRHCOHRIOOIROOCIIOCRHIRCII.hashCode();
      }

      @Override
      public String toString() {
         return this.HHHIHRHCOHRIOOIROOCIIOCRHIRCII + "(" + this.RCHIORCIOICRIROOOCHOCOICRIIHOC + ")";
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<K, V>, Serializable {
      final Map<K, ? extends V> OHCIOICIRCRCHRCOICIRRRIROHOCHI;
      @Nullable
      final V HOCCHCORHROCRICOHOHCIRORIIRRRH;
      private static final long RICIRICIROOIIROHHHICICHRROIOIC = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(Map<K, ? extends V> var1, @Nullable V var2) {
         this.OHCIOICIRCRCHRCOICIRRRIROHOCHI = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.HOCCHCORHROCRICOHOHCIRORIIRRRH = (V)var2;
      }

      @Override
      public V apply(@Nullable K var1) {
         Object var2 = this.OHCIOICIRCRCHRCOICIRRRIROHOCHI.get(var1);
         return (V)(var2 == null && !this.OHCIOICIRCRCHRCOICIRRRIROHOCHI.containsKey(var1) ? this.HOCCHCORHROCRICOHOHCIRORIIRRRH : var2);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(var1 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)) {
            return false;
         } else {
            HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
            return this.OHCIOICIRCRCHRCOICIRRRIROHOCHI.equals(var2.OHCIOICIRCRCHRCOICIRRRIROHOCHI)
               && CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(this.HOCCHCORHROCRICOHOHCIRORIIRRRH, var2.HOCCHCORHROCRICOHOHCIRORIIRRRH);
         }
      }

      @Override
      public int hashCode() {
         return CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(this.OHCIOICIRCRCHRCOICIRRRIROHOCHI, this.HOCCHCORHROCRICOHOHCIRORIIRRRH);
      }

      @Override
      public String toString() {
         return "Functions.forMap(" + this.OHCIOICIRCRCHRCOICIRRRIROHOCHI + ", defaultValue=" + this.HOCCHCORHROCRICOHOHCIRORIIRRRH + ")";
      }
   }

   private static class RCOORCCHCORROOCRICIICHHOIOROOI<T> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<T, Boolean>, Serializable {
      private final HCCOHCHROCCHIOOHCORCHCOORICRIO<T> HROHOOCCCICCCRRCRIRHRRCCCHOHHR;
      private static final long OORIIHIIHICIHIOORRHRHRIRIRHHCH = 0L;

      private RCOORCCHCORROOCRICIICHHOIOROOI(HCCOHCHROCCHIOOHCORCHCOORICRIO<T> var1) {
         this.HROHOOCCCICCCRRCRIRHRRCCCHOHHR = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      public Boolean apply(@Nullable T var1) {
         return this.HROHOOCCCICCCRRCRIRHRRCCCHOHHR.apply((T)var1);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH.RCOORCCHCORROOCRICIICHHOIOROOI) {
            HRHRHOIHHCROROIOIRHOCRRIROCIRH.RCOORCCHCORROOCRICIICHHOIOROOI var2 = (HRHRHOIHHCROROIOIRHOCRRIROCIRH.RCOORCCHCORROOCRICIICHHOIOROOI)var1;
            return this.HROHOOCCCICCCRRCRIRHRRCCCHOHHR.equals(var2.HROHOOCCCICCCRRCRIRHRRCCCHOHHR);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.HROHOOCCCICCCRRCRIRHRRCCCHOHHR.hashCode();
      }

      @Override
      public String toString() {
         return "Functions.forPredicate(" + this.HROHOOCCCICCCRRCRIRHRRCCCHOHHR + ")";
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Object, E>, Serializable {
      @Nullable
      private final E ORRROOOIIIICORIHHRHIIHCRHICHRR;
      private static final long OCRCCOIRCIIIHOCHHRRROOCRICCHIR = 0L;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable E var1) {
         this.ORRROOOIIIICORIHHRHIIHCRHICHRR = (E)var1;
      }

      @Override
      public E apply(@Nullable Object var1) {
         return this.ORRROOOIIIICORIHHRHIIHCRHICHRR;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(this.ORRROOOIIIICORIHHRHIIHCRHICHRR, var2.ORRROOOIIIICORIHHRHIIHCRHICHRR);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.ORRROOOIIIICORIHHRHIIHCRHICHRR == null ? 0 : this.ORRROOOIIIICORIHHRHIIHCRHICHRR.hashCode();
      }

      @Override
      public String toString() {
         return "Functions.constant(" + this.ORRROOOIIIICORIHHRHIIHCRHICHRR + ")";
      }
   }

   private static class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<T> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Object, T>, Serializable {
      private final HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> CIICCIROCORIHCIHRROHCRHCCHIHII;
      private static final long ORRCRCRORHORRRCOHCROOHHOHRCRCI = 0L;

      private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var1) {
         this.CIICCIROCORIHCIHRROHCRHCCHIHII = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      public T apply(@Nullable Object var1) {
         return this.CIICCIROCORIHCIHRROHCRHCCHIHII.get();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR) {
            HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = (HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1;
            return this.CIICCIROCORIHCIHRROHCRHCCHIHII.equals(var2.CIICCIROCORIHCIHRROHCRHCCHIHII);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.CIICCIROCORIHCIHRROHCRHCCHIHII.hashCode();
      }

      @Override
      public String toString() {
         return "Functions.forSupplier(" + this.CIICCIROCORIHCIHRROHCRHCCHIHII + ")";
      }
   }
}
