package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.errorprone.annotations.ForOverride;
import java.io.Serializable;
import java.util.function.BiPredicate;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC<T> implements BiPredicate<T, T> {
   protected IHCOHCICCORIIRCIRIORIICICHOIRC() {
   }

   public final boolean RORCHCRHRCIRHCHROIRCOCCICRHOIR(@Nullable T var1, @Nullable T var2) {
      if (var1 == var2) {
         return true;
      } else {
         return var1 != null && var2 != null ? this.doEquivalent((T)var1, (T)var2) : false;
      }
   }

   @Deprecated
   @Override
   public final boolean test(@Nullable T var1, @Nullable T var2) {
      return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR((T)var1, (T)var2);
   }

   @ForOverride
   protected abstract boolean doEquivalent(T var1, T var2);

   public final int CRRIOOIOHICROIIHOROHOCRIRHRRHC(@Nullable T var1) {
      return var1 == null ? 0 : this.doHash((T)var1);
   }

   @ForOverride
   protected abstract int doHash(T var1);

   public final <F> IHCOHCICCORIIRCIRIORIICICHOIRC<F> OROIHROHIRIOOOCCICOOOICHRCOCHI(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<F, ? extends T> var1) {
      return new RCIRIOHCCOHCHIHOHIORCIIRCCIIOH<>(var1, this);
   }

   public final <S extends T> IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH<S> IOOHCHICHCOIIOOIIHIOHIIIHCCCII(@Nullable S var1) {
      return new IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(this, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public final <S extends T> IHCOHCICCORIIRCIRIORIICICHOIRC<Iterable<S>> OIHRCIRCIROIHCCCIRRIRCRRCRHROI() {
      return new HORHHICRICRIRORRRICCCOOHOHHIHI<>(this);
   }

   public final HCCOHCHROCCHIOOHCORCHCOORICRIO<T> IHRICOCOCCIRIRROROHOROOCRCCRCO(@Nullable T var1) {
      return new IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(this, (T)var1);
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC<Object> IOIOIOOIHROHICHCOCOIOORHOORHHI() {
      return IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCRHORHCRRORHCCOOOOCOHCOOHIHHR;
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC<Object> CCICIOCICHCRICOOOCOCHHOHOIHIRC() {
      return IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI.HOHOCORROCRCOCOIHROHIOHICCRCHC;
   }

   public static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<T> implements Serializable {
      private final IHCOHCICCORIIRCIRIORIICICHOIRC<? super T> CIROIHROHORHCCOIORCIICCIHIIOIO;
      @Nullable
      private final T COHHOROHRIHICIRHRIRHRCHHROHRRC;
      private static final long RCOCICHCOHOOHOCOOORCOHRHCCHIRO = 0L;

      private CIHOHRHCCIIHROIICOIICCHCHRHHOH(IHCOHCICCORIIRCIRIORIICICHOIRC<? super T> var1, @Nullable T var2) {
         this.CIROIHROHORHCCOIORCIICCIHIIOIO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.COHHOROHRIHICIRHRIRHRCHHROHRRC = (T)var2;
      }

      @Nullable
      public T get() {
         return this.COHHOROHRIHICIRHRIRHRCHHROHRRC;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else {
            if (var1 instanceof IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH) {
               IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
               if (this.CIROIHROHORHCCOIORCIICCIHIIOIO.equals(var2.CIROIHROHORHCCOIORCIICCIHIIOIO)) {
                  IHCOHCICCORIIRCIRIORIICICHOIRC var3 = this.CIROIHROHORHCCOIORCIICCIHIIOIO;
                  return var3.RORCHCRHRCIRHCHROIRCOCCICRHOIR(this.COHHOROHRIHICIRHRIRHRCHHROHRRC, var2.COHHOROHRIHICIRHRIRHRCHHROHRRC);
               }
            }

            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.CIROIHROHORHCCOIORCIICCIHIIOIO.CRRIOOIOHICROIIHOROHOCRIRHRRHC(this.COHHOROHRIHICIRHRIRHRCHHROHRRC);
      }

      @Override
      public String toString() {
         return this.CIROIHROHORHCCOIORCIICCIHIIOIO + ".wrap(" + this.COHHOROHRIHICIRHRIRHRCHHROHRRC + ")";
      }
   }

   static final class ORHIICHHOORORCHROCCICIIICCRHHI extends IHCOHCICCORIIRCIRIORIICICHOIRC<Object> implements Serializable {
      static final IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI HOHOCORROCRCOCOIHROHIOHICCRCHC = new IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI();
      private static final long HIRIOCIOOHCIICOHCCCOCRHRRCOCIR = 1L;

      @Override
      protected boolean doEquivalent(Object var1, Object var2) {
         return false;
      }

      @Override
      protected int doHash(Object var1) {
         return System.identityHashCode(var1);
      }

      private Object readResolve() {
         return HOHOCORROCRCOCOIHROHIOHICCRCHC;
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<T> implements HCCOHCHROCCHIOOHCORCHCOORICRIO<T>, Serializable {
      private final IHCOHCICCORIIRCIRIORIICICHOIRC<T> CIIORIOCHHIHRCRROIIHIHIIOOORIH;
      @Nullable
      private final T OORHRCIHICIOHOIIIRCICROOHHHIOC;
      private static final long HIHROIRHRCRHCOHCCHCCOROIICCCOI = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(IHCOHCICCORIIRCIRIORIICICHOIRC<T> var1, @Nullable T var2) {
         this.CIIORIOCHHIHRCRROIIHIHIIOOORIH = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.OORHRCIHICIOHOIIIRCICROOHHHIOC = (T)var2;
      }

      @Override
      public boolean apply(@Nullable T var1) {
         return this.CIIORIOCHHIHRCRROIIHIHIIOOORIH.RORCHCRHRCIRHCHROIRCOCCICRHOIR((T)var1, this.OORHRCIHICIOHOIIIRCICROOHHHIOC);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI)) {
            return false;
         } else {
            IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
            return this.CIIORIOCHHIHRCRROIIHIHIIOOORIH.equals(var2.CIIORIOCHHIHRCRROIIHIHIIOOORIH)
               && CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(this.OORHRCIHICIOHOIIIRCICROOHHHIOC, var2.OORHRCIHICIOHOIIIRCICROOHHHIOC);
         }
      }

      @Override
      public int hashCode() {
         return CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(this.CIIORIOCHHIHRCRROIIHIHIIOOORIH, this.OORHRCIHICIOHOIIIRCICROOHHHIOC);
      }

      @Override
      public String toString() {
         return this.CIIORIOCHHIHRCRROIIHIHIIOOORIH + ".equivalentTo(" + this.OORHRCIHICIOHOIIIRCICROOHHHIOC + ")";
      }
   }

   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends IHCOHCICCORIIRCIRIORIICICHOIRC<Object> implements Serializable {
      static final IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCRHORHCRRORHCCOOOOCOHCOOHIHHR = new IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      private static final long HIHOHCCHICCIICCRHHHOIRHOOHORCR = 1L;

      @Override
      protected boolean doEquivalent(Object var1, Object var2) {
         return var1.equals(var2);
      }

      @Override
      protected int doHash(Object var1) {
         return var1.hashCode();
      }

      private Object readResolve() {
         return HCRHORHCRRORHCCOOOOCOHCOOHIHHR;
      }
   }
}
