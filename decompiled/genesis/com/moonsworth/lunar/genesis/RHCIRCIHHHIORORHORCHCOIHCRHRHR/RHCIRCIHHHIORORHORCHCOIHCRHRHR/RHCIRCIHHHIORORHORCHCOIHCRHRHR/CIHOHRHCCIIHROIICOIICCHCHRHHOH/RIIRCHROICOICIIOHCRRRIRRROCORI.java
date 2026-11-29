package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class RIIRCHROICOICIIOHCRRRIRRROCORI<T> implements Comparator<T> {
   static final int RIRROIRCOCOCHIIHOOCICOIHIHCRHC = 1;
   static final int HRIHIRRHCHHHCCHRICOOHHOORHHOCO = -1;

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <C extends Comparable> RIIRCHROICOICIIOHCRRRIRRROCORI<C> RIOCIOORCRRICIOIRCCOICRIIRIOHI() {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <T> RIIRCHROICOICIIOHCRRRIRRROCORI<T> COCRRIIORICRHHIIIIORHRCHRIOCHR(Comparator<T> var0) {
      return (RIIRCHROICOICIIOHCRRRIRRROCORI<T>)(var0 instanceof RIIRCHROICOICIIOHCRRRIRRROCORI
         ? (RIIRCHROICOICIIOHCRRRIRRROCORI)var0
         : new HICIOHHOROCHOCRHOHCCHHOCCIHOHO<>(var0));
   }

   @Deprecated
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <T> RIIRCHROICOICIIOHCRRRIRRROCORI<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIIRCHROICOICIIOHCRRRIRRROCORI<T> var0) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <T> RIIRCHROICOICIIOHCRRRIRRROCORI<T> ORCCRCHOOIOCCORIRHICIIOCHIHHHO(List<T> var0) {
      return new ICIRHCHCHORORCROCRHROHHCHHOCHR<>(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <T> RIIRCHROICOICIIOHCRRRIRRROCORI<T> CRROROCORRCIRRHIIORHICIRIHICIH(T var0, T... var1) {
      return ORCCRCHOOIOCCORIRHICIIOCHIHHHO(RRRROCIICIHHCCOHRCHCCOIHOHCHOH.asList((T)var0, (T[])var1));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static RIIRCHROICOICIIOHCRRRIRRROCORI<Object> RCIOHIRRRRHHCIHOICOHHHOHIHOHHI() {
      return OHOICORIHCIHIRCCHHCIRHIIICOOIH.ROICOIICOIHCHIHOHICHCHHCIIRCHC;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static RIIRCHROICOICIIOHCRRRIRRROCORI<Object> IRICRIOCIHHHIOOCICRIHHCOCHRORR() {
      return RIIRCCRRCRHOHIOOHIHCCCOHIRROCH.OHRCRHIRIRROOHIRHIRCRCHRCRHOOO;
   }

   public static RIIRCHROICOICIIOHCRRRIRRROCORI<Object> HHROHRCRHCRHHCROOIIHRCHIHHRIHO() {
      return RIIRCHROICOICIIOHCRRRIRRROCORI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOORCCHHHCCIRHICIOHCIHIHCOHORI;
   }

   protected RIIRCHROICOICIIOHCRRRIRRROCORI() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> ROORHHOHIRRIOCOIRCORRRICIOROCH() {
      return new IRROCCCCIRRCRCIHRRCOIOHCCOHHIH<>(this);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> CIHIRRRICCCOCIHCORCRHHOCORCHOC() {
      return new IIHHCRCCHOIORICCOIICCRHOHCHRRR<>(this);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> OOOCOIIHIRCOCRCHIIHOOIOCHHRIOH() {
      return new RROOCIICCCCRRCROHRRIIIOHIOIRRR<>(this);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public <F> RIIRCHROICOICIIOHCRRRIRRROCORI<F> CRROROCORRCIRRHIIORHICIRIHICIH(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<F, ? extends T> var1
   ) {
      return new CRHHIICHIHHRROHRRHCORCOHRCHCIO<>(var1, this);
   }

   <T2 extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<Entry<T2, ?>> RIICIRCCCIOHHCCHIHIRCCHOCHOHCO() {
      return this.CRROROCORRCIRRHIIORHICIRIHICIH(RRIOHIIROHIROCIHCICIIHRORCCRRC.ORCHIHIICROROCOICCOIIOCHHHCOHO());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public <U extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<U> HCCOHCHROCCHIOOHCORCHCOORICRIO(Comparator<? super U> var1) {
      return new OORCIIICCRCICIIOORRCHCROCRHCII<>(
         this,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         )
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <T> RIIRCHROICOICIIOHCRRRIRRROCORI<T> OOIORHOIHRHICOHHCCCRHHICRORRII(Iterable<? extends Comparator<? super T>> var0) {
      return new OORCIIICCRCICIIOORRCHCROCRHCII<>(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<Iterable<S>> HHRIOOCRIRHCCCCCHRCIIOCCOHCHOI() {
      return new CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH<>(this);
   }

   @CanIgnoreReturnValue
   @Override
   public abstract int compare(@Nullable T var1, @Nullable T var2);

   public <E extends T> E min(Iterator<E> var1) {
      Object var2 = var1.next();

      while (var1.hasNext()) {
         var2 = this.min(var2, var1.next());
      }

      return (E)var2;
   }

   public <E extends T> E min(Iterable<E> var1) {
      return this.min(var1.iterator());
   }

   public <E extends T> E min(@Nullable E var1, @Nullable E var2) {
      return (E)(this.compare((T)var1, (T)var2) <= 0 ? var1 : var2);
   }

   public <E extends T> E min(@Nullable E var1, @Nullable E var2, @Nullable E var3, E... var4) {
      Object var5 = this.min(this.min(var1, var2), var3);

      for (Object var9 : var4) {
         var5 = this.min(var5, var9);
      }

      return (E)var5;
   }

   public <E extends T> E max(Iterator<E> var1) {
      Object var2 = var1.next();

      while (var1.hasNext()) {
         var2 = this.max(var2, var1.next());
      }

      return (E)var2;
   }

   public <E extends T> E max(Iterable<E> var1) {
      return this.max(var1.iterator());
   }

   public <E extends T> E max(@Nullable E var1, @Nullable E var2) {
      return (E)(this.compare((T)var1, (T)var2) >= 0 ? var1 : var2);
   }

   public <E extends T> E max(@Nullable E var1, @Nullable E var2, @Nullable E var3, E... var4) {
      Object var5 = this.max(this.max(var1, var2), var3);

      for (Object var9 : var4) {
         var5 = this.max(var5, var9);
      }

      return (E)var5;
   }

   public <E extends T> List<E> leastOf(Iterable<E> var1, int var2) {
      if (var1 instanceof Collection) {
         Collection var3 = (Collection)var1;
         if ((long)var3.size() <= 2L * (long)var2) {
            Object[] var4 = var3.toArray();
            Arrays.sort(var4, this);
            if (var4.length > var2) {
               var4 = Arrays.copyOf(var4, var2);
            }

            return Collections.unmodifiableList(Arrays.asList((E[])var4));
         }
      }

      return this.leastOf(var1.iterator(), var2);
   }

   public <E extends T> List<E> leastOf(Iterator<E> var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "k");
      if (var2 == 0 || !var1.hasNext()) {
         return Collections.emptyList();
      } else if (var2 >= 1073741823) {
         ArrayList var4 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(var1);
         Collections.sort(var4, this);
         if (var4.size() > var2) {
            var4.subList(var2, var4.size()).clear();
         }

         var4.trimToSize();
         return Collections.unmodifiableList(var4);
      } else {
         OOHIHCORCHOOIHOOHOOHICIHORIRRC var3 = OOHIHCORCHOOIHOOHOOHICIHORIRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, this);
         var3.offerAll(var1);
         return var3.topK();
      }
   }

   public <E extends T> List<E> greatestOf(Iterable<E> var1, int var2) {
      return this.ROORHHOHIRRIOCOIRCORRRICIOROCH().leastOf(var1, var2);
   }

   public <E extends T> List<E> greatestOf(Iterator<E> var1, int var2) {
      return this.ROORHHOHIRRIOCOIRCORRRICIOROCH().leastOf(var1, var2);
   }

   public <E extends T> List<E> sortedCopy(Iterable<E> var1) {
      Object[] var2 = OICRCCIHHCROIIIRRIOIIOOOHOHOIC.toArray(var1);
      Arrays.sort(var2, this);
      return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(Arrays.asList((E[])var2));
   }

   public <E extends T> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OCHHHRRCORHOOIICIROCOCIORICCOH(Iterable<E> var1) {
      return CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   public boolean isOrdered(Iterable<? extends T> var1) {
      Iterator var2 = var1.iterator();
      if (var2.hasNext()) {
         Object var3 = var2.next();

         while (var2.hasNext()) {
            Object var4 = var2.next();
            if (this.compare((T)var3, (T)var4) > 0) {
               return false;
            }

            var3 = var4;
         }
      }

      return true;
   }

   public boolean isStrictlyOrdered(Iterable<? extends T> var1) {
      Iterator var2 = var1.iterator();
      if (var2.hasNext()) {
         Object var3 = var2.next();

         while (var2.hasNext()) {
            Object var4 = var2.next();
            if (this.compare((T)var3, (T)var4) >= 0) {
               return false;
            }

            var3 = var4;
         }
      }

      return true;
   }

   @Deprecated
   public int binarySearch(List<? extends T> var1, @Nullable T var2) {
      return Collections.binarySearch(var1, var2, this);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static class ORHIICHHOORORCHROCCICIIICCRHHI extends ClassCastException {
      final Object HCHRORICCHOCOCHRRCRCOIHICOIICR;
      private static final long RHIICIRCROCORRIHCCIOICOHHIIIOR = 0L;

      ORHIICHHOORORCHROCCICIIICCRHHI(Object var1) {
         super("Cannot compare value: " + var1);
         this.HCHRORICCHOCOCHRRCRCOIHICOIICR = var1;
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      static final RIIRCHROICOICIIOHCRRRIRRROCORI<Object> HOORCCHHHCCIRHICIOHCIHIHCOHORI = new RIIRCHROICOICIIOHCRRRIRRROCORI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RIIRCHROICOICIIOHCRRRIRRROCORI<Object> {
      private final AtomicInteger OCIIIHIIIIRHIHIOCOIOHICORICROH = new AtomicInteger(0);
      private final ConcurrentMap<Object, Integer> IHORIHCCHHCROIHROHOHOOIIOCRCHI = OCHCHIHOCCCCOHOCCCOHOIHICOCOCO.ORHIICHHOORORCHROCCICIIICCRHHI(
            new OIOIRCHCIIHRRCOOHHHOOICHHRCRHI()
         )
         .makeMap();

      private Integer getUid(Object var1) {
         Integer var2 = this.IHORIHCCHHCROIHROHOHOOIIOCRCHI.get(var1);
         if (var2 == null) {
            var2 = this.OCIIIHIIIIRHIHIOCOIOHICORICROH.getAndIncrement();
            Integer var3 = this.IHORIHCCHHCROIHROHOHOOIIOCRCHI.putIfAbsent(var1, var2);
            if (var3 != null) {
               var2 = var3;
            }
         }

         return var2;
      }

      @Override
      public int compare(Object var1, Object var2) {
         if (var1 == var2) {
            return 0;
         } else if (var1 == null) {
            return -1;
         } else if (var2 == null) {
            return 1;
         } else {
            int var3 = this.identityHashCode(var1);
            int var4 = this.identityHashCode(var2);
            if (var3 != var4) {
               return var3 < var4 ? -1 : 1;
            } else {
               int var5 = this.getUid(var1).compareTo(this.getUid(var2));
               if (var5 == 0) {
                  throw new AssertionError();
               } else {
                  return var5;
               }
            }
         }
      }

      @Override
      public String toString() {
         return "Ordering.arbitrary()";
      }

      int identityHashCode(Object var1) {
         return System.identityHashCode(var1);
      }
   }
}
