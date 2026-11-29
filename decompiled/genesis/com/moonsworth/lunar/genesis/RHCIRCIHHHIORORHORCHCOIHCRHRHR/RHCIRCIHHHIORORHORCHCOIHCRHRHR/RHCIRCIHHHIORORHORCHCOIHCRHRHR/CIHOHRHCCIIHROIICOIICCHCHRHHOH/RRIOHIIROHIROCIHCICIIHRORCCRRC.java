package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collector.Characteristics;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class RRIOHIIROHIROCIHCICIIHRORCCRRC {
   private RRIOHIIROHIROCIHCICIIHRORCCRRC() {
   }

   static <K> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<K, ?>, K> ORCHIHIICROROCOICCOIIOCHHHCOHO() {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.RCOORCCHCORROOCRICIICHHOIOROOI.KEY;
   }

   static <V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<?, V>, V> OOHIOOHROCCOIHRIIOICORCCRHOHHR() {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.RCOORCCHCORROOCRICIICHHOIOROOI.VALUE;
   }

   static <K, V> Iterator<K> keyIterator(Iterator<Entry<K, V>> var0) {
      return new IIHRORROCCCIOOHICIHRRROIIIOIOC<Entry<K, V>, K>(var0) {
         K transform(Entry<K, V> var1) {
            return (K)var1.getKey();
         }
      };
   }

   static <K, V> Iterator<V> valueIterator(Iterator<Entry<K, V>> var0) {
      return new IIHRORROCCCIOOHICIHRRROIIIOIOC<Entry<K, V>, V>(var0) {
         V transform(Entry<K, V> var1) {
            return (V)var1.getValue();
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <K extends Enum<K>, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> RHRHOHOIRROICORHCRHHCOROCORIOO(Map<K, ? extends V> var0) {
      if (var0 instanceof OHCCHIOCOIOIOCOHICCOHHCRIOOOIR) {
         return (OHCCHIOCOIOIOCOHICCOHHCRIOOOIR)var0;
      } else {
         Iterator var1 = var0.entrySet().iterator();
         if (!var1.hasNext()) {
            return IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR();
         } else {
            Entry var2 = (Entry)var1.next();
            Enum var3 = (Enum)var2.getKey();
            Object var4 = var2.getValue();
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(
               var3, var4
            );
            Class var5 = var3.getDeclaringClass();
            EnumMap var6 = new EnumMap(var5);
            var6.put((K)var3, var4);

            while (var1.hasNext()) {
               Entry var7 = (Entry)var1.next();
               Enum var8 = (Enum)var7.getKey();
               Object var9 = var7.getValue();
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(
                  var8, var9
               );
               var6.put((K)var8, var9);
            }

            return OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.ORHIICHHOORORCHROCCICIIICCRHHI(var6);
         }
      }
   }

   public static <T, K extends Enum<K>, V> Collector<T, ?, IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V>> toImmutableEnumMap(
      Function<? super T, ? extends K> var0, Function<? super T, ? extends V> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return Collector.of(
         () -> new RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI((var0x, var1x) -> {
               throw new IllegalArgumentException("Multiple values for key: " + var0x + ", " + var1x);
            }),
         (var2, var3) -> {
            Enum var4 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               (Enum)var0.apply(var3), "Null key for input %s", var3
            );
            Object var5 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1.apply(var3), "Null value for input %s", var3
            );
            var2.put((K)var4, var5);
         },
         RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI::RHCIRCIHHHIORORHORCHCOIHCRHRHR,
         RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI::RRORHCCOOCHRORCOCOCICOOCOICOOH,
         Characteristics.UNORDERED
      );
   }

   public static <T, K extends Enum<K>, V> Collector<T, ?, IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V>> toImmutableEnumMap(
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
      return Collector.of(
         () -> new RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2),
         (var2x, var3) -> {
            Enum var4 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               (Enum)var0.apply(var3), "Null key for input %s", var3
            );
            Object var5 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1.apply(var3), "Null value for input %s", var3
            );
            var2x.put((K)var4, var5);
         },
         RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI::RHCIRCIHHHIORORHORCHCOIHCRHRHR,
         RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI::RRORHCCOOCHRORCOCOCICOOCOICOOH
      );
   }

   public static <K, V> HashMap<K, V> newHashMap() {
      return new HashMap<>();
   }

   public static <K, V> HashMap<K, V> newHashMap(Map<? extends K, ? extends V> var0) {
      return new HashMap<>(var0);
   }

   public static <K, V> HashMap<K, V> newHashMapWithExpectedSize(int var0) {
      return new HashMap<>(capacity(var0));
   }

   static int capacity(int var0) {
      if (var0 < 3) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(
            var0, "expectedSize"
         );
         return var0 + 1;
      } else {
         return var0 < 1073741824 ? (int)((float)var0 / 0.75F + 1.0F) : Integer.MAX_VALUE;
      }
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMap() {
      return new LinkedHashMap<>();
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMap(Map<? extends K, ? extends V> var0) {
      return new LinkedHashMap<>(var0);
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMapWithExpectedSize(int var0) {
      return new LinkedHashMap<>(capacity(var0));
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentMap() {
      return new ConcurrentHashMap<>();
   }

   public static <K extends Comparable, V> TreeMap<K, V> newTreeMap() {
      return new TreeMap<>();
   }

   public static <K, V> TreeMap<K, V> newTreeMap(SortedMap<K, ? extends V> var0) {
      return new TreeMap<>(var0);
   }

   public static <C, K extends C, V> TreeMap<K, V> newTreeMap(@Nullable Comparator<C> var0) {
      return new TreeMap<>(var0);
   }

   public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Class<K> var0) {
      return new EnumMap<>(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         )
      );
   }

   public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Map<K, ? extends V> var0) {
      return new EnumMap<>(var0);
   }

   public static <K, V> IdentityHashMap<K, V> newIdentityHashMap() {
      return new IdentityHashMap<>();
   }

   public static <K, V> CCIROOOHIHOICOORHICRIORICOICIO<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Map<? extends K, ? extends V> var0, Map<? extends K, ? extends V> var1
   ) {
      if (var0 instanceof SortedMap) {
         SortedMap var2 = (SortedMap)var0;
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1);
      } else {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0,
            var1,
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHCOHCICCORIIRCIRIORIICICHOIRC.IOIOIOOIHROHICHCOCOIOORHOORHHI()
         );
      }
   }

   public static <K, V> CCIROOOHIHOICOORHICRIORICOICIO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Map<? extends K, ? extends V> var0,
      Map<? extends K, ? extends V> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHCOHCICCORIIRCIRIORIICICHOIRC<? super V> var2
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      LinkedHashMap var3 = newLinkedHashMap();
      LinkedHashMap var4 = new LinkedHashMap(var1);
      LinkedHashMap var5 = newLinkedHashMap();
      LinkedHashMap var6 = newLinkedHashMap();
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var3, var4, var5, var6);
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHCCCICCIHOORHHIIORCHICRIROCI<>(var3, var4, var5, var6);
   }

   public static <K, V> IHHRCHCHIHOHRCHICRICRRIHHICOII<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(SortedMap<K, ? extends V> var0, Map<? extends K, ? extends V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Comparator var2 = orNaturalOrder(var0.comparator());
      TreeMap var3 = newTreeMap(var2);
      TreeMap var4 = newTreeMap(var2);
      var4.putAll(var1);
      TreeMap var5 = newTreeMap(var2);
      TreeMap var6 = newTreeMap(var2);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0,
         var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHCOHCICCORIIRCIRIORIICICHOIRC.IOIOIOOIHROHICHCOCOIOORHOORHHI(),
         var3,
         var4,
         var5,
         var6
      );
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR<>(var3, var4, var5, var6);
   }

   private static <K, V> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Map<? extends K, ? extends V> var0,
      Map<? extends K, ? extends V> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHCOHCICCORIIRCIRIORIICICHOIRC<? super V> var2,
      Map<K, V> var3,
      Map<K, V> var4,
      Map<K, V> var5,
      Map<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>> var6
   ) {
      for (Entry var8 : var0.entrySet()) {
         Object var9 = var8.getKey();
         Object var10 = var8.getValue();
         if (var1.containsKey(var9)) {
            Object var11 = var4.remove(var9);
            if (var2.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var10, var11)) {
               var5.put(var9, var10);
            } else {
               var6.put(var9, RRIOHIIROHIROCIHCICIIHRORCCRRC.COCRRIIORICRHHIIIIORHRCHRIOCHR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var10, var11));
            }
         } else {
            var3.put(var9, var10);
         }
      }
   }

   private static <K, V> Map<K, V> unmodifiableMap(Map<K, ? extends V> var0) {
      return (Map<K, V>)(var0 instanceof SortedMap ? Collections.unmodifiableSortedMap((SortedMap<K, ? extends V>)var0) : Collections.unmodifiableMap(var0));
   }

   static <E> Comparator<? super E> orNaturalOrder(@Nullable Comparator<? super E> var0) {
      return (Comparator<? super E>)(var0 != null ? var0 : RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI());
   }

   public static <K, V> Map<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Set<K> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var1
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.ORHIICHHOORORCHROCCICIIICCRHHI<>(var0, var1);
   }

   public static <K, V> SortedMap<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      SortedSet<K> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var1
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH<>(var0, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V> NavigableMap<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      NavigableSet<K> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var1
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.OHOICORIHCIHIRCCHHCIRHIIICOOIH<>(var0, var1);
   }

   static <K, V> Iterator<Entry<K, V>> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Set<K> var0,
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var1
   ) {
      return new IIHRORROCCCIOOHICIHRRROIIIOIOC<K, Entry<K, V>>(var0.iterator()) {
         Entry<K, V> transform(K var1x) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var1x, (V)var1.apply(var1x));
         }
      };
   }

   private static <E> Set<E> removeOnlySet(final Set<E> var0) {
      return new ICOHOOOOCRIRIHCIICICIRRCCROIHO<E>() {
         @Override
         protected Set<E> delegate() {
            return var0;
         }

         @Override
         public boolean add(E var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }
      };
   }

   private static <E> SortedSet<E> removeOnlySortedSet(final SortedSet<E> var0) {
      return new OHOIRHHIIHOICOHCOCICHIOHICCCOH<E>() {
         @Override
         protected SortedSet<E> delegate() {
            return var0;
         }

         @Override
         public boolean add(E var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public SortedSet<E> headSet(E var1) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySortedSet((SortedSet<E>)super.headSet(var1));
         }

         @Override
         public SortedSet<E> subSet(E var1, E var2) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySortedSet((SortedSet<E>)super.subSet(var1, var2));
         }

         @Override
         public SortedSet<E> tailSet(E var1) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySortedSet((SortedSet<E>)super.tailSet(var1));
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static <E> NavigableSet<E> removeOnlyNavigableSet(final NavigableSet<E> var0) {
      return new CCOCOHOCHICRCRIIHROCRCHROICICH<E>() {
         @Override
         protected NavigableSet<E> delegate() {
            return var0;
         }

         @Override
         public boolean add(E var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public SortedSet<E> headSet(E var1) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySortedSet((SortedSet<E>)super.headSet(var1));
         }

         @Override
         public NavigableSet<E> headSet(E var1, boolean var2) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlyNavigableSet((NavigableSet<E>)super.headSet(var1, var2));
         }

         @Override
         public SortedSet<E> subSet(E var1, E var2) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySortedSet((SortedSet<E>)super.subSet(var1, var2));
         }

         @Override
         public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlyNavigableSet((NavigableSet<E>)super.subSet(var1, var2, var3, var4));
         }

         @Override
         public SortedSet<E> tailSet(E var1) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySortedSet((SortedSet<E>)super.tailSet(var1));
         }

         @Override
         public NavigableSet<E> tailSet(E var1, boolean var2) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlyNavigableSet((NavigableSet<E>)super.tailSet(var1, var2));
         }

         @Override
         public NavigableSet<E> descendingSet() {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlyNavigableSet(super.descendingSet());
         }
      };
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Iterable<K> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var1
   ) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0.iterator(), var1);
   }

   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Iterator<K> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      LinkedHashMap var2 = newLinkedHashMap();

      while (var0.hasNext()) {
         Object var3 = var0.next();
         var2.put(var3, var1.apply(var3));
      }

      return IRHCOCCOCCIHRORORCRHOHHRIIOORO.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(var2);
   }

   @CanIgnoreReturnValue
   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      Iterable<V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super V, K> var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0.iterator(), var1);
   }

   @CanIgnoreReturnValue
   public static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      Iterator<V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super V, K> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = IRHCOCCOCCIHRORORCRHOHHRIIOORO.HICCCROOCCCIHCRCOICOOOHRIHCCHO();

      while (var0.hasNext()) {
         Object var3 = var0.next();
         var2.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var1.apply(var3), var3);
      }

      try {
         return var2.RRIIROHRCOOIOIORIRROICHHIRHHOR();
      } catch (IllegalArgumentException var4) {
         throw new IllegalArgumentException(var4.getMessage() + ". To index multiple values under a key, use Multimaps.index.");
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static IRHCOCCOCCIHRORORCRHOHHRIIOORO<String, String> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Properties var0) {
      IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = IRHCOCCOCCIHRORORCRHOHHRIIOORO.HICCCROOCCCIHCRCOICOOOHRIHCCHO();
      Enumeration var2 = var0.propertyNames();

      while (var2.hasMoreElements()) {
         String var3 = (String)var2.nextElement();
         var1.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var3, var0.getProperty(var3));
      }

      return var1.RRIIROHRCOOIOIORIRROICHHIRHHOR();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <K, V> Entry<K, V> immutableEntry(@Nullable K var0, @Nullable V var1) {
      return new IRCOIIRHIROIIRICRIOIRIOCCIHIOH<>((K)var0, (V)var1);
   }

   static <K, V> Set<Entry<K, V>> unmodifiableEntrySet(Set<Entry<K, V>> var0) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.RROHRHCCHOHRRRCIOHHIICIRHRICCC<>(Collections.unmodifiableSet(var0));
   }

   static <K, V> Entry<K, V> unmodifiableEntry(final Entry<? extends K, ? extends V> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V>(
         
      ) {
         @Override
         public K getKey() {
            return (K)var0.getKey();
         }

         @Override
         public V getValue() {
            return (V)var0.getValue();
         }
      };
   }

   static <K, V> HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>> CIHCCCICCIHOORHHIIORCHICRIROCI(final Iterator<Entry<K, V>> var0) {
      return new HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>>() {
         @Override
         public boolean hasNext() {
            return var0.hasNext();
         }

         public Entry<K, V> next() {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableEntry((Entry<? extends K, ? extends V>)var0.next());
         }
      };
   }

   public static <A, B> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<A, B> var0
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var0);
   }

   public static <K, V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> var0
   ) {
      return CCHRIRHIHICCROIHCIROCHHHIIOOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, null);
   }

   public static <K, V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<? extends K, ? extends V> var0
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRORHCOICCROICICCIOHROHOCIROOR<>(var0, null);
   }

   public static <K, V1, V2> Map<K, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Map<K, V1> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super V1, V2> var1
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, OCHHHRRCORHOOIICIROCOCIORICCOH(var1));
   }

   public static <K, V1, V2> SortedMap<K, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      SortedMap<K, V1> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super V1, V2> var1
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, OCHHHRRCORHOOIICIROCOCIORICCOH(var1));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V1, V2> NavigableMap<K, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      NavigableMap<K, V1> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super V1, V2> var1
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, OCHHHRRCORHOOIICIROCOCIORICCOH(var1));
   }

   public static <K, V1, V2> Map<K, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Map<K, V1> var0, RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var1
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.ORIRROORIIOOHHOHRIHCCRRHIORIOI<>(var0, var1);
   }

   public static <K, V1, V2> SortedMap<K, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      SortedMap<K, V1> var0, RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var1
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRHHIICHIHHRROHRRHCORCOHRCHCIO<>(var0, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V1, V2> NavigableMap<K, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      NavigableMap<K, V1> var0, RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var1
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CIICOCHROOOORCCICIOIOHIOCCROHR<>(var0, var1);
   }

   static <K, V1, V2> RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<K, V1, V2> OCHHHRRCORHOOIICIROCOCIORICCOH(
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super V1, V2> var0
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<K, V1, V2>() {
         @Override
         public V2 transformEntry(K var1, V1 var2) {
            return (V2)var0.apply(var2);
         }
      };
   }

   static <K, V1, V2> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<V1, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, V1, V2> var0, final K var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<V1, V2>(
         
      ) {
         @Override
         public V2 apply(@Nullable V1 var1x) {
            return (V2)var0.transformEntry(var1, var1x);
         }
      };
   }

   static <K, V1, V2> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<K, V1>, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var0
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<K, V1>, V2>(
         
      ) {
         public V2 apply(Entry<K, V1> var1) {
            return (V2)var0.transformEntry(var1.getKey(), var1.getValue());
         }
      };
   }

   static <V2, K, V1> Entry<K, V2> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var0, final Entry<K, V1> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V2>(
         
      ) {
         @Override
         public K getKey() {
            return (K)var1.getKey();
         }

         @Override
         public V2 getValue() {
            return (V2)var0.transformEntry(var1.getKey(), var1.getValue());
         }
      };
   }

   static <K, V1, V2> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<K, V1>, Entry<K, V2>> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      final RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var0
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<K, V1>, Entry<K, V2>>(
         
      ) {
         public Entry<K, V2> apply(Entry<K, V1> var1) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
         }
      };
   }

   static <K> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<Entry<K, ?>> CRROROCORRCIRRHIIORHICIRIHICIH(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var0
   ) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, ORCHIHIICROROCOICCOIIOCHHHCOHO()
      );
   }

   static <V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<Entry<?, V>> RORCHCRHRCIRHCHROIRCOCCICRHOIR(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super V> var0
   ) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, OOHIOOHROCCOIHRIIOICORCCRHOHHR()
      );
   }

   public static <K, V> Map<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Map<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var2 = CRROROCORRCIRRHIIORHICIRIHICIH(
         var1
      );
      return (Map<K, V>)(var0 instanceof RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? RHCIRCIHHHIORORHORCHCOIHCRHRHR((RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V>)var0, var2)
         : new RRIOHIIROHIROCIHCICIIHRORCCRRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            var1,
            var2
         ));
   }

   public static <K, V> SortedMap<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      SortedMap<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, CRROROCORRCIRRHIIORHICIRIHICIH(var1));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V> NavigableMap<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      NavigableMap<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, CRROROCORRCIRRHIIORHICIRIHICIH(var1));
   }

   public static <K, V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, CRROROCORRCIRRHIIORHICIRIHICIH(var1));
   }

   public static <K, V> Map<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Map<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super V> var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
   }

   public static <K, V> SortedMap<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      SortedMap<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super V> var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V> NavigableMap<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      NavigableMap<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super V> var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
   }

   public static <K, V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super V> var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
   }

   public static <K, V> Map<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      Map<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return (Map<K, V>)(var0 instanceof RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? RHCIRCIHHHIORORHORCHCOIHCRHRHR((RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V>)var0, var1)
         : new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            var1
         ));
   }

   public static <K, V> SortedMap<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      SortedMap<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return (SortedMap<K, V>)(var0 instanceof RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC
         ? RHCIRCIHHHIORORHORCHCOIHCRHRHR((RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC<K, V>)var0, var1)
         : new RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            var1
         ));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V> NavigableMap<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      NavigableMap<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return (NavigableMap<K, V>)(var0 instanceof RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR
         ? RHCIRCIHHHIORORHORCHCOIHCRHRHR((RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR<K, V>)var0, var1)
         : new RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            var1
         ));
   }

   public static <K, V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V>)(var0 instanceof RRIOHIIROHIROCIHCICIIHRORCCRRC.OCHHHRRCORHOOIICIROCOCIORICCOH
         ? RHCIRCIHHHIORORHORCHCOIHCRHRHR((RRIOHIIROHIROCIHCICIIHRORCCRRC.OCHHHRRCORHOOIICIROCOCIORICCOH<K, V>)var0, var1)
         : new RRIOHIIROHIROCIHCICIIHRORCCRRC.OCHHHRRCORHOOIICIROCOCIORICCOH<>(var0, var1));
   }

   private static <K, V> Map<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH<>(
         var0.HOCOHRHOHCROOCRRCIIHCOROCIOOOH,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0.OOIOOICHHOOCOHIROHRRHCHRCROORI, var1
         )
      );
   }

   private static <K, V> SortedMap<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var2 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0.OOIOOICHHOOCOHIROHRRHCHRCROORI, var1
      );
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC<>(var0.sortedMap(), var2);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static <K, V> NavigableMap<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var2 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0.OOHIIHHOCOIHRIHIHROIHRRHRICHRO, var1
      );
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR<>(var0.ROHOHIHHICHIIOCIROHOOCHIOOOHIO, var2);
   }

   private static <K, V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RRIOHIIROHIROCIHCICIIHRORCCRRC.OCHHHRRCORHOOIICIROCOCIORICCOH<K, V> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var2 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0.OOIOOICHHOOCOHIROHRRHCHRCROORI, var1
      );
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.OCHHHRRCORHOOIICIROCOCIORICCOH<>(var0.HCHOIHORHHOROCHRCCHHRCHROICHCR(), var2);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V> NavigableMap<K, V> unmodifiableNavigableMap(NavigableMap<K, ? extends V> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return (NavigableMap<K, V>)(var0 instanceof RRIOHIIROHIROCIHCICIIHRORCCRRC.IICORCHRCRCHRIRHCRRORIIRORCHCC
         ? var0
         : new RRIOHIIROHIROCIHCICIIHRORCCRRC.IICORCHRCRCHRIRHCRRORIIRORCHCC<>(var0));
   }

   @Nullable
   private static <K, V> Entry<K, V> unmodifiableOrNull(@Nullable Entry<K, ? extends V> var0) {
      return var0 == null ? null : unmodifiableEntry(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K, V> NavigableMap<K, V> synchronizedNavigableMap(NavigableMap<K, V> var0) {
      return CCHRIRHIHICCROIHCIROCHHHIIOOOO.navigableMap(var0);
   }

   static <V> V safeGet(Map<?, V> var0, @Nullable Object var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );

      try {
         return (V)var0.get(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return null;
      }
   }

   static boolean safeContainsKey(Map<?, ?> var0, Object var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );

      try {
         return var0.containsKey(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return false;
      }
   }

   static <V> V safeRemove(Map<?, V> var0, Object var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );

      try {
         return (V)var0.remove(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return null;
      }
   }

   static boolean containsKeyImpl(Map<?, ?> var0, @Nullable Object var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.contains(keyIterator(var0.entrySet().iterator()), var1);
   }

   static boolean containsValueImpl(Map<?, ?> var0, @Nullable Object var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.contains(valueIterator(var0.entrySet().iterator()), var1);
   }

   static <K, V> boolean containsEntryImpl(Collection<Entry<K, V>> var0, Object var1) {
      return !(var1 instanceof Entry) ? false : var0.contains(unmodifiableEntry((Entry<? extends K, ? extends V>)var1));
   }

   static <K, V> boolean removeEntryImpl(Collection<Entry<K, V>> var0, Object var1) {
      return !(var1 instanceof Entry) ? false : var0.remove(unmodifiableEntry((Entry<? extends K, ? extends V>)var1));
   }

   static boolean equalsImpl(Map<?, ?> var0, Object var1) {
      if (var0 == var1) {
         return true;
      } else if (var1 instanceof Map) {
         Map var2 = (Map)var1;
         return var0.entrySet().equals(var2.entrySet());
      } else {
         return false;
      }
   }

   static String toStringImpl(Map<?, ?> var0) {
      StringBuilder var1 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HCCOHCHROCCHIOOHCORCHCOORICRIO.newStringBuilderForCollection(
            var0.size()
         )
         .append('{');
      boolean var2 = true;

      for (Entry var4 : var0.entrySet()) {
         if (!var2) {
            var1.append(", ");
         }

         var2 = false;
         var1.append(var4.getKey()).append('=').append(var4.getValue());
      }

      return var1.append('}').toString();
   }

   static <K, V> void putAllImpl(Map<K, V> var0, Map<? extends K, ? extends V> var1) {
      for (Entry var3 : var1.entrySet()) {
         var0.put(var3.getKey(), var3.getValue());
      }
   }

   @Nullable
   static <K> K keyOrNull(@Nullable Entry<K, ?> var0) {
      return (K)(var0 == null ? null : var0.getKey());
   }

   @Nullable
   static <V> V valueOrNull(@Nullable Entry<?, V> var0) {
      return (V)(var0 == null ? null : var0.getValue());
   }

   static <E> IRHCOCCOCCIHRORORCRHOHHRIIOORO<E, Integer> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(Collection<E> var0) {
      IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = new IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.size());
      int var2 = 0;

      for (Object var4 : var0) {
         var1.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var4, var2++);
      }

      return var1.RRIIROHRCOOIOIORIRROICHHIRHHOR();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K extends Comparable<? super K>, V> NavigableMap<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      NavigableMap<K, V> var0, IROOHRICRICIIIIIRHOHCRRRICHORO<K> var1
   ) {
      if (var0.comparator() != null
         && var0.comparator() != RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI()
         && var1.hasLowerBound()
         && var1.hasUpperBound()) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var0.comparator().compare(var1.lowerEndpoint(), var1.upperEndpoint()) <= 0,
            "map is using a custom comparator which is inconsistent with the natural ordering."
         );
      }

      if (var1.hasLowerBound() && var1.hasUpperBound()) {
         return (NavigableMap<K, V>)var0.subMap(
            var1.lowerEndpoint(),
            var1.RCCRICCIOCIOHORORORHHHIIHRRRHO()
               == com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED,
            var1.upperEndpoint(),
            var1.CORCCIRRICIOIRROIICOCROHROHORR()
               == com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED
         );
      } else if (var1.hasLowerBound()) {
         return (NavigableMap<K, V>)var0.tailMap(
            var1.lowerEndpoint(),
            var1.RCCRICCIOCIOHORORORHHHIIHRRRHO()
               == com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED
         );
      } else {
         return (NavigableMap<K, V>)(var1.hasUpperBound()
            ? var0.headMap(
               var1.upperEndpoint(),
               var1.CORCCIRRICIOIRROIICOCROHROHORR()
                  == com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED
            )
            : com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ));
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   abstract static class CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V> extends OHIIIROCRIRROCICORRCCHHHCCHCIR<K, V> implements NavigableMap<K, V> {
      @Nullable
      private transient Comparator<? super K> comparator;
      @Nullable
      private transient Set<Entry<K, V>> entrySet;
      @Nullable
      private transient NavigableSet<K> navigableKeySet;

      abstract NavigableMap<K, V> forward();

      @Override
      protected final Map<K, V> delegate() {
         return this.forward();
      }

      @Override
      public Comparator<? super K> comparator() {
         Object var1 = this.comparator;
         if (var1 == null) {
            Object var2 = this.forward().comparator();
            if (var2 == null) {
               var2 = RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI();
            }

            var1 = this.comparator = CRORHCOICCROICICCIOHROHOCIROOR((Comparator<? super K>)var2);
         }

         return (Comparator<? super K>)var1;
      }

      private static <T> RIIRCHROICOICIIOHCRRRIRRROCORI<T> CRORHCOICCROICICCIOHROHOCIROOR(Comparator<T> var0) {
         return RIIRCHROICOICIIOHCRRRIRRROCORI.COCRRIIORICRHHIIIIORHRCHRIOCHR(var0).ROORHHOHIRRIOCOIRCORRRICIOROCH();
      }

      @Override
      public K firstKey() {
         return this.forward().lastKey();
      }

      @Override
      public K lastKey() {
         return this.forward().firstKey();
      }

      @Override
      public Entry<K, V> lowerEntry(K var1) {
         return this.forward().higherEntry((K)var1);
      }

      @Override
      public K lowerKey(K var1) {
         return this.forward().higherKey((K)var1);
      }

      @Override
      public Entry<K, V> floorEntry(K var1) {
         return this.forward().ceilingEntry((K)var1);
      }

      @Override
      public K floorKey(K var1) {
         return this.forward().ceilingKey((K)var1);
      }

      @Override
      public Entry<K, V> ceilingEntry(K var1) {
         return this.forward().floorEntry((K)var1);
      }

      @Override
      public K ceilingKey(K var1) {
         return this.forward().floorKey((K)var1);
      }

      @Override
      public Entry<K, V> higherEntry(K var1) {
         return this.forward().lowerEntry((K)var1);
      }

      @Override
      public K higherKey(K var1) {
         return this.forward().lowerKey((K)var1);
      }

      @Override
      public Entry<K, V> firstEntry() {
         return this.forward().lastEntry();
      }

      @Override
      public Entry<K, V> lastEntry() {
         return this.forward().firstEntry();
      }

      @Override
      public Entry<K, V> pollFirstEntry() {
         return this.forward().pollLastEntry();
      }

      @Override
      public Entry<K, V> pollLastEntry() {
         return this.forward().pollFirstEntry();
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         return this.forward();
      }

      @Override
      public Set<Entry<K, V>> entrySet() {
         Set var1 = this.entrySet;
         return var1 == null ? (this.entrySet = this.createEntrySet()) : var1;
      }

      abstract Iterator<Entry<K, V>> entryIterator();

      Set<Entry<K, V>> createEntrySet() {
         class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> {
            @Override
            Map<K, V> map() {
               return CCCRIROROCORHRRIIOCIOHRCROIOHH.this;
            }

            @Override
            public Iterator<Entry<K, V>> iterator() {
               return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.entryIterator();
            }
         }

         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         NavigableSet var1 = this.navigableKeySet;
         return var1 == null ? (this.navigableKeySet = new RRIOHIIROHIROCIHCICIIHRORCCRRC.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<>(this)) : var1;
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return this.forward().navigableKeySet();
      }

      @Override
      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return this.forward().subMap((K)var3, var4, (K)var1, var2).descendingMap();
      }

      @Override
      public SortedMap<K, V> subMap(K var1, K var2) {
         return this.subMap((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return this.forward().tailMap((K)var1, var2).descendingMap();
      }

      @Override
      public SortedMap<K, V> headMap(K var1) {
         return this.headMap((K)var1, false);
      }

      @Override
      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return this.forward().headMap((K)var1, var2).descendingMap();
      }

      @Override
      public SortedMap<K, V> tailMap(K var1) {
         return this.tailMap((K)var1, true);
      }

      @Override
      public Collection<V> values() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<>(this);
      }

      @Override
      public String toString() {
         return this.standardToString();
      }
   }

   static class CIHCCCICCIHOORHHIIORCHICRIROCI<K, V> implements CCIROOOHIHOICOORHICRIORICOICIO<K, V> {
      final Map<K, V> IOIHCCRIROROCRROOCRHICCICCOOCH;
      final Map<K, V> RRIHHHCHHIICOIRRCRHHIHHIROIRIH;
      final Map<K, V> IOCRRRORCOOCRIORRHIOIOORRICIOC;
      final Map<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>> IICIIOICCRORHCOCHCHCCOHCIOIHRC;

      CIHCCCICCIHOORHHIIORCHICRIROCI(
         Map<K, V> var1, Map<K, V> var2, Map<K, V> var3, Map<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>> var4
      ) {
         this.IOIHCCRIROROCRROOCRHICCICCOOCH = RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableMap(var1);
         this.RRIHHHCHHIICOIRRCRHHIHHIROIRIH = RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableMap(var2);
         this.IOCRRRORCOOCRIORRHIOIOORRICIOC = RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableMap(var3);
         this.IICIIOICCRORHCOCHCHCCOHCIOIHRC = RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableMap(var4);
      }

      @Override
      public boolean areEqual() {
         return this.IOIHCCRIROROCRROOCRHICCICCOOCH.isEmpty() && this.RRIHHHCHHIICOIRRCRHHIHHIROIRIH.isEmpty() && this.IICIIOICCRORHCOCHCHCCOHCIOIHRC.isEmpty();
      }

      @Override
      public Map<K, V> entriesOnlyOnLeft() {
         return this.IOIHCCRIROROCRROOCRHICCICCOOCH;
      }

      @Override
      public Map<K, V> entriesOnlyOnRight() {
         return this.RRIHHHCHHIICOIRRCRHHIHHIROIRIH;
      }

      @Override
      public Map<K, V> entriesInCommon() {
         return this.IOCRRRORCOOCRIORRHIOIOORRICIOC;
      }

      @Override
      public Map<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>> entriesDiffering() {
         return this.IICIIOICCRORHCOCHCHCCOHCIOIHRC;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof CCIROOOHIHOICOORHICRIORICOICIO)) {
            return false;
         } else {
            CCIROOOHIHOICOORHICRIORICOICIO var2 = (CCIROOOHIHOICOORHICRIORICOICIO)var1;
            return this.entriesOnlyOnLeft().equals(var2.entriesOnlyOnLeft())
               && this.entriesOnlyOnRight().equals(var2.entriesOnlyOnRight())
               && this.entriesInCommon().equals(var2.entriesInCommon())
               && this.entriesDiffering().equals(var2.entriesDiffering());
         }
      }

      @Override
      public int hashCode() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(
            this.entriesOnlyOnLeft(), this.entriesOnlyOnRight(), this.entriesInCommon(), this.entriesDiffering()
         );
      }

      @Override
      public String toString() {
         if (this.areEqual()) {
            return "equal";
         } else {
            StringBuilder var1 = new StringBuilder("not equal");
            if (!this.IOIHCCRIROROCRROOCRHICCICCOOCH.isEmpty()) {
               var1.append(": only on left=").append(this.IOIHCCRIROROCRROOCRHICCICCOOCH);
            }

            if (!this.RRIHHHCHHIICOIRRCRHHIHHIROIRIH.isEmpty()) {
               var1.append(": only on right=").append(this.RRIHHHCHHIICOIRRCRHHIHHIROIRIH);
            }

            if (!this.IICIIOICCRORHCOCHCHCCOHCIOIHRC.isEmpty()) {
               var1.append(": value differences=").append(this.IICIIOICCRORHCOCHCHCCOHCIOIHRC);
            }

            return var1.toString();
         }
      }
   }

   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<A, B>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<A, B>
      implements Serializable {
      private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<A, B> CHIROIHOIOOCHIHCCOIOIIOHIROIHH;
      private static final long OOOHOIIIRIIHRHCCRCROCOCROHIIRC = 0L;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<A, B> var1
      ) {
         this.CHIROIHOIOOCHIHCCOIOIIOHIROIHH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      protected B doForward(A var1) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.CHIROIHOIOOCHIHCCOIOIIOHIROIHH, (A)var1);
      }

      @Override
      protected A doBackward(B var1) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.CHIROIHOIOOCHIHCCOIOIIOHIROIHH.OCOCCRIOOCOHOIRORIOCIIOHRIIOHO(), (B)var1);
      }

      private static <X, Y> Y RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<X, Y> var0,
         X var1
      ) {
         Object var2 = var0.get(var1);
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 != null, "No non-null mapping present for input: %s", var1
         );
         return (Y)var2;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH) {
            RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
            return this.CHIROIHOIOOCHIHCCOIOIIOHIROIHH.equals(var2.CHIROIHOIOOCHIHCCOIOIIOHIROIHH);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.CHIROIHOIOOCHIHCCOIOIIOHIROIHH.hashCode();
      }

      @Override
      public String toString() {
         return "Maps.asConverter(" + this.CHIROIHOIOOCHIHCCOIOIIOHIROIHH + ")";
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static class CIICOCHROOOORCCICIOIOHIOCCROHR<K, V1, V2>
      extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CRHHIICHIHHRROHRRHCORCOHRCHCIO<K, V1, V2>
      implements NavigableMap<K, V2> {
      CIICOCHROOOORCCICIOIOHIOCCROHR(NavigableMap<K, V1> var1, RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var2) {
         super(var1, var2);
      }

      @Override
      public Entry<K, V2> ceilingEntry(K var1) {
         return this.transformEntry(this.fromMap().ceilingEntry((K)var1));
      }

      @Override
      public K ceilingKey(K var1) {
         return this.fromMap().ceilingKey((K)var1);
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return this.fromMap().descendingKeySet();
      }

      @Override
      public NavigableMap<K, V2> descendingMap() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.fromMap().descendingMap(), this.RICHHCCOCCIHRHCRROIIHIOIOICIRO);
      }

      @Override
      public Entry<K, V2> firstEntry() {
         return this.transformEntry(this.fromMap().firstEntry());
      }

      @Override
      public Entry<K, V2> floorEntry(K var1) {
         return this.transformEntry(this.fromMap().floorEntry((K)var1));
      }

      @Override
      public K floorKey(K var1) {
         return this.fromMap().floorKey((K)var1);
      }

      public NavigableMap<K, V2> headMap(K var1) {
         return this.headMap((K)var1, false);
      }

      @Override
      public NavigableMap<K, V2> headMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.fromMap().headMap((K)var1, var2), this.RICHHCCOCCIHRHCRROIIHIOIOICIRO);
      }

      @Override
      public Entry<K, V2> higherEntry(K var1) {
         return this.transformEntry(this.fromMap().higherEntry((K)var1));
      }

      @Override
      public K higherKey(K var1) {
         return this.fromMap().higherKey((K)var1);
      }

      @Override
      public Entry<K, V2> lastEntry() {
         return this.transformEntry(this.fromMap().lastEntry());
      }

      @Override
      public Entry<K, V2> lowerEntry(K var1) {
         return this.transformEntry(this.fromMap().lowerEntry((K)var1));
      }

      @Override
      public K lowerKey(K var1) {
         return this.fromMap().lowerKey((K)var1);
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return this.fromMap().navigableKeySet();
      }

      @Override
      public Entry<K, V2> pollFirstEntry() {
         return this.transformEntry(this.fromMap().pollFirstEntry());
      }

      @Override
      public Entry<K, V2> pollLastEntry() {
         return this.transformEntry(this.fromMap().pollLastEntry());
      }

      @Override
      public NavigableMap<K, V2> subMap(K var1, boolean var2, K var3, boolean var4) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.fromMap().subMap((K)var1, var2, (K)var3, var4), this.RICHHCCOCCIHRHCRROIIHIOIOICIRO
         );
      }

      public NavigableMap<K, V2> subMap(K var1, K var2) {
         return this.subMap((K)var1, true, (K)var2, false);
      }

      public NavigableMap<K, V2> tailMap(K var1) {
         return this.tailMap((K)var1, true);
      }

      @Override
      public NavigableMap<K, V2> tailMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.fromMap().tailMap((K)var1, var2), this.RICHHCCOCCIHRHCRROIIHIOIOICIRO);
      }

      @Nullable
      private Entry<K, V2> transformEntry(@Nullable Entry<K, V1> var1) {
         return var1 == null ? null : RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RICHHCCOCCIHRHCRROIIHIOIOICIRO, var1);
      }

      protected NavigableMap<K, V1> fromMap() {
         return (NavigableMap<K, V1>)super.fromMap();
      }
   }

   static class CIORRIHHOHCOOOHRIIRORCORIIOIRH<K, V> extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K> {
      @Weak
      final Map<K, V> ICCOCCCCCOCIOICRIOIOICRHIHICRI;

      CIORRIHHOHCOOOHRIIRORCORIIOIRH(Map<K, V> var1) {
         this.ICCOCCCCCOCIOICRIOIOICRHIHICRI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      Map<K, V> map() {
         return this.ICCOCCCCCOCIOICRIOIOICRHIHICRI;
      }

      @Override
      public Iterator<K> iterator() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyIterator(this.map().entrySet().iterator());
      }

      @Override
      public void forEach(Consumer<? super K> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.ICCOCCCCCOCIOICRIOIOICRHIHICRI.forEach((var1x, var2) -> var1.accept(var1x));
      }

      @Override
      public int size() {
         return this.map().size();
      }

      @Override
      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      @Override
      public boolean contains(Object var1) {
         return this.map().containsKey(var1);
      }

      @Override
      public boolean remove(Object var1) {
         if (this.contains(var1)) {
            this.map().remove(var1);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void clear() {
         this.map().clear();
      }
   }

   static class COCRRIIORICRHHIIIIORHRCHRIOCHR<V> implements CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V> {
      @Nullable
      private final V IORCIHICOHIHRIRCCHCHRRHRHHHCHI;
      @Nullable
      private final V ROOICOCHCIOHOCRHCOCRICIICIHRRR;

      static <V> CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(@Nullable V var0, @Nullable V var1) {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.COCRRIIORICRHHIIIIORHRCHRIOCHR<>((V)var0, (V)var1);
      }

      private COCRRIIORICRHHIIIIORHRCHRIOCHR(@Nullable V var1, @Nullable V var2) {
         this.IORCIHICOHIHRIRCCHCHRRHRHHHCHI = (V)var1;
         this.ROOICOCHCIOHOCRHCOCRICIICIHRRR = (V)var2;
      }

      @Override
      public V leftValue() {
         return this.IORCIHICOHIHRIRCCHCHRRHRHHHCHI;
      }

      @Override
      public V rightValue() {
         return this.ROOICOCHCIOHOCRHCOCRICIICIHRRR;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(var1 instanceof CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR)) {
            return false;
         } else {
            CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  this.IORCIHICOHIHRIRCCHCHRRHRHHHCHI, var2.leftValue()
               )
               && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  this.ROOICOCHCIOHOCRHCOCRICIICIHRRR, var2.rightValue()
               );
         }
      }

      @Override
      public int hashCode() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(
            this.IORCIHICOHIHRIRCCHCHRRHRHHHCHI, this.ROOICOCHCIOHOCRHCOCRICIICIHRRR
         );
      }

      @Override
      public String toString() {
         return "(" + this.IORCIHICOHIHRIRCCHCHRRHRHHHCHI + ", " + this.ROOICOCHCIOHOCRHCOCRICIICIHRRR + ")";
      }
   }

   static class CRHHIICHIHHRROHRRHCORCOHRCHCIO<K, V1, V2>
      extends RRIOHIIROHIROCIHCICIIHRORCCRRC.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V1, V2>
      implements SortedMap<K, V2> {
      protected SortedMap<K, V1> fromMap() {
         return (SortedMap<K, V1>)this.RRCOCORICCRHHOHHOOIHOOROIRIIHO;
      }

      CRHHIICHIHHRROHRRHCORCOHRCHCIO(SortedMap<K, V1> var1, RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var2) {
         super(var1, var2);
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.fromMap().comparator();
      }

      @Override
      public K firstKey() {
         return this.fromMap().firstKey();
      }

      @Override
      public SortedMap<K, V2> headMap(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.fromMap().headMap((K)var1), this.RICHHCCOCCIHRHCRROIIHIOIOICIRO);
      }

      @Override
      public K lastKey() {
         return this.fromMap().lastKey();
      }

      @Override
      public SortedMap<K, V2> subMap(K var1, K var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.fromMap().subMap((K)var1, (K)var2), this.RICHHCCOCCIHRHCRROIIHIOIOICIRO);
      }

      @Override
      public SortedMap<K, V2> tailMap(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.fromMap().tailMap((K)var1), this.RICHHCCOCCIHRHCRROIIHIOIOICIRO);
      }
   }

   private static class CRORHCOICCROICICCIOHROHOCIROOR<K, V>
      extends OHIIIROCRIRROCICORRCCHHHCCHCIR<K, V>
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V>,
      Serializable {
      final Map<K, V> IIRHCRIHROOIIOCRRIRHIROIRRROII;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<? extends K, ? extends V> OHOCIIRRHIIOIOHICIOIHRRRIIOICH;
      @RetainedWith
      @Nullable
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> IIOROOROCCIHICIOIHIHHCCCICORRH;
      @Nullable
      transient Set<V> values;
      private static final long HCRCRHHOIRIOORIORHRHICCOHCHROR = 0L;

      CRORHCOICCROICICCIOHROHOCIROOR(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<? extends K, ? extends V> var1,
         @Nullable com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> var2
      ) {
         this.IIRHCRIHROOIIOCRRIRHIROIRRROII = Collections.unmodifiableMap(var1);
         this.OHOCIIRRHIIOIOHICIOIHRRRIIOICH = var1;
         this.IIOROOROCCIHICIOIHIHHCCCICORRH = var2;
      }

      @Override
      protected Map<K, V> delegate() {
         return this.IIRHCRIHROOIIOCRRIRHIROIRRROII;
      }

      @Override
      public V forcePut(K var1, V var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> OCOCCRIOOCOHOIRORIOCIIOHRIIOHO() {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI var1 = this.IIOROOROCCIHICIOIHIHHCCCICORRH;
         return var1 == null
            ? (
               this.IIOROOROCCIHICIOIHIHHCCCICORRH = new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRORHCOICCROICICCIOHROHOCIROOR<>(
                  this.OHOCIIRRHIIOIOHICIOIHRRRIIOICH.OCOCCRIOOCOHOIRORIOCIIOHRIIOHO(), this
               )
            )
            : var1;
      }

      @Override
      public Set<V> values() {
         Set var1 = this.values;
         return var1 == null ? (this.values = Collections.unmodifiableSet(this.OHOCIIRRHIIOIOHICIOIHRRRIIOICH.values())) : var1;
      }
   }

   @FunctionalInterface
   public interface CRRCORCHIOCRROCCCHRORCOORCCRCI<K, V1, V2> {
      V2 transformEntry(@Nullable K var1, @Nullable V1 var2);
   }

   static class CRROROCORRCIRRHIIORHICIRIHICIH<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
      final Set<Entry<K, V>> CCOOHCHIOICORRORCOOROIORIHHCOH;

      CRROROCORRCIRRHIIORHICIRIHICIH(
         Map<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var2
      ) {
         super(var1, var2);
         this.CCOOHCHIOICORRORCOOROIORIHHCOH = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1.entrySet(), this.OOIOOICHHOOCOHIROHRRHCHRCROORI
         );
      }

      @Override
      protected Set<Entry<K, V>> createEntrySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      Set<K> createKeySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      }

      static <K, V> boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Map<K, V> var0,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1,
         Collection<?> var2
      ) {
         Iterator var3 = var0.entrySet().iterator();
         boolean var4 = false;

         while (var3.hasNext()) {
            Entry var5 = (Entry)var3.next();
            if (var1.apply(var5) && var2.contains(var5.getKey())) {
               var3.remove();
               var4 = true;
            }
         }

         return var4;
      }

      static <K, V> boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(
         Map<K, V> var0,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var1,
         Collection<?> var2
      ) {
         Iterator var3 = var0.entrySet().iterator();
         boolean var4 = false;

         while (var3.hasNext()) {
            Entry var5 = (Entry)var3.next();
            if (var1.apply(var5) && !var2.contains(var5.getKey())) {
               var3.remove();
               var4 = true;
            }
         }

         return var4;
      }

      class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<K, V> {
         OROIHROHIRIOOOCCICOOOICHRCOCHI() {
            super(CRROROCORRCIRRHIIORHICIRIHICIH.this);
         }

         @Override
         public boolean remove(Object var1) {
            if (CRROROCORRCIRRHIIORHICIRIHICIH.this.containsKey(var1)) {
               CRROROCORRCIRRHIIORHICIRIHICIH.this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.remove(var1);
               return true;
            } else {
               return false;
            }
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CRROROCORRCIRRHIIORHICIRIHICIH.this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH, CRROROCORRCIRRHIIORHICIRIHICIH.this.OOIOOICHHOOCOHIROHRRHCHRCROORI, var1
            );
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               CRROROCORRCIRRHIIORHICIRIHICIH.this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH, CRROROCORRCIRRHIIORHICIRIHICIH.this.OOIOOICHHOOCOHIROHRRHCHRCROORI, var1
            );
         }

         @Override
         public Object[] toArray() {
            return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(this.iterator()).toArray();
         }

         @Override
         public <T> T[] toArray(T[] var1) {
            return (T[])RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(this.iterator()).toArray(var1);
         }
      }

      private class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ICOHOOOOCRIRIHCIICICIRRCCROIHO<Entry<K, V>> {
         private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         }

         @Override
         protected Set<Entry<K, V>> delegate() {
            return CRROROCORRCIRRHIIORHICIRIHICIH.this.CCOOHCHIOICORRORCOOROIORIHHCOH;
         }

         @Override
         public Iterator<Entry<K, V>> iterator() {
            return new IIHRORROCCCIOOHICIHRRROIIIOIOC<Entry<K, V>, Entry<K, V>>(CRROROCORRCIRRHIIORHICIRIHICIH.this.CCOOHCHIOICORRORCOOROIORIHHCOH.iterator()) {
               Entry<K, V> transform(final Entry<K, V> var1) {
                  return new CICIRIHIHICHRCICCCHORCIHCORROO<K, V>() {
                     @Override
                     protected Entry<K, V> delegate() {
                        return var1;
                     }

                     @Override
                     public V setValue(V var1x) {
                        com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
                           CRROROCORRCIRRHIIORHICIRIHICIH.this.apply(this.getKey(), (V)var1x)
                        );
                        return (V)super.setValue(var1x);
                     }
                  };
               }
            };
         }
      }
   }

   static class HCCOHCHROCCHIOOHCORCHCOORICRIO<K, V> extends AbstractCollection<V> {
      @Weak
      final Map<K, V> HHORCHORIRIOORORCCHRCROIIHROHC;

      HCCOHCHROCCHIOOHCORCHCOORICRIO(Map<K, V> var1) {
         this.HHORCHORIRIOORORCCHRCROIIHROHC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      final Map<K, V> CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR() {
         return this.HHORCHORIRIOORORCCHRCROIIHROHC;
      }

      @Override
      public Iterator<V> iterator() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.valueIterator(this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().entrySet().iterator());
      }

      @Override
      public void forEach(Consumer<? super V> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.HHORCHORIRIOORORCCHRCROIIHROHC.forEach((var1x, var2) -> var1.accept(var2));
      }

      @Override
      public boolean remove(Object var1) {
         try {
            return super.remove(var1);
         } catch (UnsupportedOperationException var5) {
            for (Entry var4 : this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().entrySet()) {
               if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  var1, var4.getValue()
               )) {
                  this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().remove(var4.getKey());
                  return true;
               }
            }

            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         try {
            return super.removeAll(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            );
         } catch (UnsupportedOperationException var6) {
            HashSet var3 = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.newHashSet();

            for (Entry var5 : this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().entrySet()) {
               if (var1.contains(var5.getValue())) {
                  var3.add(var5.getKey());
               }
            }

            return this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().keySet().removeAll(var3);
         }
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         try {
            return super.retainAll(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            );
         } catch (UnsupportedOperationException var6) {
            HashSet var3 = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.newHashSet();

            for (Entry var5 : this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().entrySet()) {
               if (var1.contains(var5.getValue())) {
                  var3.add(var5.getKey());
               }
            }

            return this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().keySet().retainAll(var3);
         }
      }

      @Override
      public int size() {
         return this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().size();
      }

      @Override
      public boolean isEmpty() {
         return this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().isEmpty();
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         return this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().containsValue(var1);
      }

      @Override
      public void clear() {
         this.CRIOIHIRIHRCHOIRCIOOCOCCOHRIHR().clear();
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static class HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH<K, V> implements NavigableSet<K> {
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(NavigableMap<K, V> var1) {
         super(var1);
      }

      NavigableMap<K, V> map() {
         return (NavigableMap<K, V>)this.ICCOCCCCCOCIOICRIOIOICRHIHICRI;
      }

      @Override
      public K lower(K var1) {
         return this.map().lowerKey((K)var1);
      }

      @Override
      public K floor(K var1) {
         return this.map().floorKey((K)var1);
      }

      @Override
      public K ceiling(K var1) {
         return this.map().ceilingKey((K)var1);
      }

      @Override
      public K higher(K var1) {
         return this.map().higherKey((K)var1);
      }

      @Override
      public K pollFirst() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.map().pollFirstEntry());
      }

      @Override
      public K pollLast() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.map().pollLastEntry());
      }

      @Override
      public NavigableSet<K> descendingSet() {
         return this.map().descendingKeySet();
      }

      @Override
      public Iterator<K> descendingIterator() {
         return this.descendingSet().iterator();
      }

      @Override
      public NavigableSet<K> subSet(K var1, boolean var2, K var3, boolean var4) {
         return this.map().subMap((K)var1, var2, (K)var3, var4).navigableKeySet();
      }

      @Override
      public SortedSet<K> subSet(K var1, K var2) {
         return this.subSet((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableSet<K> headSet(K var1, boolean var2) {
         return this.map().headMap((K)var1, var2).navigableKeySet();
      }

      @Override
      public SortedSet<K> headSet(K var1) {
         return this.headSet((K)var1, false);
      }

      @Override
      public NavigableSet<K> tailSet(K var1, boolean var2) {
         return this.map().tailMap((K)var1, var2).navigableKeySet();
      }

      @Override
      public SortedSet<K> tailSet(K var1) {
         return this.tailSet((K)var1, true);
      }
   }

   static class HORHHICRICRIRORRRICCCOOHOHHIHI<K, V> extends IOIRHRCORCORHCHIIIOOCHIRICCCRC<Entry<K, V>> {
      private final Collection<Entry<K, V>> HRIRIHCIORORCIROOOCIOROHIRHRCR;

      HORHHICRICRIRORRRICCCOOHOHHIHI(Collection<Entry<K, V>> var1) {
         this.HRIRIHCIORORCIROOOCIOROHIRHRCR = var1;
      }

      @Override
      protected Collection<Entry<K, V>> delegate() {
         return this.HRIRIHCIORORCIROOOCIOROHIRHRCR;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHCCCICCIHOORHHIIORCHICRIROCI(this.HRIRIHCIORORCIROOOCIOROHIRHRCR.iterator());
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray(var1);
      }
   }

   static class HRHRHOIHHCROROIOIRHOCRRIROCIRH<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<K, V> implements SortedSet<K> {
      HRHRHOIHHCROROIOIRHOCRRIROCIRH(SortedMap<K, V> var1) {
         super(var1);
      }

      SortedMap<K, V> map() {
         return (SortedMap<K, V>)super.map();
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.map().comparator();
      }

      @Override
      public SortedSet<K> subSet(K var1, K var2) {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH<>(this.map().subMap((K)var1, (K)var2));
      }

      @Override
      public SortedSet<K> headSet(K var1) {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH<>(this.map().headMap((K)var1));
      }

      @Override
      public SortedSet<K> tailSet(K var1) {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH<>(this.map().tailMap((K)var1));
      }

      @Override
      public K first() {
         return this.map().firstKey();
      }

      @Override
      public K last() {
         return this.map().lastKey();
      }
   }

   private static class IHCOHCICCORIIRCIRIORIICICHOIRC<K, V>
      extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH<K, V>
      implements SortedMap<K, V> {
      IHCOHCICCORIIRCIRIORIICICHOIRC(
         SortedMap<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var2
      ) {
         super(var1, var2);
      }

      SortedMap<K, V> sortedMap() {
         return (SortedMap<K, V>)this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH;
      }

      public SortedSet<K> keySet() {
         return (SortedSet<K>)super.keySet();
      }

      SortedSet<K> createKeySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.sortedMap().comparator();
      }

      @Override
      public K firstKey() {
         return this.keySet().iterator().next();
      }

      @Override
      public K lastKey() {
         SortedMap var1 = this.sortedMap();

         while (true) {
            Object var2 = var1.lastKey();
            if (this.apply(var2, this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.get(var2))) {
               return (K)var2;
            }

            var1 = this.sortedMap().headMap((K)var2);
         }
      }

      @Override
      public SortedMap<K, V> headMap(K var1) {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC<>(this.sortedMap().headMap((K)var1), this.OOIOOICHHOOCOHIROHRRHCHRCROORI);
      }

      @Override
      public SortedMap<K, V> subMap(K var1, K var2) {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC<>(
            this.sortedMap().subMap((K)var1, (K)var2), this.OOIOOICHHOOCOHIROHRRHCHRCROORI
         );
      }

      @Override
      public SortedMap<K, V> tailMap(K var1) {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IHCOHCICCORIIRCIRIORIICICHOIRC<>(this.sortedMap().tailMap((K)var1), this.OOIOOICHHOOCOHIROHRRHCHRCROORI);
      }

      class RHCIRCIHHHIORORHORCHCOIHCRHRHR
         extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH<K, V>.OROIHROHIRIOOOCCICOOOICHRCOCHI
         implements SortedSet<K> {
         @Override
         public Comparator<? super K> comparator() {
            return IHCOHCICCORIIRCIRIORIICICHOIRC.this.sortedMap().comparator();
         }

         @Override
         public SortedSet<K> subSet(K var1, K var2) {
            return (SortedSet<K>)IHCOHCICCORIIRCIRIORIICICHOIRC.this.subMap((K)var1, (K)var2).keySet();
         }

         @Override
         public SortedSet<K> headSet(K var1) {
            return (SortedSet<K>)IHCOHCICCORIIRCIRIORIICICHOIRC.this.headMap((K)var1).keySet();
         }

         @Override
         public SortedSet<K> tailSet(K var1) {
            return (SortedSet<K>)IHCOHCICCORIIRCIRIORIICICHOIRC.this.tailMap((K)var1).keySet();
         }

         @Override
         public K first() {
            return IHCOHCICCORIIRCIRIORIICICHOIRC.this.firstKey();
         }

         @Override
         public K last() {
            return IHCOHCICCORIIRCIRIORIICICHOIRC.this.lastKey();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static class IICORCHRCRCHRIRHCRRORIIRORCHCC<K, V> extends COHRCOHIIRHHOHOOICIHHHRIRRCHCI<K, V> implements Serializable, NavigableMap<K, V> {
      private final NavigableMap<K, ? extends V> HHORHRHHCIOCOIOICRRHOIOCCHRROR;
      @Nullable
      private transient RRIOHIIROHIROCIHCICIIHRORCCRRC.IICORCHRCRCHRIRHCRRORIIRORCHCC<K, V> CHOICCOOIHHCHRCIRRROIOHOIRIRHR;

      IICORCHRCRCHRIRHCRRORIIRORCHCC(NavigableMap<K, ? extends V> var1) {
         this.HHORHRHHCIOCOIOICRRHOIOCCHRROR = var1;
      }

      IICORCHRCRCHRIRHCRRORIIRORCHCC(NavigableMap<K, ? extends V> var1, RRIOHIIROHIROCIHCICIIHRORCCRRC.IICORCHRCRCHRIRHCRRORIIRORCHCC<K, V> var2) {
         this.HHORHRHHCIOCOIOICRRHOIOCCHRROR = var1;
         this.CHOICCOOIHHCHRCIRRROIOHOIRIRHR = var2;
      }

      @Override
      protected SortedMap<K, V> delegate() {
         return Collections.unmodifiableSortedMap(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR);
      }

      @Override
      public Entry<K, V> lowerEntry(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableOrNull(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.lowerEntry((K)var1));
      }

      @Override
      public K lowerKey(K var1) {
         return this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.lowerKey((K)var1);
      }

      @Override
      public Entry<K, V> floorEntry(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableOrNull(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.floorEntry((K)var1));
      }

      @Override
      public K floorKey(K var1) {
         return this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.floorKey((K)var1);
      }

      @Override
      public Entry<K, V> ceilingEntry(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableOrNull(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.ceilingEntry((K)var1));
      }

      @Override
      public K ceilingKey(K var1) {
         return this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.ceilingKey((K)var1);
      }

      @Override
      public Entry<K, V> higherEntry(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableOrNull(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.higherEntry((K)var1));
      }

      @Override
      public K higherKey(K var1) {
         return this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.higherKey((K)var1);
      }

      @Override
      public Entry<K, V> firstEntry() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableOrNull(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.firstEntry());
      }

      @Override
      public Entry<K, V> lastEntry() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableOrNull(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.lastEntry());
      }

      @Override
      public final Entry<K, V> pollFirstEntry() {
         throw new UnsupportedOperationException();
      }

      @Override
      public final Entry<K, V> pollLastEntry() {
         throw new UnsupportedOperationException();
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         RRIOHIIROHIROCIHCICIIHRORCCRRC.IICORCHRCRCHRIRHCRRORIIRORCHCC var1 = this.CHOICCOOIHHCHRCIRRROIOHOIRIRHR;
         return var1 == null
            ? (
               this.CHOICCOOIHHCHRCIRRROIOHOIRIRHR = new RRIOHIIROHIROCIHCICIIHRORCCRRC.IICORCHRCRCHRIRHCRRORIIRORCHCC<>(
                  this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.descendingMap(), this
               )
            )
            : var1;
      }

      @Override
      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.unmodifiableNavigableSet(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.navigableKeySet());
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.unmodifiableNavigableSet(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.descendingKeySet());
      }

      @Override
      public SortedMap<K, V> subMap(K var1, K var2) {
         return this.subMap((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableNavigableMap(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.subMap((K)var1, var2, (K)var3, var4));
      }

      @Override
      public SortedMap<K, V> headMap(K var1) {
         return this.headMap((K)var1, false);
      }

      @Override
      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableNavigableMap(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.headMap((K)var1, var2));
      }

      @Override
      public SortedMap<K, V> tailMap(K var1) {
         return this.tailMap((K)var1, true);
      }

      @Override
      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.unmodifiableNavigableMap(this.HHORHRHHCIOCOIOICRRHOIOCCHRROR.tailMap((K)var1, var2));
      }
   }

   static class IIRRCOIICHHCIOHHOOIOHIHIHHCHCR<K, V>
      extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHCCCICCIHOORHHIIORCHICRIROCI<K, V>
      implements IHHRCHCHIHOHRCHICRICRRIHHICOII<K, V> {
      IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(
         SortedMap<K, V> var1, SortedMap<K, V> var2, SortedMap<K, V> var3, SortedMap<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>> var4
      ) {
         super(var1, var2, var3, var4);
      }

      @Override
      public SortedMap<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>> entriesDiffering() {
         return (SortedMap<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>>)super.entriesDiffering();
      }

      @Override
      public SortedMap<K, V> entriesInCommon() {
         return (SortedMap<K, V>)super.entriesInCommon();
      }

      @Override
      public SortedMap<K, V> entriesOnlyOnLeft() {
         return (SortedMap<K, V>)super.entriesOnlyOnLeft();
      }

      @Override
      public SortedMap<K, V> entriesOnlyOnRight() {
         return (SortedMap<K, V>)super.entriesOnlyOnRight();
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   abstract static class IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V> extends AbstractMap<K, V> {
      @Nullable
      private transient Set<Entry<K, V>> entrySet;
      @Nullable
      private transient Set<K> keySet;
      @Nullable
      private transient Collection<V> values;

      abstract Set<Entry<K, V>> createEntrySet();

      @Override
      public Set<Entry<K, V>> entrySet() {
         Set var1 = this.entrySet;
         return var1 == null ? (this.entrySet = this.createEntrySet()) : var1;
      }

      @Override
      public Set<K> keySet() {
         Set var1 = this.keySet;
         return var1 == null ? (this.keySet = this.createKeySet()) : var1;
      }

      Set<K> createKeySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<>(this);
      }

      @Override
      public Collection<V> values() {
         Collection var1 = this.values;
         return var1 == null ? (this.values = this.createValues()) : var1;
      }

      Collection<V> createValues() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<>(this);
      }
   }

   private static class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> OHIRCRICHRCIHCHCCRRIRRIIIRRHII;

      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
         Map<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var2,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var3
      ) {
         super(var1, var3);
         this.OHIRCRICHRCIHCHCCRRIRRIIIRRHII = var2;
      }

      @Override
      protected Set<Entry<K, V>> createEntrySet() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.entrySet(), this.OOIOOICHHOOCOHIROHRRHCHRCROORI
         );
      }

      @Override
      Set<K> createKeySet() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.keySet(), this.OHIRCRICHRCIHCHCCRRIRRIIIRRHII);
      }

      @Override
      public boolean containsKey(Object var1) {
         return this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.containsKey(var1) && this.OHIRCRICHRCIHCHCCRRIRRIIIRRHII.apply((K)var1);
      }
   }

   private static final class IROORICIORORHHCIRCHOCRHIOOCHHR<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<K, V> {
      final Map<K, V> CIOOCCCHOIOIOHIOOOICORRIIIOORR;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> IROHCCICIHHOCIHIOOIRHOHRRHOHCC;

      IROORICIORORHHCIRCHOCRHIOOCHHR(
         Map<K, V> var1,
         Map<K, V> var2,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var3
      ) {
         super(var1);
         this.CIOOCCCHOIOIOHIOOOICORRIIIOORR = var2;
         this.IROHCCICIHHOCIHIOOIRHOHRRHOHCC = var3;
      }

      @Override
      public boolean remove(Object var1) {
         Iterator var2 = this.CIOOCCCHOIOIOHIOOOICORRIIIOORR.entrySet().iterator();

         while (var2.hasNext()) {
            Entry var3 = (Entry)var2.next();
            if (this.IROHCCICIHHOCIHIOOIRHOHRRHOHCC.apply(var3)
               && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  var3.getValue(), var1
               )) {
               var2.remove();
               return true;
            }
         }

         return false;
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         Iterator var2 = this.CIOOCCCHOIOIOHIOOOICORRIIIOORR.entrySet().iterator();
         boolean var3 = false;

         while (var2.hasNext()) {
            Entry var4 = (Entry)var2.next();
            if (this.IROHCCICIHHOCIHIOOIRHOHRRHOHCC.apply(var4) && var1.contains(var4.getValue())) {
               var2.remove();
               var3 = true;
            }
         }

         return var3;
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         Iterator var2 = this.CIOOCCCHOIOIOHIOOOICORRIIIOORR.entrySet().iterator();
         boolean var3 = false;

         while (var2.hasNext()) {
            Entry var4 = (Entry)var2.next();
            if (this.IROHCCICIHHOCIHIOOIRHOHRRHOHCC.apply(var4) && !var1.contains(var4.getValue())) {
               var2.remove();
               var3 = true;
            }
         }

         return var3;
      }

      @Override
      public Object[] toArray() {
         return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(this.iterator()).toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(this.iterator()).toArray(var1);
      }
   }

   static final class OCHHHRRCORHOOIICIROCOCIORICCOH<K, V>
      extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH<K, V>
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> {
      @RetainedWith
      private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> CRRHRIRCHIIOIIIOIIHOCRCCIHRHHH;

      private static <K, V> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<Entry<V, K>> IHCOHCICCORIIRCIRIORIICICHOIRC(
         final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var0
      ) {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<Entry<V, K>>(
            
         ) {
            public boolean apply(Entry<V, K> var1) {
               return var0.apply(RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(var1.getValue(), var1.getKey()));
            }
         };
      }

      OCHHHRRCORHOOIICIROCOCIORICCOH(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var2
      ) {
         super(var1, var2);
         this.CRRHRIRCHIIOIIIOIIHOCRCCIHRHHH = new RRIOHIIROHIROCIHCICIIHRORCCRRC.OCHHHRRCORHOOIICIROCOCIORICCOH<>(
            var1.OCOCCRIOOCOHOIRORIOCIIOHRIIOHO(), IHCOHCICCORIIRCIRIORIICICHOIRC(var2), this
         );
      }

      private OCHHHRRCORHOOIICIROCOCIORICCOH(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var2,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> var3
      ) {
         super(var1, var2);
         this.CRRHRIRCHIIOIIIOIIHOCRCCIHRHHH = var3;
      }

      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> HCHOIHORHHOROCHRCCHHRCHROICHCR() {
         return (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V>)this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH;
      }

      @Override
      public V forcePut(@Nullable K var1, @Nullable V var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.apply(var1, (V)var2)
         );
         return this.HCHOIHORHHOROCHRCCHHRCHROICHCR().forcePut((K)var1, (V)var2);
      }

      @Override
      public void replaceAll(BiFunction<? super K, ? super V, ? extends V> var1) {
         this.HCHOIHORHHOROCHRCCHHRCHROICHCR().replaceAll((var2, var3) -> // $VF: Couldn't be decompiled);
      }

      @Override
      public com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> OCOCCRIOOCOHOIRORIOCIIOHRIIOHO() {
         return this.CRRHRIRCHIIOIIIOIIHOCRCCIHRHHH;
      }

      @Override
      public Set<V> values() {
         return this.CRRHRIRCHIIOIIIOIIHOCRCCIHRHHH.keySet();
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final class OHOICORIHCIHIRCCHHCIRHIIICOOIH<K, V>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH<K, V> {
      private final NavigableSet<K> IIIIICIRCRCCRRHROCOCCRRHOHRCHI;
      private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> CCICCOCHCIICOOIHCOHIOHCOOIOIRH;

      OHOICORIHCIHIRCCHHCIRHIIICOOIH(
         NavigableSet<K> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var2
      ) {
         this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.subSet((K)var1, var2, (K)var3, var4), this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH
         );
      }

      @Override
      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.headSet((K)var1, var2), this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH
         );
      }

      @Override
      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.tailSet((K)var1, var2), this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH
         );
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.comparator();
      }

      @Nullable
      @Override
      public V get(@Nullable Object var1) {
         return this.getOrDefault(var1, null);
      }

      @Nullable
      @Override
      public V getOrDefault(@Nullable Object var1, @Nullable V var2) {
         return (V)(com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(
               this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI, var1
            )
            ? this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH.apply((K)var1)
            : var2);
      }

      @Override
      public void clear() {
         this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.clear();
      }

      @Override
      Iterator<Entry<K, V>> entryIterator() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI, this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH);
      }

      @Override
      Spliterator<Entry<K, V>> entrySpliterator() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.COCRRIIORICRHHIIIIORHRCHRIOCHR.map(
            this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.spliterator(),
            var1 -> RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var1, this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH.apply(var1))
         );
      }

      @Override
      public void forEach(BiConsumer<? super K, ? super V> var1) {
         this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.forEach(var2 -> var1.accept(var2, this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH.apply(var2)));
      }

      @Override
      Iterator<Entry<K, V>> descendingEntryIterator() {
         return this.descendingMap().entrySet().iterator();
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlyNavigableSet(this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI);
      }

      @Override
      public int size() {
         return this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.size();
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.IIIIICIRCRCCRRHROCOCCRRHOHRCHI.descendingSet(), this.CCICCOCHCIICOOIHCOHIOHCOOIOIRH
         );
      }
   }

   abstract static class OOIOHIROHHHOCIRHHIIIRROOOCHOCR<K, V> extends AbstractMap<K, V> {
      @Override
      public abstract int size();

      abstract Iterator<Entry<K, V>> entryIterator();

      Spliterator<Entry<K, V>> entrySpliterator() {
         return Spliterators.spliterator(this.entryIterator(), (long)this.size(), 65);
      }

      @Override
      public Set<Entry<K, V>> entrySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V>() {
            @Override
            Map<K, V> map() {
               return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.this;
            }

            @Override
            public Iterator<Entry<K, V>> iterator() {
               return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.this.entryIterator();
            }

            @Override
            public Spliterator<Entry<K, V>> spliterator() {
               return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.this.entrySpliterator();
            }

            @Override
            public void forEach(Consumer<? super Entry<K, V>> var1) {
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR.this.forEachEntry(var1);
            }
         };
      }

      void forEachEntry(Consumer<? super Entry<K, V>> var1) {
         this.entryIterator().forEachRemaining(var1);
      }

      @Override
      public void clear() {
         CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(this.entryIterator());
      }
   }

   private static class ORHIICHHOORORCHROCCICIIICCRHHI<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V> {
      private final Set<K> HHIOCRIOHHICCRORCHIIOCHROCICHC;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> CCCIHHRHIOCIICCHRHOORHCOCCIRHI;

      Set<K> backingSet() {
         return this.HHIOCRIOHHICCRORCHIIOCHROCICHC;
      }

      ORHIICHHOORORCHROCCICIIICCRHHI(
         Set<K> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var2
      ) {
         this.HHIOCRIOHHICCRORCHIIOCHROCICHC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public Set<K> createKeySet() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySet(this.backingSet());
      }

      @Override
      Collection<V> createValues() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.HHIOCRIOHHICCRORCHIIOCHROCICHC, this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI
         );
      }

      @Override
      public int size() {
         return this.backingSet().size();
      }

      @Override
      public boolean containsKey(@Nullable Object var1) {
         return this.backingSet().contains(var1);
      }

      @Override
      public V get(@Nullable Object var1) {
         return this.getOrDefault(var1, null);
      }

      @Override
      public V getOrDefault(@Nullable Object var1, @Nullable V var2) {
         return (V)(com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(
               this.backingSet(), var1
            )
            ? this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI.apply((K)var1)
            : var2);
      }

      @Override
      public V remove(@Nullable Object var1) {
         return this.backingSet().remove(var1) ? this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI.apply((K)var1) : null;
      }

      @Override
      public void clear() {
         this.backingSet().clear();
      }

      @Override
      protected Set<Entry<K, V>> createEntrySet() {
         class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> {
            @Override
            Map<K, V> map() {
               return ORHIICHHOORORCHROCCICIIICCRHHI.this;
            }

            @Override
            public Iterator<Entry<K, V>> iterator() {
               return RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  ORHIICHHOORORCHROCCICIIICCRHHI.this.backingSet(), ORHIICHHOORORCHROCCICIIICCRHHI.this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI
               );
            }
         }

         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      public void forEach(BiConsumer<? super K, ? super V> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.backingSet().forEach(var2 -> var1.accept(var2, this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI.apply(var2)));
      }
   }

   static class ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V1, V2> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.OOIOHIROHHHOCIRHHIIIRROOOCHOCR<K, V2> {
      final Map<K, V1> RRCOCORICCRHHOHHOOIHOOROIRIIHO;
      final RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> RICHHCCOCCIHRHCRROIIHIOIOICIRO;

      ORIRROORIIOOHHOHRIHCCRRHIORIOI(Map<K, V1> var1, RRIOHIIROHIROCIHCICIIHRORCCRRC.CRRCORCHIOCRROCCCHRORCOORCCRCI<? super K, ? super V1, V2> var2) {
         this.RRCOCORICCRHHOHHOOIHOOROIRIIHO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.RICHHCCOCCIHRHCRROIIHIOIOICIRO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public int size() {
         return this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.size();
      }

      @Override
      public boolean containsKey(Object var1) {
         return this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.containsKey(var1);
      }

      @Nullable
      @Override
      public V2 get(@Nullable Object var1) {
         return this.getOrDefault(var1, null);
      }

      @Nullable
      @Override
      public V2 getOrDefault(@Nullable Object var1, @Nullable V2 var2) {
         Object var3 = this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.get(var1);
         return (V2)(var3 == null && !this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.containsKey(var1)
            ? var2
            : this.RICHHCCOCCIHRHCRROIIHIOIOICIRO.transformEntry((K)var1, (V1)var3));
      }

      @Override
      public V2 remove(Object var1) {
         return this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.containsKey(var1)
            ? this.RICHHCCOCCIHRHCRROIIHIOIOICIRO.transformEntry((K)var1, this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.remove(var1))
            : null;
      }

      @Override
      public void clear() {
         this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.clear();
      }

      @Override
      public Set<K> keySet() {
         return this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.keySet();
      }

      @Override
      Iterator<Entry<K, V2>> entryIterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.entrySet().iterator(),
            RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.RICHHCCOCCIHRHCRROIIHIOIOICIRO)
         );
      }

      @Override
      Spliterator<Entry<K, V2>> entrySpliterator() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.COCRRIIORICRHHIIIIORHRCHRIOCHR.map(
            this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.entrySet().spliterator(),
            RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.RICHHCCOCCIHRHCRROIIHIOIOICIRO)
         );
      }

      @Override
      public void forEach(BiConsumer<? super K, ? super V2> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.RRCOCORICCRHHOHHOOIHOOROIRIIHO.forEach((var2, var3) -> var1.accept(var2, this.RICHHCCOCCIHRHCRROIIHIOIOICIRO.transformEntry(var2, var3)));
      }

      @Override
      public Collection<V2> values() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<>(this);
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI<K extends Enum<K>, V> {
      private final BinaryOperator<V> CICOIHOIRHOIRCHOCOIHCIOCOHCHRC;
      private EnumMap<K, V> map = null;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(BinaryOperator<V> var1) {
         this.CICOIHOIRHOIRCHOCOIHCIOCOHCHRC = var1;
      }

      void put(K var1, V var2) {
         if (this.map == null) {
            this.map = new EnumMap<>(var1.getDeclaringClass());
         }

         this.map.merge((K)var1, (V)var2, this.CICOIHOIRHOIRCHOCOIHCIOCOHCHRC);
      }

      RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> var1
      ) {
         if (this.map == null) {
            return var1;
         } else if (var1.map == null) {
            return this;
         } else {
            var1.map.forEach(this::put);
            return this;
         }
      }

      IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> RRORHCCOOCHRORCOCOCICOOCOICOOH() {
         return this.map == null
            ? IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR()
            : OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.ORHIICHHOORORCHROCCICIIICCRHHI(this.map);
      }
   }

   private static class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH<K, V>
      extends RRIOHIIROHIROCIHCICIIHRORCCRRC.ORHIICHHOORORCHROCCICIIICCRHHI<K, V>
      implements SortedMap<K, V> {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(
         SortedSet<K> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super K, V> var2
      ) {
         super(var1, var2);
      }

      SortedSet<K> backingSet() {
         return (SortedSet<K>)super.backingSet();
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.backingSet().comparator();
      }

      @Override
      public Set<K> keySet() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.removeOnlySortedSet(this.backingSet());
      }

      @Override
      public SortedMap<K, V> subMap(K var1, K var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.backingSet().subSet((K)var1, (K)var2), this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI);
      }

      @Override
      public SortedMap<K, V> headMap(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.backingSet().headSet((K)var1), this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI);
      }

      @Override
      public SortedMap<K, V> tailMap(K var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.backingSet().tailSet((K)var1), this.CCCIHHRHIOCIICCHRHOORHCOCCIRHI);
      }

      @Override
      public K firstKey() {
         return this.backingSet().first();
      }

      @Override
      public K lastKey() {
         return this.backingSet().last();
      }
   }

   private static enum RCOORCCHCORROOCRICIICHHOIOROOI
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<?, ?>, Object> {
      KEY {
         @Nullable
         public Object apply(Entry<?, ?> var1) {
            return var1.getKey();
         }
      },
      VALUE {
         @Nullable
         public Object apply(Entry<?, ?> var1) {
            return var1.getValue();
         }
      };

      private RCOORCCHCORROOCRICIICHHOIOROOI() {
      }
   }

   private abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V> {
      final Map<K, V> HOCOHRHOHCROOCRRCIIHCOROCIOOOH;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> OOIOOICHHOOCOHIROHRRHCHRCROORI;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Map<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var2
      ) {
         this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH = var1;
         this.OOIOOICHHOOCOHIROHRRHCHRCROORI = var2;
      }

      boolean apply(@Nullable Object var1, @Nullable V var2) {
         return this.OOIOOICHHOOCOHIROHRRHCHRCROORI.apply(RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var1, (V)var2));
      }

      @Override
      public V put(K var1, V var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.apply(var1, (V)var2)
         );
         return this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.put((K)var1, (V)var2);
      }

      @Override
      public void putAll(Map<? extends K, ? extends V> var1) {
         for (Entry var3 : var1.entrySet()) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               this.apply(var3.getKey(), (V)var3.getValue())
            );
         }

         this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.putAll(var1);
      }

      @Override
      public boolean containsKey(Object var1) {
         return this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.containsKey(var1) && this.apply(var1, this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.get(var1));
      }

      @Override
      public V get(Object var1) {
         Object var2 = this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.get(var1);
         return (V)(var2 != null && this.apply(var1, (V)var2) ? var2 : null);
      }

      @Override
      public boolean isEmpty() {
         return this.entrySet().isEmpty();
      }

      @Override
      public V remove(Object var1) {
         return this.containsKey(var1) ? this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH.remove(var1) : null;
      }

      @Override
      Collection<V> createValues() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IROORICIORORHHCIRCHOCRHIOOCHHR<>(
            this, this.HOCOHRHOHCROOCRRCIIHCOROCIOOOH, this.OOIOOICHHOOCOHIROHRRHCHRCROORI
         );
      }
   }

   abstract static class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<Entry<K, V>> {
      abstract Map<K, V> map();

      @Override
      public int size() {
         return this.map().size();
      }

      @Override
      public void clear() {
         this.map().clear();
      }

      @Override
      public boolean contains(Object var1) {
         if (!(var1 instanceof Entry)) {
            return false;
         } else {
            Entry var2 = (Entry)var1;
            Object var3 = var2.getKey();
            Object var4 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.map(), var3);
            return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  var4, var2.getValue()
               )
               && (var4 != null || this.map().containsKey(var3));
         }
      }

      @Override
      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      @Override
      public boolean remove(Object var1) {
         if (this.contains(var1)) {
            Entry var2 = (Entry)var1;
            return this.map().keySet().remove(var2.getKey());
         } else {
            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         try {
            return super.removeAll(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            );
         } catch (UnsupportedOperationException var3) {
            return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.removeAllImpl(this, var1.iterator());
         }
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         try {
            return super.retainAll(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            );
         } catch (UnsupportedOperationException var7) {
            HashSet var3 = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.newHashSetWithExpectedSize(var1.size());

            for (Object var5 : var1) {
               if (this.contains(var5)) {
                  Entry var6 = (Entry)var5;
                  var3.add(var6.getKey());
               }
            }

            return this.map().keySet().retainAll(var3);
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static class RORCHCRHRCIRHCHROIRCOCCICRHOIR<K, V>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH<K, V> {
      private final NavigableMap<K, V> ROHOHIHHICHIIOCIROHOOCHIOOOHIO;
      private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> OOHIIHHOCOIHRIHIHROIHRRHRICHRO;
      private final Map<K, V> CIOOOCHIOHIIIICIOCHRIORRROCOCC;

      RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         NavigableMap<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var2
      ) {
         this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO = var2;
         this.CIOOOCHIOHIIIICIOCHRIORRROCOCC = new RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH<>(var1, var2);
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.comparator();
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<K, V>(this) {
            @Override
            public boolean removeAll(Collection<?> var1) {
               return RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  RORCHCRHRCIRHCHROIRCOCCICRHOIR.this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO, RORCHCRHRCIRHCHROIRCOCCICRHOIR.this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO, var1
               );
            }

            @Override
            public boolean retainAll(Collection<?> var1) {
               return RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  RORCHCRHRCIRHCHROIRCOCCICRHOIR.this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO, RORCHCRHRCIRHCHROIRCOCCICRHOIR.this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO, var1
               );
            }
         };
      }

      @Override
      public Collection<V> values() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.IROORICIORORHHCIRCHOCRHIOOCHHR<>(
            this, this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO, this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      Iterator<Entry<K, V>> entryIterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.entrySet().iterator(), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      Iterator<Entry<K, V>> descendingEntryIterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.descendingMap().entrySet().iterator(), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      public int size() {
         return this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.size();
      }

      @Override
      public boolean isEmpty() {
         return !OICRCCIHHCROIIIRRIOIIOOOHOHOIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.entrySet(), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Nullable
      @Override
      public V get(@Nullable Object var1) {
         return this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.get(var1);
      }

      @Override
      public boolean containsKey(@Nullable Object var1) {
         return this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.containsKey(var1);
      }

      @Override
      public V put(K var1, V var2) {
         return this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.put((K)var1, (V)var2);
      }

      @Override
      public V remove(@Nullable Object var1) {
         return this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.remove(var1);
      }

      @Override
      public void putAll(Map<? extends K, ? extends V> var1) {
         this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.putAll(var1);
      }

      @Override
      public void clear() {
         this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.clear();
      }

      @Override
      public Set<Entry<K, V>> entrySet() {
         return this.CIOOOCHIOHIIIICIOCHRIORRROCOCC.entrySet();
      }

      @Override
      public Entry<K, V> pollFirstEntry() {
         return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.entrySet(), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      public Entry<K, V> pollLastEntry() {
         return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.descendingMap().entrySet(), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.ORHIICHHOORORCHROCCICIIICCRHHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.descendingMap(), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.ORHIICHHOORORCHROCCICIIICCRHHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.subMap((K)var1, var2, (K)var3, var4), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.ORHIICHHOORORCHROCCICIIICCRHHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.headMap((K)var1, var2), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }

      @Override
      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.ORHIICHHOORORCHROCCICIIICCRHHI(
            this.ROHOHIHHICHIIOCIROHOOCHIOOOHIO.tailMap((K)var1, var2), this.OOHIIHHOCOIHRIHIHROIHRRHRICHRO
         );
      }
   }

   static class RROHRHCCHOHRRRCIOHHIICIRHRICCC<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HORHHICRICRIRORRRICCCOOHOHHIHI<K, V> implements Set<Entry<K, V>> {
      RROHRHCCHOHRRRCIOHHIICIRHRICCC(Set<Entry<K, V>> var1) {
         super(var1);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.equalsImpl(this, var1);
      }

      @Override
      public int hashCode() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.hashCodeImpl(this);
      }
   }
}
