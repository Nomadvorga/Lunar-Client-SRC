package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import java.util.stream.Collector;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
public abstract class CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> extends OCIOOCROCHIRCORROHHROCCIIOHOOI<E> implements List<E>, RandomAccess {
   public static <E> Collector<E, ?, CIIRCOCIRRROCRCICORRRIOCRRIRRC<E>> toImmutableList() {
      return RROHRHCCHOHRRRCIOHHIICIRHRICCC.toImmutableList();
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HRIOHCOHCIOHCIHIOCCRCCHIROCOOR() {
      return (CIIRCOCIRRROCRCICORRRIOCRRIRRC<E>)ICRIORROHOOHHHHIOCHRIHOIRCCCHH.CHOOCHHRRHIRCHHIRRRIOORHRORRIC;
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> CIOHCRRCROROHOCHHRCHOHRCROIICO(E var0) {
      return new CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR<>((E)var0);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> CIHCCCICCIHOORHHIIORCHICRIROCI(E var0, E var1) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(E var0, E var1, E var2) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(E var0, E var1, E var2, E var3) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(E var0, E var1, E var2, E var3, E var4) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3, var4);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(E var0, E var1, E var2, E var3, E var4, E var5) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3, var4, var5);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(E var0, E var1, E var2, E var3, E var4, E var5, E var6) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3, var4, var5, var6);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(E var0, E var1, E var2, E var3, E var4, E var5, E var6, E var7) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(E var0, E var1, E var2, E var3, E var4, E var5, E var6, E var7, E var8) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      E var0, E var1, E var2, E var3, E var4, E var5, E var6, E var7, E var8, E var9
   ) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      E var0, E var1, E var2, E var3, E var4, E var5, E var6, E var7, E var8, E var9, E var10
   ) {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   @SafeVarargs
   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      E var0, E var1, E var2, E var3, E var4, E var5, E var6, E var7, E var8, E var9, E var10, E var11, E... var12
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var12.length <= 2147483635, "the total number of elements must fit in an int"
      );
      Object[] var13 = new Object[12 + var12.length];
      var13[0] = var0;
      var13[1] = var1;
      var13[2] = var2;
      var13[3] = var3;
      var13[4] = var4;
      var13[5] = var5;
      var13[6] = var6;
      var13[7] = var7;
      var13[8] = var8;
      var13[9] = var9;
      var13[10] = var10;
      var13[11] = var11;
      System.arraycopy(var12, 0, var13, 12, var12.length);
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var13);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HRHRHOIHHCROROIOIRHOCRRIROCIRH(Iterable<? extends E> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return var0 instanceof Collection ? HORHHICRICRIRORRRICCCOOHOHHIHI((Collection<? extends E>)var0) : CCCRIROROCORHRRIIOCIOHRCROIOHH(var0.iterator());
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HORHHICRICRIRORRRICCCOOHOHHIHI(Collection<? extends E> var0) {
      if (var0 instanceof OCIOOCROCHIRCORROHHROCCIIOHOOI) {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC var1 = ((OCIOOCROCHIRCORROHHROCCIIOHOOI)var0).OIHHHCRIOOIRRCHCOCOORRIROIIRIC();
         return var1.isPartialView() ? IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1.toArray()) : var1;
      } else {
         return HRHRHOIHHCROROIOIRHOCRRIROCIRH(var0.toArray());
      }
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> CCCRIROROCORHRRIIOCIOHRCROIOHH(Iterator<? extends E> var0) {
      if (!var0.hasNext()) {
         return HRIOHCOHCIOHCIHIOCCRCCHIROCOOR();
      } else {
         Object var1 = var0.next();
         return !var0.hasNext()
            ? CIOHCRRCROROHOCHHRCHOHRCROIICO((E)var1)
            : new CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>()
               .RHCRORHHHHHOOICIOORORRHCIHOCII((E)var1)
               .RCOORCCHCORROOCRICIICHHOIOROOI(var0)
               .IRICRCRCICCCCCROOCOOCOHRIORHRC();
      }
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(E[] var0) {
      switch (var0.length) {
         case 0:
            return HRIOHCOHCIOHCIHIOCCRCCHIROCOOR();
         case 1:
            return CIOHCRRCROROHOCHHRCHOHRCROIICO((E)var0[0]);
         default:
            return HRHRHOIHHCROROIOIRHOCRRIROCIRH((Object[])var0.clone());
      }
   }

   public static <E extends Comparable<? super E>> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(Iterable<? extends E> var0) {
      Comparable[] var1 = OICRCCIHHCROIIIRRIOIIOOOHOHOIC.toArray(var0, new Comparable[0]);
      CHORRCOHCRROIOCRHRCCHRIIIHCHIR.checkElementsNotNull(var1);
      Arrays.sort((Object[])var1);
      return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1);
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Comparator<? super E> var0, Iterable<? extends E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      Object[] var2 = OICRCCIHHCROIIIRRIOIIOOOHOHOIC.toArray(var1);
      CHORRCOHCRROIOCRHRCCHRIIIHCHIR.checkElementsNotNull(var2);
      Arrays.sort(var2, var0);
      return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var2);
   }

   private static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HRHRHOIHHCROROIOIRHOCRRIROCIRH(Object... var0) {
      return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(CHORRCOHCRROIOCRHRCCHRIIIHCHIR.checkElementsNotNull(var0));
   }

   static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(Object[] var0) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var0.length);
   }

   static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(Object[] var0, int var1) {
      switch (var1) {
         case 0:
            return HRIOHCOHCIOHCIHIOCCRCCHIROCOOR();
         case 1:
            return CIOHCRRCROROHOCHHRCHOHRCROIICO((E)var0[0]);
         default:
            if (var1 < var0.length) {
               var0 = Arrays.copyOf(var0, var1);
            }

            return new ICRIORROHOOHHHHIOCHRIHOIRCCCHH<>(var0);
      }
   }

   CIIRCOCIRRROCRCICORRRIOCRRIRRC() {
   }

   @Override
   public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
      return this.OIOCOICCIORRRORCIRCCOROOIHCRIH();
   }

   public RCOICOIHROHHHRHRHHIHIHOHOCHIOH<E> OIOCOICCIORRRORCIRCCOROOIHCRIH() {
      return this.CCRRROIRIHCHRHIIHRIORIOORCHRIH(0);
   }

   public RCOICOIHROHHHRHRHHIHIHOHOCHIOH<E> CCRRROIRIHCHRHIIHRIORIOORCHRIH(int var1) {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>(
         this.size(), var1
      ) {
         @Override
         protected E get(int var1) {
            return (E)CIIRCOCIRRROCRCICORRRIOCRRIRRC.this.get(var1);
         }
      };
   }

   @Override
   public void forEach(Consumer<? super E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      int var2 = this.size();

      for (int var3 = 0; var3 < var2; var3++) {
         var1.accept(this.get(var3));
      }
   }

   @Override
   public int indexOf(@Nullable Object var1) {
      return var1 == null ? -1 : RRRROCIICIHHCCOHRCHCCOIHOHCHOH.indexOfImpl(this, var1);
   }

   @Override
   public int lastIndexOf(@Nullable Object var1) {
      return var1 == null ? -1 : RRRROCIICIHHCCOHRCHCCOIHOHCHOH.lastIndexOfImpl(this, var1);
   }

   @Override
   public boolean contains(@Nullable Object var1) {
      return this.indexOf(var1) >= 0;
   }

   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HHRCRRIRHRIHRCIICHHIOIRCRHORHI(int var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
         var1, var2, this.size()
      );
      int var3 = var2 - var1;
      if (var3 == this.size()) {
         return this;
      } else if (var3 == 0) {
         return HRIOHCOHCIOHCIHIOCCRCCHIROCOOR();
      } else {
         return var3 == 1 ? CIOHCRRCROROHOCHHRCHOHRCROIICO(this.get(var1)) : this.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(var1, var2);
      }
   }

   CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(int var1, int var2) {
      return new CIIRCOCIRRROCRCICORRRIOCRRIRRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2 - var1);
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final boolean addAll(int var1, Collection<? extends E> var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final E set(int var1, E var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void add(int var1, E var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final E remove(int var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void replaceAll(UnaryOperator<E> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void sort(Comparator<? super E> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public final CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OIHHHCRIOOIRRCHCOCOORRIROIIRIC() {
      return this;
   }

   @Override
   public Spliterator<E> spliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.indexed(this.size(), 1296, this::get);
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      int var3 = this.size();

      for (int var4 = 0; var4 < var3; var4++) {
         var1[var2 + var4] = this.get(var4);
      }

      return var2 + var3;
   }

   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> COOHCRCICHCHCIORHCOOCHCCIOHOCC() {
      return (CIIRCOCIRRROCRCICORRRIOCRRIRRC<E>)(this.size() <= 1 ? this : new CIIRCOCIRRROCRCICORRRIOCRRIRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(this));
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.equalsImpl(this, var1);
   }

   @Override
   public int hashCode() {
      int var1 = 1;
      int var2 = this.size();

      for (int var3 = 0; var3 < var2; var3++) {
         var1 = 31 * var1 + this.get(var3).hashCode();
         var1 = ~(~var1);
      }

      return var1;
   }

   private void readObject(ObjectInputStream var1) {
      throw new InvalidObjectException("Use SerializedForm");
   }

   @Override
   Object writeReplace() {
      return new CIIRCOCIRRROCRCICORRRIOCRRIRRC.ORHIICHHOORORCHROCCICIIICCRHHI(this.toArray());
   }

   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> OCCORCOOIOICCRHCCOHHOIHCHRRRHR() {
      return new CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> IICIHRIHOROIORHRHHOROIRCCHIHCI(int var0) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var0, "expectedSize");
      return new CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0);
   }

   class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> {
      final transient int ROIICCRORCOOCRCCIIOIROHORRCICR;
      final transient int ORHHROHICRRRRHHIHOIHIHRICICCCO;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var2, int var3) {
         this.ROIICCRORCOOCRCCIIOIROHORRCICR = var2;
         this.ORHHROHICRRRRHHIHOIHIHRICICCCO = var3;
      }

      @Override
      public int size() {
         return this.ORHHROHICRRRRHHIHOIHIHRICICCCO;
      }

      @Override
      public E get(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, this.ORHHROHICRRRRHHIHOIHIHRICICCCO
         );
         return CIIRCOCIRRROCRCICORRRIOCRRIRRC.this.get(var1 + this.ROIICCRORCOOCRCCIIOIROHORRCICR);
      }

      @Override
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HHRCRRIRHRIHRCIICHHIOIRCRHORHI(int var1, int var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
            var1, var2, this.ORHHROHICRRRRHHIHOIHIHRICICCCO
         );
         return CIIRCOCIRRROCRCICORRRIOCRRIRRC.this.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
            var1 + this.ROIICCRORCOOCRCCIIOIROHORRCICR, var2 + this.ROIICCRORCOOCRCCIIOIROHORRCICR
         );
      }

      @Override
      boolean isPartialView() {
         return true;
      }
   }

   static class ORHIICHHOORORCHROCCICIIICCRHHI implements Serializable {
      final Object[] RORROOHHIHRHIRRCIRRRCHCHHOHOCC;
      private static final long IIIICRHHCCRRHCCCIRHHIOICRRHCIR = 0L;

      ORHIICHHOORORCHROCCICIIICCRHHI(Object[] var1) {
         this.RORROOHHIHRHIRRCIRRRCHCHHOHOCC = var1;
      }

      Object readResolve() {
         return CIIRCOCIRRROCRCICORRRIOCRRIRRC.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(this.RORROOHHIHRHIRRCIRRRCHCHHOHOCC);
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI<E> extends CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> {
      private final transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> ICHOIRCHIIHRROOCHIIICOORCHIHRR;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> var1) {
         this.ICHOIRCHIIHRROOCHIIICOORCHIHRR = var1;
      }

      private int reverseIndex(int var1) {
         return this.size() - 1 - var1;
      }

      private int reversePosition(int var1) {
         return this.size() - var1;
      }

      @Override
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> COOHCRCICHCHCIORHCOOCHCCIOHOCC() {
         return this.ICHOIRCHIIHRROOCHIIICOORCHIHRR;
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         return this.ICHOIRCHIIHRROOCHIIICOORCHIHRR.contains(var1);
      }

      @Override
      public int indexOf(@Nullable Object var1) {
         int var2 = this.ICHOIRCHIIHRROOCHIIICOORCHIHRR.lastIndexOf(var1);
         return var2 >= 0 ? this.reverseIndex(var2) : -1;
      }

      @Override
      public int lastIndexOf(@Nullable Object var1) {
         int var2 = this.ICHOIRCHIIHRROOCHIIICOORCHIHRR.indexOf(var1);
         return var2 >= 0 ? this.reverseIndex(var2) : -1;
      }

      @Override
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HHRCRRIRHRIHRCIICHHIOIRCRHORHI(int var1, int var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
            var1, var2, this.size()
         );
         return this.ICHOIRCHIIHRROOCHIIICOORCHIHRR
            .HHRCRRIRHRIHRCIICHHIOIRCRHORHI(this.reversePosition(var2), this.reversePosition(var1))
            .COOHCRCICHCHCIORHCOOCHCCIOHOCC();
      }

      @Override
      public E get(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, this.size()
         );
         return this.ICHOIRCHIIHRROOCHIIICOORCHIHRR.get(this.reverseIndex(var1));
      }

      @Override
      public int size() {
         return this.ICHOIRCHIIHRROOCHIIICOORCHIHRR.size();
      }

      @Override
      boolean isPartialView() {
         return this.ICHOIRCHIIHRROOCHIIICOORCHIHRR.isPartialView();
      }
   }

   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> extends OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> {
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
      Object[] contents;
      private int size;
      private boolean forceCopy;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         this(4);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1) {
         this.contents = new Object[var1];
         this.size = 0;
      }

      private void getReadyToExpandTo(int var1) {
         if (this.contents.length < var1) {
            this.contents = Arrays.copyOf(this.contents, expandedCapacity(this.contents.length, var1));
            this.forceCopy = false;
         } else if (this.forceCopy) {
            this.contents = Arrays.copyOf(this.contents, this.contents.length);
            this.forceCopy = false;
         }
      }

      @CanIgnoreReturnValue
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RHCRORHHHHHOOICIOORORRHCIHOCII(E var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.getReadyToExpandTo(this.size + 1);
         this.contents[this.size++] = var1;
         return this;
      }

      @CanIgnoreReturnValue
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> ORIRROORIIOOHHOHRIHCCRRHIORIOI(E... var1) {
         CHORRCOHCRROIOCRHRCCHRIIIHCHIR.checkElementsNotNull(var1);
         this.add(var1, var1.length);
         return this;
      }

      private void add(Object[] var1, int var2) {
         this.getReadyToExpandTo(this.size + var2);
         System.arraycopy(var1, 0, this.contents, this.size, var2);
         this.size += var2;
      }

      @CanIgnoreReturnValue
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> ORIRROORIIOOHHOHRIHCCRRHIORIOI(Iterable<? extends E> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (var1 instanceof Collection) {
            Collection var2 = (Collection)var1;
            this.getReadyToExpandTo(this.size + var2.size());
            if (var2 instanceof OCIOOCROCHIRCORROHHROCCIIOHOOI) {
               OCIOOCROCHIRCORROHHROCCIIOHOOI var3 = (OCIOOCROCHIRCORROHHROCCIIOHOOI)var2;
               this.size = var3.copyIntoArray(this.contents, this.size);
               return this;
            }
         }

         super.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var1);
         return this;
      }

      @CanIgnoreReturnValue
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RCOORCCHCORROOCRICIICHHOIOROOI(Iterator<? extends E> var1) {
         super.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
         return this;
      }

      @CanIgnoreReturnValue
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> var1
      ) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.add(var1.contents, var1.size);
         return this;
      }

      public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IRICRCRCICCCCCROOCOOCOHRIORHRC() {
         this.forceCopy = true;
         return CIIRCOCIRRROCRCICORRRIOCRRIRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.contents, this.size);
      }
   }
}
