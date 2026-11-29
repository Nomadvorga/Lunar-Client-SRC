package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C extends Comparable> implements Serializable, Comparable<CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C>> {
   @Nullable
   final C OCRIHOCCHOHIHIORHHROORRIIIOOOI;
   private static final long RRROOOCHRHICOOHOIRHRICCHOHHRHH = 0L;

   CICRCCRIICCIIOHIIOHOCRRIHCOCHI(@Nullable C var1) {
      this.OCRIHOCCHOHIHIORHHROORRIIIOOOI = (C)var1;
   }

   abstract boolean isLessThan(C var1);

   abstract CIICOCHROOOORCCICIOIOHIOCCROHR CCCCCRCHORHRCRCIHCCOIIIHCOHORH();

   abstract CIICOCHROOOORCCICIOIOHIOCCROHR IOIHRICRORRIRRIRCIICROHHOOOIIH();

   abstract CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var2);

   abstract CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> OROIHROHIRIOOOCCICOOOICHRCOCHI(CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var2);

   abstract void describeAsLowerBound(StringBuilder var1);

   abstract void describeAsUpperBound(StringBuilder var1);

   abstract C RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1);

   abstract C OROIHROHIRIOOOCCICOOOICHRCOCHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1);

   CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> ORHIICHHOORORCHROCCICIIICCRHHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1) {
      return this;
   }

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> var1) {
      if (var1 == ICRCCHRCRIRCHHIRHICORIRICOICCH()) {
         return 1;
      } else if (var1 == RRRICOHRCCRCHIORIIHHCICOIRHHHI()) {
         return -1;
      } else {
         int var2 = IROOHRICRICIIIIIRHOHCRRRICHORO.compareOrThrow(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI, var1.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
         return var2 != 0
            ? var2
            : com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.compare(
               this instanceof CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI,
               var1 instanceof CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI
            );
      }
   }

   C endpoint() {
      return this.OCRIHOCCHOHIHIORHHROORRIIIOOOI;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof CICRCCRIICCIIOHIIOHOCRRIHCOCHI) {
         CICRCCRIICCIIOHIIOHOCRRIHCOCHI var2 = (CICRCCRIICCIIOHIIOHOCRRIHCOCHI)var1;

         try {
            int var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
            return var3 == 0;
         } catch (ClassCastException var4) {
         }
      }

      return false;
   }

   @Override
   public abstract int hashCode();

   static <C extends Comparable> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> ICRCCHRCRIRCHHIRHICORIRICOICCH() {
      return CICRCCRIICCIIOHIIOHOCRRIHCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCRHCRRHCCIORIRHHCRIOOCCIHRCHC;
   }

   static <C extends Comparable> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> RRRICOHRCCRCHIORIIHHCICOIRHHHI() {
      return CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOICIOCOIOCHOHOHCCRCRICHHIRRRO;
   }

   static <C extends Comparable> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> CIHOHRHCCIIHROIICOIICCHCHRHHOH(C var0) {
      return new CICRCCRIICCIIOHIIOHOCRRIHCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>((C)var0);
   }

   static <C extends Comparable> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> CCCRIROROCORHRRIIOCIOHRCROIOHH(C var0) {
      return new CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI<>((C)var0);
   }

   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<C extends Comparable> extends CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> {
      private static final long HCRIORCRRIORORRCHHOICIHCIIICRC = 0L;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(C var1) {
         super(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               (C)var1
            )
         );
      }

      @Override
      boolean isLessThan(C var1) {
         return IROOHRICRICIIIIIRHOHCRRRICHORO.compareOrThrow(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI, var1) <= 0;
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR CCCCCRCHORHRCRCIHCCOIIIHCOHORH() {
         return CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED;
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR IOIHRICRORRIRRIRCIICROHHOOOIIH() {
         return CIICOCHROOOORCCICIOIOHIOCCROHR.OPEN;
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var2) {
         switch (var1) {
            case CLOSED:
               return this;
            case OPEN:
               Comparable var3 = var2.previous(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
               return (CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C>)(var3 == null
                  ? CICRCCRIICCIIOHIIOHOCRRIHCOCHI.ICRCCHRCRIRCHHIRHICORIRICOICCH()
                  : new CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI<>((C)var3));
            default:
               throw new AssertionError();
         }
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> OROIHROHIRIOOOCCICOOOICHRCOCHI(CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var2) {
         switch (var1) {
            case CLOSED:
               Comparable var3 = var2.previous(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
               return (CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C>)(var3 == null
                  ? CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RRRICOHRCCRCHIORIIHHCICOIRHHHI()
                  : new CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI<>((C)var3));
            case OPEN:
               return this;
            default:
               throw new AssertionError();
         }
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         var1.append('[').append(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         var1.append(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI).append(')');
      }

      @Override
      C RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1) {
         return this.OCRIHOCCHOHIHIORHHROORRIIIOOOI;
      }

      @Override
      C OROIHROHIRIOOOCCICOOOICHRCOCHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1) {
         return (C)var1.previous(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
      }

      @Override
      public int hashCode() {
         return this.OCRIHOCCHOHIHIORHHROORRIIIOOOI.hashCode();
      }

      @Override
      public String toString() {
         return "\\" + this.OCRIHOCCHOHIHIORHHROORRIIIOOOI + "/";
      }
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI extends CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> {
      private static final CICRCCRIICCIIOHIIOHOCRRIHCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI RCRHCRRHCCIORIRHHCRIOOCCIHRCHC = new CICRCCRIICCIIOHIIOHOCRRIHCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI();
      private static final long HHHOHOOCRHHCHIOCCHRIRORRORCCRI = 0L;

      private ORHIICHHOORORCHROCCICIIICCRHHI() {
         super(null);
      }

      @Override
      Comparable<?> endpoint() {
         throw new IllegalStateException("range unbounded on this side");
      }

      @Override
      boolean isLessThan(Comparable<?> var1) {
         return true;
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR CCCCCRCHORHRCRCIHCCOIIIHCOHORH() {
         throw new IllegalStateException();
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR IOIHRICRORRIRRIRCIICROHHOOOIIH() {
         throw new AssertionError("this statement should be unreachable");
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var2
      ) {
         throw new IllegalStateException();
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> OROIHROHIRIOOOCCICOOOICHRCOCHI(
         CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var2
      ) {
         throw new AssertionError("this statement should be unreachable");
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         var1.append("(-∞");
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         throw new AssertionError();
      }

      @Override
      Comparable<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var1) {
         return var1.minValue();
      }

      @Override
      Comparable<?> OROIHROHIRIOOOCCICOOOICHRCOCHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var1) {
         throw new AssertionError();
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> ORHIICHHOORORCHROCCICIIICCRHHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var1) {
         try {
            return CICRCCRIICCIIOHIIOHOCRRIHCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.minValue());
         } catch (NoSuchElementException var3) {
            return this;
         }
      }

      @Override
      public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> var1) {
         return var1 == this ? 0 : -1;
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this);
      }

      @Override
      public String toString() {
         return "-∞";
      }

      private Object readResolve() {
         return RCRHCRRHCCIORIRHHCRIOOCCIHRCHC;
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<C extends Comparable> extends CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> {
      private static final long RCOIOICIICHCHHHRRCCRIROHROOORH = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(C var1) {
         super(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               (C)var1
            )
         );
      }

      @Override
      boolean isLessThan(C var1) {
         return IROOHRICRICIIIIIRHOHCRRRICHORO.compareOrThrow(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI, var1) < 0;
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR CCCCCRCHORHRCRCIHCCOIIIHCOHORH() {
         return CIICOCHROOOORCCICIOIOHIOCCROHR.OPEN;
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR IOIHRICRORRIRRIRCIICROHHOOOIIH() {
         return CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED;
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var2) {
         switch (var1) {
            case CLOSED:
               Comparable var3 = var2.next(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
               return var3 == null ? CICRCCRIICCIIOHIIOHOCRRIHCOCHI.ICRCCHRCRIRCHHIRHICORIRICOICCH() : CIHOHRHCCIIHROIICOIICCHCHRHHOH((C)var3);
            case OPEN:
               return this;
            default:
               throw new AssertionError();
         }
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> OROIHROHIRIOOOCCICOOOICHRCOCHI(CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var2) {
         switch (var1) {
            case CLOSED:
               return this;
            case OPEN:
               Comparable var3 = var2.next(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
               return var3 == null ? CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RRRICOHRCCRCHIORIIHHCICOIRHHHI() : CIHOHRHCCIIHROIICOIICCHCHRHHOH((C)var3);
            default:
               throw new AssertionError();
         }
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         var1.append('(').append(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         var1.append(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI).append(']');
      }

      @Override
      C RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1) {
         return (C)var1.next(this.OCRIHOCCHOHIHIORHHROORRIIIOOOI);
      }

      @Override
      C OROIHROHIRIOOOCCICOOOICHRCOCHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1) {
         return this.OCRIHOCCHOHIHIORHHROORRIIIOOOI;
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<C> ORHIICHHOORORCHROCCICIIICCRHHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<C> var1) {
         Comparable var2 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
         return var2 != null ? CIHOHRHCCIIHROIICOIICCHCHRHHOH((C)var2) : CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RRRICOHRCCRCHIORIIHHCICOIRHHHI();
      }

      @Override
      public int hashCode() {
         return ~this.OCRIHOCCHOHIHIORHHROORRIIIOOOI.hashCode();
      }

      @Override
      public String toString() {
         return "/" + this.OCRIHOCCHOHIHIORHHROORRIIIOOOI + "\\";
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> {
      private static final CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR IOICIOCOIOCHOHOHCCRCRICHHIRRRO = new CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      private static final long HORIRIIORICCCOCROICRCOIOHIIOIC = 0L;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         super(null);
      }

      @Override
      Comparable<?> endpoint() {
         throw new IllegalStateException("range unbounded on this side");
      }

      @Override
      boolean isLessThan(Comparable<?> var1) {
         return false;
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR CCCCCRCHORHRCRCIHCCOIIIHCOHORH() {
         throw new AssertionError("this statement should be unreachable");
      }

      @Override
      CIICOCHROOOORCCICIOIOHIOCCROHR IOIHRICRORRIRRIRCIICROHHOOOIIH() {
         throw new IllegalStateException();
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var2
      ) {
         throw new AssertionError("this statement should be unreachable");
      }

      @Override
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> OROIHROHIRIOOOCCICOOOICHRCOCHI(
         CIICOCHROOOORCCICIOIOHIOCCROHR var1, IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var2
      ) {
         throw new IllegalStateException();
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         throw new AssertionError();
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         var1.append("+∞)");
      }

      @Override
      Comparable<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var1) {
         throw new AssertionError();
      }

      @Override
      Comparable<?> OROIHROHIRIOOOCCICOOOICHRCOCHI(IROIOHIOOCRRCROHIRIOHIRRRRHCRI<Comparable<?>> var1) {
         return var1.maxValue();
      }

      @Override
      public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICRCCRIICCIIOHIIOHOCRRIHCOCHI<Comparable<?>> var1) {
         return var1 == this ? 0 : 1;
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this);
      }

      @Override
      public String toString() {
         return "+∞";
      }

      private Object readResolve() {
         return IOICIOCOIOCHOHOHCCRCRICHHIRRRO;
      }
   }
}
