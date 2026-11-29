package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotMock;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.checkerframework.checker.nullness.qual.Nullable;

@DoNotMock("Use ImmutableMap.of or another implementation")
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
public abstract class IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> implements Serializable, Map<K, V> {
   static final Entry<?, ?>[] IOIHCCIHOORHROHRCRIRIHCOIORCCH = new Entry[0];
   @LazyInit
   @RetainedWith
   private transient RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> OCHICICCICOCCCRCOHORHIHOIRRORI;
   @LazyInit
   @RetainedWith
   private transient RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HROOOCICRIICOROIRHROOOCHIOROIO;
   @LazyInit
   @RetainedWith
   private transient OCIOOCROCHIRCORROHHROCCIIOHOOI<V> HRORCOIHCRICRICCCCHRCIRHOHIHRH;
   @LazyInit
   private transient OCOOROCOIOCICCHICHCCROOOORRIIH<K, V> OCCOCHROOIHCICRCCHIIICHCRCRHCC;

   public static <T, K, V> Collector<T, ?, IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V>> toImmutableMap(
      Function<? super T, ? extends K> var0, Function<? super T, ? extends V> var1
   ) {
      return RROHRHCCHOHRRRCIOHHIICIRHRICCC.toImmutableMap(var0, var1);
   }

   public static <T, K, V> Collector<T, ?, IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V>> toImmutableMap(
      Function<? super T, ? extends K> var0, Function<? super T, ? extends V> var1, BinaryOperator<V> var2
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      return Collectors.collectingAndThen(
         Collectors.toMap(var0, var1, var2, LinkedHashMap::new), IRHCOCCOCCIHRORORCRHOHHRIIOORO::IROIOHIOOCRRCROHIRIOHIRRRRHCRI
      );
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> OCHICCCHHHIIROOCRHIIIHOHICOHOR() {
      return (IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V>)OHORIROHIOCOROIHOCCRIRROCOIHHH.HOROCOHHOIHOIOOCROHIOCOCCRCIRR;
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> HRHRHOIHHCROROIOIRHOCRRIROCIRH(K var0, V var1) {
      return OICIIHCRCRRRIRICIOOOCRIICHRIRO.IROORICIORORHHCIRCHOCRHIOOCHHR((K)var0, (V)var1);
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CIHOHRHCCIIHROIICOIICCHCHRHHOH(K var0, V var1, K var2, V var3) {
      return OHORIROHIOCOROIHOCCRIRROCOIHHH.ORHIICHHOORORCHROCCICIIICCRHHI(entryOf(var0, var1), entryOf(var2, var3));
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CIHOHRHCCIIHROIICOIICCHCHRHHOH(K var0, V var1, K var2, V var3, K var4, V var5) {
      return OHORIROHIOCOROIHOCCRIRROCOIHHH.ORHIICHHOORORCHROCCICIIICCRHHI(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5));
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CIHOHRHCCIIHROIICOIICCHCHRHHOH(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      return OHORIROHIOCOROIHOCCRIRROCOIHHH.ORHIICHHOORORCHROCCICIIICCRHHI(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7));
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9
   ) {
      return OHORIROHIOCOROIHOCCRIRROCOIHHH.ORHIICHHOORORCHROCCICIIICCRHHI(
         entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7), entryOf(var8, var9)
      );
   }

   static <K, V> Entry<K, V> entryOf(K var0, V var1) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var0, var1);
      return new SimpleImmutableEntry<>((K)var0, (V)var1);
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> HICCCROOCCCIHCRCOICOOOHRIHCCHO() {
      return new IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> HICCICCHRRIOIOHIHHHHHHCOIHICIR(int var0) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var0, "expectedSize");
      return new IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0);
   }

   static void checkNoConflict(boolean var0, String var1, Entry<?, ?> var2, Entry<?, ?> var3) {
      if (!var0) {
         throw conflictException(var1, var2, var3);
      }
   }

   static IllegalArgumentException conflictException(String var0, Object var1, Object var2) {
      return new IllegalArgumentException("Multiple entries with same " + var0 + ": " + var1 + " and " + var2);
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> IROIOHIOOCRRCROHIRIOHIRRRRHCRI(Map<? extends K, ? extends V> var0) {
      if (var0 instanceof IRHCOCCOCCIHRORORCRHOHHRIIOORO && !(var0 instanceof SortedMap)) {
         IRHCOCCOCCIHRORORCRHOHHRIIOORO var1 = (IRHCOCCOCCIHRORORCRHOHHRIIOORO)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      } else if (var0 instanceof EnumMap) {
         return CIHOHRHCCIIHROIICOIICCHCHRHHOH((EnumMap<K, ? extends V>)var0);
      }

      return HORHHICRICRIRORRRICCCOOHOHHIHI(var0.entrySet());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> HORHHICRICRIRORRRICCCOOHOHHIHI(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      Entry[] var1 = OICRCCIHHCROIIIRRIOIIOOOHOHOIC.toArray(var0, IOIHCCIHOORHROHRCRIRIHCOIORCCH);
      switch (var1.length) {
         case 0:
            return OCHICCCHHHIIROOCRHIIIHOHICOHOR();
         case 1:
            Entry var2 = var1[0];
            return HRHRHOIHHCROROIOIRHOCRRIROCIRH((K)var2.getKey(), (V)var2.getValue());
         default:
            return OHORIROHIOCOROIHOCCRIRROCOIHHH.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
      }
   }

   private static <K extends Enum<K>, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CIHOHRHCCIIHROIICOIICCHCHRHHOH(EnumMap<K, ? extends V> var0) {
      EnumMap var1 = new EnumMap(var0);

      for (Entry var3 : var1.entrySet()) {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var3.getKey(), var3.getValue());
      }

      return OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
   }

   IRHCOCCOCCIHRORORCRHOHHRIIOORO() {
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final V put(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final V putIfAbsent(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean replace(K var1, V var2, V var3) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final V replace(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final V computeIfAbsent(K var1, Function<? super K, ? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final V computeIfPresent(K var1, BiFunction<? super K, ? super V, ? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final V compute(K var1, BiFunction<? super K, ? super V, ? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final V merge(K var1, V var2, BiFunction<? super V, ? super V, ? extends V> var3) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void putAll(Map<? extends K, ? extends V> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void replaceAll(BiFunction<? super K, ? super V, ? extends V> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final V remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean remove(Object var1, Object var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean isEmpty() {
      return this.size() == 0;
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.get(var1) != null;
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return this.RRHCCHCCIRRCOHOCICOHIHROCHCRIO().contains(var1);
   }

   @Override
   public abstract V get(@Nullable Object var1);

   @Override
   public final V getOrDefault(@Nullable Object var1, @Nullable V var2) {
      Object var3 = this.get(var1);
      return (V)(var3 != null ? var3 : var2);
   }

   public RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> RIHHICCOOHIORIHCOHCHROOCORIOOR() {
      RIHOIOIHIIHHORRORRIICOCHRCIIII var1 = this.OCHICICCICOCCCRCOHORHIHOIRRORI;
      return var1 == null ? (this.OCHICICCICOCCCRCOHORHIHOIRRORI = this.IOICOCCIRHHOCIHRHIOCIOCICRCCOH()) : var1;
   }

   abstract RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> IOICOCCIRHHOCIHRHIOCIOCICRCCOH();

   public RIHOIOIHIIHHORRORRIICOCHRCIIII<K> CHCIHOOHOIHCIORRRHHCOOORCHHCOI() {
      RIHOIOIHIIHHORRORRIICOCHRCIIII var1 = this.HROOOCICRIICOROIRHROOOCHIOROIO;
      return var1 == null ? (this.HROOOCICRIICOROIRHROOOCHIOROIO = this.HHHORRRCCOHIOCCOHCOCIOOCIHRRRO()) : var1;
   }

   abstract RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO();

   HIIRRCRRCIICRRIRICCOHRROHIOICO<K> CIORHIRIRORHIIOROOHOROIHHOIRHO() {
      final HIIRRCRRCIICRRIRICCOHRROHIOICO var1 = this.RIHHICCOOHIORIHCOHCHROOCORIOOR().COCHRCIRHHRCROOORIHRCIRHRHHCIH();
      return new HIIRRCRRCIICRRIRICCOHRROHIOICO<K>() {
         @Override
         public boolean hasNext() {
            return var1.hasNext();
         }

         @Override
         public K next() {
            return (K)((Entry)var1.next()).getKey();
         }
      };
   }

   Spliterator<K> keySpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(this.RIHHICCOOHIORIHCOHCHROOCORIOOR().spliterator(), Entry::getKey);
   }

   public OCIOOCROCHIRCORROHHROCCIIOHOOI<V> RRHCCHCCIRRCOHOCICOHIHROCHCRIO() {
      OCIOOCROCHIRCORROHHROCCIIOHOOI var1 = this.HRORCOIHCRICRICCCCHRCIRHOHIHRH;
      return var1 == null ? (this.HRORCOIHCRICRICCCCHRCIRHOHIHRH = this.CHIHHOCIHCCCRRHRHICRIROHHIIRHC()) : var1;
   }

   abstract OCIOOCROCHIRCORROHHROCCIIOHOOI<V> CHIHHOCIHCCCRRHRHICRIROHHIIRHC();

   public OCOOROCOIOCICCHICHCCROOOORRIIH<K, V> HHORCIIOHIHHRHIHOOCRHHOCROOCHC() {
      if (this.isEmpty()) {
         return OCOOROCOIOCICCHICHCCROOOORRIIH.RCIIHRCHCCIORHORCIHIHHIHRIOHHO();
      } else {
         OCOOROCOIOCICCHICHCCROOOORRIIH var1 = this.OCCOCHROOIHCICRCCHIIICHCRCRHCC;
         return var1 == null
            ? (
               this.OCCOCHROOIHCICRCCHIIICHCRCRHCC = new OCOOROCOIOCICCHICHCCROOOORRIIH<>(
                  new IRHCOCCOCCIHRORORCRHOHHRIIOORO.ORHIICHHOORORCHROCCICIIICCRHHI(), this.size(), null
               )
            )
            : var1;
      }
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.equalsImpl(this, var1);
   }

   abstract boolean isPartialView();

   @Override
   public int hashCode() {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.hashCodeImpl(this.RIHHICCOOHIORIHCOHCHROOCORIOOR());
   }

   boolean isHashCodeFast() {
      return false;
   }

   @Override
   public String toString() {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.toStringImpl(this);
   }

   Object writeReplace() {
      return new IRHCOCCOCCIHRORORCRHOHHRIIOORO.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this);
   }

   static class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements Serializable {
      private final Object[] CCORHRCOHIHCIOIRCIRRIHHRICRIIC;
      private final Object[] ICRROICIHHHIOOHHIRHOHCORIICHOR;
      private static final long CHCOIIIIRCICCIROCROCCOCOHRIICC = 0L;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(IRHCOCCOCCIHRORORCRHOHHRIIOORO<?, ?> var1) {
         this.CCORHRCOHIHCIOIRCIRRIHHRICRIIC = new Object[var1.size()];
         this.ICRROICIHHHIOOHHIRHOHCORIICHOR = new Object[var1.size()];
         int var2 = 0;

         for (HIIRRCRRCIICRRIRICCOHRROHIOICO var3 = var1.RIHHICCOOHIORIHCOHCHROOCORIOOR().COCHRCIRHHRCROOORIHRCIRHRHHCIH(); var3.hasNext(); var2++) {
            Entry var4 = (Entry)var3.next();
            this.CCORHRCOHIHCIOIRCIRRIHHRICRIIC[var2] = var4.getKey();
            this.ICRROICIHHHIOOHHIRHOHCORIICHOR[var2] = var4.getValue();
         }
      }

      Object readResolve() {
         IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = new IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.CCORHRCOHIHCIOIRCIRRIHHRICRIIC.length
         );
         return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
      }

      Object ORHIICHHOORORCHROCCICIIICCRHHI(IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<Object, Object> var1) {
         for (int var2 = 0; var2 < this.CCORHRCOHIHCIOIRCIRRIHHRICRIIC.length; var2++) {
            var1.CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.CCORHRCOHIHCIOIRCIRRIHHRICRIIC[var2], this.ICRROICIHHHIOOHHIRHOHCORIICHOR[var2]);
         }

         return var1.RRIIROHRCOOIOIORIRROICHHIRHHOR();
      }
   }

   private final class ORHIICHHOORORCHROCCICIIICCRHHI
      extends IRHCOCCOCCIHRORORCRHOHHRIIOORO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, RIHOIOIHIIHHORRORRIICOCHRCIIII<V>> {
      private ORHIICHHOORORCHROCCICIIICCRHHI() {
      }

      @Override
      public int size() {
         return IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.size();
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO() {
         return IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.CHCIHOOHOIHCIORRRHHCOOORCHHCOI();
      }

      @Override
      public boolean containsKey(@Nullable Object var1) {
         return IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.containsKey(var1);
      }

      public RIHOIOIHIIHHORRORRIICOCHRCIIII<V> HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(@Nullable Object var1) {
         Object var2 = IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.get(var1);
         return var2 == null ? null : RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((V)var2);
      }

      @Override
      boolean isPartialView() {
         return IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.isPartialView();
      }

      @Override
      public int hashCode() {
         return IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.hashCode();
      }

      @Override
      boolean isHashCodeFast() {
         return IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.isHashCodeFast();
      }

      @Override
      HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, RIHOIOIHIIHHORRORRIICOCHRCIIII<V>>> OCRHIRRHCIOCCIHRHHCIHCROCICOHC() {
         final HIIRRCRRCIICRRIRICCOHRROHIOICO var1 = IRHCOCCOCCIHRORORCRHOHHRIIOORO.this.RIHHICCOOHIORIHCOHCHROOCORIOOR().COCHRCIRHHRCROOORIHRCIRHRHHCIH();
         return new HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, RIHOIOIHIIHHORRORRIICOCHRCIIII<V>>>() {
            @Override
            public boolean hasNext() {
               return var1.hasNext();
            }

            public Entry<K, RIHOIOIHIIHHORRORRIICOCHRCIIII<V>> next() {
               final Entry var1x = (Entry)var1.next();
               return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, RIHOIOIHIIHHORRORRIICOCHRCIIII<V>>() {
                  @Override
                  public K getKey() {
                     return (K)var1x.getKey();
                  }

                  public RIHOIOIHIIHHORRORRIICOCHRCIIII<V> OOHRHIOCIHIOCHOCOCCOIORICRRROR() {
                     return RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((V)var1x.getValue());
                  }
               };
            }
         };
      }
   }

   abstract static class OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> extends IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> {
      abstract HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>> OCRHIRRHCIOCCIHRHHCIHCROCICOHC();

      Spliterator<Entry<K, V>> entrySpliterator() {
         return Spliterators.spliterator(this.OCRHIRRHCIOCCIHRHHCIHCROCICOHC(), (long)this.size(), 1297);
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO() {
         return new IOCHOCIHHRRRRHHCCCCHIHOCRCOORH<>(this);
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> IOICOCCIRHHOCIHRHIOCIOCICRCCOH() {
         class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OCHHIROIOICRRCCOIIHRRIRICRCCRO<K, V> {
            @Override
            IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CCOCIHHRRHCOROCRCCRICOIOHCIHHI() {
               return OROIHROHIRIOOOCCICOOOICHRCOCHI.this;
            }

            @Override
            public HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
               return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.OCRHIRRHCIOCCIHRHHCIHCROCICOHC();
            }
         }

         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      OCIOOCROCHIRCORROHHROCCIIOHOOI<V> CHIHHOCIHCCCRRHRHICRIROHHIIRHC() {
         return new HROIOHHIIHORHROIOHROHHCCCCHRIO<>(this);
      }
   }

   @DoNotMock
   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
      @Nullable
      Comparator<? super V> valueComparator;
      Entry<K, V>[] entries;
      int size;
      boolean entriesUsed;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         this(4);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1) {
         this.entries = new Entry[var1];
         this.size = 0;
         this.entriesUsed = false;
      }

      private void ensureCapacity(int var1) {
         if (var1 > this.entries.length) {
            this.entries = Arrays.copyOf(
               this.entries, OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.expandedCapacity(this.entries.length, var1)
            );
            this.entriesUsed = false;
         }
      }

      @CanIgnoreReturnValue
      public IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> CIORRIHHOHCOOOHRIIRORCORIIOIRH(K var1, V var2) {
         this.ensureCapacity(this.size + 1);
         Entry var3 = IRHCOCCOCCIHRORORCRHOHHRIIOORO.entryOf(var1, var2);
         this.entries[this.size++] = var3;
         return this;
      }

      @CanIgnoreReturnValue
      public IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> CRHHIICHIHHRROHRRHCORCOHRCHCIO(Entry<? extends K, ? extends V> var1) {
         return this.CIORRIHHOHCOOOHRIIRORCORIIOIRH((K)var1.getKey(), (V)var1.getValue());
      }

      @CanIgnoreReturnValue
      public IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> IHHIHHCRHRRICOORHOOHRIHRHICRRH(Map<? extends K, ? extends V> var1) {
         return this.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1.entrySet());
      }

      @CanIgnoreReturnValue
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      public IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(
         Iterable<? extends Entry<? extends K, ? extends V>> var1
      ) {
         if (var1 instanceof Collection) {
            this.ensureCapacity(this.size + ((Collection)var1).size());
         }

         for (Entry var3 : var1) {
            this.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var3);
         }

         return this;
      }

      @CanIgnoreReturnValue
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      public IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Comparator<? super V> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.valueComparator == null, "valueComparator was already set"
         );
         this.valueComparator = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1, "valueComparator"
         );
         return this;
      }

      @CanIgnoreReturnValue
      IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
         IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> var1
      ) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.ensureCapacity(this.size + var1.size);
         System.arraycopy(var1.entries, 0, this.entries, this.size, var1.size);
         this.size = this.size + var1.size;
         return this;
      }

      public IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> RRIIROHRCOOIOIORIRROICHHIRHHOR() {
         if (this.valueComparator != null) {
            if (this.entriesUsed) {
               this.entries = Arrays.copyOf(this.entries, this.size);
            }

            Arrays.sort(
               this.entries,
               0,
               this.size,
               RIIRCHROICOICIIOHCRRRIRRROCORI.COCRRIIORICRHHIIIIORHRCHRIOCHR(this.valueComparator)
                  .CRROROCORRCIRRHIIORHICIRIHICIH(RRIOHIIROHIROCIHCICIIHRORCCRRC.OOHIOOHROCCOIHRIIOICORCCRHOHHR())
            );
         }

         switch (this.size) {
            case 0:
               return IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR();
            case 1:
               return IRHCOCCOCCIHRORORCRHOHHRIIOORO.HRHRHOIHHCROROIOIRHOCRRIROCIRH(this.entries[0].getKey(), this.entries[0].getValue());
            default:
               this.entriesUsed = true;
               return OHORIROHIOCOROIHOCCRIRROCOIHHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.size, this.entries);
         }
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
      IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CCOOCRICOHOIOIROIIIORORIRRIRIO() {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.valueComparator == null, "buildJdkBacked is only for testing; can't use valueComparator"
         );
         switch (this.size) {
            case 0:
               return IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR();
            case 1:
               return IRHCOCCOCCIHRORORCRHOHHRIIOORO.HRHRHOIHHCROROIOIRHOCRRIROCIRH(this.entries[0].getKey(), this.entries[0].getValue());
            default:
               this.entriesUsed = true;
               return HHRCRRIRHRIHRCIICHHIOIRCRHORHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.size, this.entries);
         }
      }
   }
}
