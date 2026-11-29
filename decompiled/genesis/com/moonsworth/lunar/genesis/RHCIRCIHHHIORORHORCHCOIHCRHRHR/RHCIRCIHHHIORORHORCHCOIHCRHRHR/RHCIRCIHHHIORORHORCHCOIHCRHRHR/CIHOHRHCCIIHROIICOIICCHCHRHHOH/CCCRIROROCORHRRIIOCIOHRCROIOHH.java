package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>
   extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI<K, V>
   implements Serializable {
   private transient Map<K, Collection<V>> map;
   private transient int totalSize;
   private static final long IRICOHICHHRIHIROOIRIRHOCCOOROR = 2447537837011683357L;

   protected CCCRIROROCORHRRIIOCIOHRCROIOHH(Map<K, Collection<V>> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1.isEmpty()
      );
      this.map = var1;
   }

   final void RORHIICOCCORRHOOCIHRHRCOCRHHOR(Map<K, Collection<V>> var1) {
      this.map = var1;
      this.totalSize = 0;

      for (Collection var3 : var1.values()) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            !var3.isEmpty()
         );
         this.totalSize = this.totalSize + var3.size();
      }
   }

   Collection<V> createUnmodifiableEmptyCollection() {
      return this.unmodifiableCollectionSubclass(this.createCollection());
   }

   abstract Collection<V> createCollection();

   Collection<V> createCollection(@Nullable K var1) {
      return this.createCollection();
   }

   Map<K, Collection<V>> backingMap() {
      return this.map;
   }

   @Override
   public int size() {
      return this.totalSize;
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.map.containsKey(var1);
   }

   @Override
   public boolean put(@Nullable K var1, @Nullable V var2) {
      Collection var3 = this.map.get(var1);
      if (var3 == null) {
         var3 = this.createCollection((K)var1);
         if (var3.add(var2)) {
            this.totalSize++;
            this.map.put((K)var1, var3);
            return true;
         } else {
            throw new AssertionError("New Collection violated the Collection spec");
         }
      } else if (var3.add(var2)) {
         this.totalSize++;
         return true;
      } else {
         return false;
      }
   }

   private Collection<V> getOrCreateCollection(@Nullable K var1) {
      Collection var2 = this.map.get(var1);
      if (var2 == null) {
         var2 = this.createCollection((K)var1);
         this.map.put((K)var1, var2);
      }

      return var2;
   }

   @Override
   public Collection<V> replaceValues(@Nullable K var1, Iterable<? extends V> var2) {
      Iterator var3 = var2.iterator();
      if (!var3.hasNext()) {
         return this.removeAll(var1);
      } else {
         Collection var4 = this.getOrCreateCollection((K)var1);
         Collection var5 = this.createCollection();
         var5.addAll(var4);
         this.totalSize = this.totalSize - var4.size();
         var4.clear();

         while (var3.hasNext()) {
            if (var4.add(var3.next())) {
               this.totalSize++;
            }
         }

         return this.unmodifiableCollectionSubclass(var5);
      }
   }

   @Override
   public Collection<V> removeAll(@Nullable Object var1) {
      Collection var2 = this.map.remove(var1);
      if (var2 == null) {
         return this.createUnmodifiableEmptyCollection();
      } else {
         Collection var3 = this.createCollection();
         var3.addAll(var2);
         this.totalSize = this.totalSize - var2.size();
         var2.clear();
         return this.unmodifiableCollectionSubclass(var3);
      }
   }

   <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> var1) {
      return Collections.unmodifiableCollection(var1);
   }

   @Override
   public void clear() {
      for (Collection var2 : this.map.values()) {
         var2.clear();
      }

      this.map.clear();
      this.totalSize = 0;
   }

   @Override
   public Collection<V> get(@Nullable K var1) {
      Collection var2 = this.map.get(var1);
      if (var2 == null) {
         var2 = this.createCollection((K)var1);
      }

      return this.wrapCollection((K)var1, var2);
   }

   Collection<V> wrapCollection(@Nullable K var1, Collection<V> var2) {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH(
         var1, var2, null
      );
   }

   final List<V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      @Nullable K var1,
      List<V> var2,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH var3
   ) {
      return (List<V>)(var2 instanceof RandomAccess
         ? new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
            var1, var2, var3
         )
         : new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH(
            var1, var2, var3
         ));
   }

   private static <E> Iterator<E> iteratorOrListIterator(Collection<E> var0) {
      return (Iterator<E>)(var0 instanceof List ? ((List)var0).listIterator() : var0.iterator());
   }

   @Override
   Set<K> createKeySet() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI(
         this.map
      );
   }

   final Set<K> HCRCRRROIHRRCICROHCHICOOHICIIC() {
      if (this.map instanceof NavigableMap) {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            (NavigableMap<K, Collection<V>>)this.map
         );
      } else {
         return (Set<K>)(this.map instanceof SortedMap
            ? new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI(
               (SortedMap<K, Collection<V>>)this.map
            )
            : new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI(
               this.map
            ));
      }
   }

   private void removeValuesForKey(Object var1) {
      Collection var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeRemove(this.map, var1);
      if (var2 != null) {
         int var3 = var2.size();
         var2.clear();
         this.totalSize -= var3;
      }
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   @Override
   Collection<V> createValues() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
         
      );
   }

   @Override
   Iterator<V> valueIterator() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OROIHROHIRIOOOCCICOOOICHRCOCHI<V>(
         
      ) {
         @Override
         V output(K var1, V var2) {
            return (V)var2;
         }
      };
   }

   @Override
   Spliterator<V> valueSpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.flatMap(this.map.values().spliterator(), Collection::spliterator, 64, (long)this.size());
   }

   @Override
   CICCCORRCIIORIRHIRRCORRRCOIHCC<K> RHOCHIOIIOHCRIOIICIIROCOHRHHCC() {
      return new OCICCHRRRCCIIRIIORORCCCHIIRICI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<>(this);
   }

   @Override
   public Collection<Entry<K, V>> entries() {
      return super.entries();
   }

   @Override
   Collection<Entry<K, V>> createEntries() {
      return (Collection<Entry<K, V>>)(this instanceof RHCRHIRRCHRHCHHRIIRICOCOIIOCOO
         ? new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            
         )
         : new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            
         ));
   }

   @Override
   Iterator<Entry<K, V>> entryIterator() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OROIHROHIRIOOOCCICOOOICHRCOCHI<Entry<K, V>>(
         
      ) {
         Entry<K, V> output(K var1, V var2) {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var1, (V)var2);
         }
      };
   }

   @Override
   Spliterator<Entry<K, V>> entrySpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.flatMap(this.map.entrySet().spliterator(), var0 -> {
         Object var1 = var0.getKey();
         Collection var2 = var0.getValue();
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(var2.spliterator(), var1x -> RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var1, (V)var1x));
      }, 64, (long)this.size());
   }

   @Override
   public void forEach(BiConsumer<? super K, ? super V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.map.forEach((var1x, var2) -> var2.forEach(var2x -> var1.accept(var1x, var2x)));
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.map
      );
   }

   final Map<K, Collection<V>> IIRRIROCHIOORIIOOHHHRIIROIORIH() {
      if (this.map instanceof NavigableMap) {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (NavigableMap<K, Collection<V>>)this.map
         );
      } else {
         return (Map<K, Collection<V>>)(this.map instanceof SortedMap
            ? new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
               (SortedMap<K, Collection<V>>)this.map
            )
            : new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.map
            ));
      }
   }

   class CCCRIROROCORHRRIIOCIOHRCROIOHH
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.CRRCORCHIOCRROCCCHRORCOORCCRCI
      implements NavigableSet<K> {
      CCCRIROROCORHRRIIOCIOHRCROIOHH(NavigableMap<K, Collection<V>> var2) {
         super(var2);
      }

      NavigableMap<K, Collection<V>> sortedMap() {
         return (NavigableMap<K, Collection<V>>)super.sortedMap();
      }

      @Override
      public K lower(K var1) {
         return (K)this.sortedMap().lowerKey(var1);
      }

      @Override
      public K floor(K var1) {
         return (K)this.sortedMap().floorKey(var1);
      }

      @Override
      public K ceiling(K var1) {
         return (K)this.sortedMap().ceilingKey(var1);
      }

      @Override
      public K higher(K var1) {
         return (K)this.sortedMap().higherKey(var1);
      }

      @Override
      public K pollFirst() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.iterator());
      }

      @Override
      public K pollLast() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.descendingIterator());
      }

      @Override
      public NavigableSet<K> descendingSet() {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CCCRIROROCORHRRIIOCIOHRCROIOHH(this.sortedMap().descendingMap());
      }

      @Override
      public Iterator<K> descendingIterator() {
         return this.descendingSet().iterator();
      }

      public NavigableSet<K> headSet(K var1) {
         return (NavigableSet<K>)this.headSet((boolean)var1, false);
      }

      @Override
      public NavigableSet<K> headSet(K var1, boolean var2) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CCCRIROROCORHRRIIOCIOHRCROIOHH(this.sortedMap().headMap(var1, var2));
      }

      public NavigableSet<K> subSet(K var1, K var2) {
         return (NavigableSet<K>)this.subSet((boolean)var1, true, (boolean)var2, false);
      }

      @Override
      public NavigableSet<K> subSet(K var1, boolean var2, K var3, boolean var4) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CCCRIROROCORHRRIIOCIOHRCROIOHH(this.sortedMap().subMap(var1, var2, var3, var4));
      }

      public NavigableSet<K> tailSet(K var1) {
         return (NavigableSet<K>)this.tailSet((boolean)var1, true);
      }

      @Override
      public NavigableSet<K> tailSet(K var1, boolean var2) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CCCRIROROCORHRRIIOCIOHRCROIOHH(this.sortedMap().tailMap(var1, var2));
      }
   }

   class CIHOHRHCCIIHROIICOIICCHCHRHHOH
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
      implements NavigableMap<K, Collection<V>> {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH(NavigableMap<K, Collection<V>> var2) {
         super(var2);
      }

      NavigableMap<K, Collection<V>> sortedMap() {
         return (NavigableMap<K, Collection<V>>)super.sortedMap();
      }

      @Override
      public Entry<K, Collection<V>> lowerEntry(K var1) {
         Entry var2 = this.sortedMap().lowerEntry(var1);
         return var2 == null ? null : this.wrapEntry(var2);
      }

      @Override
      public K lowerKey(K var1) {
         return (K)this.sortedMap().lowerKey(var1);
      }

      @Override
      public Entry<K, Collection<V>> floorEntry(K var1) {
         Entry var2 = this.sortedMap().floorEntry(var1);
         return var2 == null ? null : this.wrapEntry(var2);
      }

      @Override
      public K floorKey(K var1) {
         return (K)this.sortedMap().floorKey(var1);
      }

      @Override
      public Entry<K, Collection<V>> ceilingEntry(K var1) {
         Entry var2 = this.sortedMap().ceilingEntry(var1);
         return var2 == null ? null : this.wrapEntry(var2);
      }

      @Override
      public K ceilingKey(K var1) {
         return (K)this.sortedMap().ceilingKey(var1);
      }

      @Override
      public Entry<K, Collection<V>> higherEntry(K var1) {
         Entry var2 = this.sortedMap().higherEntry(var1);
         return var2 == null ? null : this.wrapEntry(var2);
      }

      @Override
      public K higherKey(K var1) {
         return (K)this.sortedMap().higherKey(var1);
      }

      @Override
      public Entry<K, Collection<V>> firstEntry() {
         Entry var1 = this.sortedMap().firstEntry();
         return var1 == null ? null : this.wrapEntry(var1);
      }

      @Override
      public Entry<K, Collection<V>> lastEntry() {
         Entry var1 = this.sortedMap().lastEntry();
         return var1 == null ? null : this.wrapEntry(var1);
      }

      @Override
      public Entry<K, Collection<V>> pollFirstEntry() {
         return this.pollAsMapEntry(this.entrySet().iterator());
      }

      @Override
      public Entry<K, Collection<V>> pollLastEntry() {
         return this.pollAsMapEntry(this.descendingMap().entrySet().iterator());
      }

      Entry<K, Collection<V>> pollAsMapEntry(Iterator<Entry<K, Collection<V>>> var1) {
         if (!var1.hasNext()) {
            return null;
         } else {
            Entry var2 = (Entry)var1.next();
            Collection var3 = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.createCollection();
            var3.addAll((Collection)var2.getValue());
            var1.remove();
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var2.getKey(), CCCRIROROCORHRRIIOCIOHRCROIOHH.this.unmodifiableCollectionSubclass(var3));
         }
      }

      @Override
      public NavigableMap<K, Collection<V>> descendingMap() {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.sortedMap().descendingMap());
      }

      public NavigableSet<K> keySet() {
         return (NavigableSet<K>)super.keySet();
      }

      NavigableSet<K> createKeySet() {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CCCRIROROCORHRRIIOCIOHRCROIOHH(this.sortedMap());
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return this.keySet();
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return this.descendingMap().navigableKeySet();
      }

      public NavigableMap<K, Collection<V>> subMap(K var1, K var2) {
         return (NavigableMap<K, Collection<V>>)this.subMap((boolean)var1, true, (boolean)var2, false);
      }

      @Override
      public NavigableMap<K, Collection<V>> subMap(K var1, boolean var2, K var3, boolean var4) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.sortedMap().subMap(var1, var2, var3, var4));
      }

      public NavigableMap<K, Collection<V>> headMap(K var1) {
         return (NavigableMap<K, Collection<V>>)this.headMap((boolean)var1, false);
      }

      @Override
      public NavigableMap<K, Collection<V>> headMap(K var1, boolean var2) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.sortedMap().headMap(var1, var2));
      }

      public NavigableMap<K, Collection<V>> tailMap(K var1) {
         return (NavigableMap<K, Collection<V>>)this.tailMap((boolean)var1, true);
      }

      @Override
      public NavigableMap<K, Collection<V>> tailMap(K var1, boolean var2) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.sortedMap().tailMap(var1, var2));
      }
   }

   private class CRRCORCHIOCRROCCCHRORCOORCCRCI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.ORHIICHHOORORCHROCCICIIICCRHHI
      implements SortedSet<K> {
      CRRCORCHIOCRROCCCHRORCOORCCRCI(SortedMap<K, Collection<V>> var2) {
         super(var2);
      }

      SortedMap<K, Collection<V>> sortedMap() {
         return (SortedMap<K, Collection<V>>)super.map();
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.sortedMap().comparator();
      }

      @Override
      public K first() {
         return (K)this.sortedMap().firstKey();
      }

      @Override
      public SortedSet<K> headSet(K var1) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.sortedMap().headMap(var1));
      }

      @Override
      public K last() {
         return (K)this.sortedMap().lastKey();
      }

      @Override
      public SortedSet<K> subSet(K var1, K var2) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.sortedMap().subMap(var1, var2));
      }

      @Override
      public SortedSet<K> tailSet(K var1) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.sortedMap().tailMap(var1));
      }
   }

   class CRROROCORRCIRRHIIORHICIRIHICIH
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH
      implements List<V> {
      CRROROCORRCIRRHIIORHICIRIHICIH(
         @Nullable K var2,
         List<V> var3,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH var4
      ) {
         super(var2, var3, var4);
      }

      List<V> getListDelegate() {
         return (List<V>)this.getDelegate();
      }

      @Override
      public boolean addAll(int var1, Collection<? extends V> var2) {
         if (var2.isEmpty()) {
            return false;
         } else {
            int var3 = this.size();
            boolean var4 = this.getListDelegate().addAll(var1, var2);
            if (var4) {
               int var5 = this.getDelegate().size();
               CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize + (var5 - var3);
               if (var3 == 0) {
                  this.addToMap();
               }
            }

            return var4;
         }
      }

      @Override
      public V get(int var1) {
         this.refreshIfEmpty();
         return (V)this.getListDelegate().get(var1);
      }

      @Override
      public V set(int var1, V var2) {
         this.refreshIfEmpty();
         return (V)this.getListDelegate().set(var1, var2);
      }

      @Override
      public void add(int var1, V var2) {
         this.refreshIfEmpty();
         boolean var3 = this.getDelegate().isEmpty();
         this.getListDelegate().add(var1, var2);
         CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize++;
         if (var3) {
            this.addToMap();
         }
      }

      @Override
      public V remove(int var1) {
         this.refreshIfEmpty();
         Object var2 = this.getListDelegate().remove(var1);
         CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize--;
         this.removeIfEmpty();
         return (V)var2;
      }

      @Override
      public int indexOf(Object var1) {
         this.refreshIfEmpty();
         return this.getListDelegate().indexOf(var1);
      }

      @Override
      public int lastIndexOf(Object var1) {
         this.refreshIfEmpty();
         return this.getListDelegate().lastIndexOf(var1);
      }

      @Override
      public ListIterator<V> listIterator() {
         this.refreshIfEmpty();
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            
         );
      }

      @Override
      public ListIterator<V> listIterator(int var1) {
         this.refreshIfEmpty();
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1
         );
      }

      @Override
      public List<V> subList(int var1, int var2) {
         this.refreshIfEmpty();
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (K)this.getKey(),
            this.getListDelegate().subList(var1, var2),
            (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH)(this.COOICHRRRCRRCRCROIHOICOIRIICRR()
                  == null
               ? this
               : this.COOICHRRRCRRCRCROIHOICOIRIICRR())
         );
      }

      private class RHCIRCIHHHIORORHORCHCOIHCRHRHR
         extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         implements ListIterator<V> {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         }

         public RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var2) {
            super(CRROROCORRCIRRHIIORHICIRIHICIH.this.getListDelegate().listIterator(var2));
         }

         private ListIterator<V> getDelegateListIterator() {
            return (ListIterator<V>)this.getDelegateIterator();
         }

         @Override
         public boolean hasPrevious() {
            return this.getDelegateListIterator().hasPrevious();
         }

         @Override
         public V previous() {
            return (V)this.getDelegateListIterator().previous();
         }

         @Override
         public int nextIndex() {
            return this.getDelegateListIterator().nextIndex();
         }

         @Override
         public int previousIndex() {
            return this.getDelegateListIterator().previousIndex();
         }

         @Override
         public void set(V var1) {
            this.getDelegateListIterator().set(var1);
         }

         @Override
         public void add(V var1) {
            boolean var2 = CRROROCORRCIRRHIIORHICIRIHICIH.this.isEmpty();
            this.getDelegateListIterator().add(var1);
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize++;
            if (var2) {
               CRROROCORRCIRRHIIORHICIRIHICIH.this.addToMap();
            }
         }
      }
   }

   class IHCOHCICCORIIRCIRIORIICICHOIRC
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH
      implements Set<V> {
      IHCOHCICCORIIRCIRIORIICICHOIRC(@Nullable K var2, Set<V> var3) {
         super(var2, var3, null);
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         if (var1.isEmpty()) {
            return false;
         } else {
            int var2 = this.size();
            boolean var3 = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.removeAllImpl((Set<?>)this.delegate, var1);
            if (var3) {
               int var4 = this.delegate.size();
               CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize + (var4 - var2);
               this.removeIfEmpty();
            }

            return var3;
         }
      }
   }

   class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH
      implements SortedSet<V> {
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
         @Nullable K var2,
         SortedSet<V> var3,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH var4
      ) {
         super(var2, var3, var4);
      }

      SortedSet<V> getSortedSetDelegate() {
         return (SortedSet<V>)this.getDelegate();
      }

      @Override
      public Comparator<? super V> comparator() {
         return this.getSortedSetDelegate().comparator();
      }

      @Override
      public V first() {
         this.refreshIfEmpty();
         return (V)this.getSortedSetDelegate().first();
      }

      @Override
      public V last() {
         this.refreshIfEmpty();
         return (V)this.getSortedSetDelegate().last();
      }

      @Override
      public SortedSet<V> headSet(V var1) {
         this.refreshIfEmpty();
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
            this.getKey(),
            this.getSortedSetDelegate().headSet(var1),
            (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH)(this.COOICHRRRCRRCRCROIHOICOIRIICRR()
                  == null
               ? this
               : this.COOICHRRRCRRCRCROIHOICOIRIICRR())
         );
      }

      @Override
      public SortedSet<V> subSet(V var1, V var2) {
         this.refreshIfEmpty();
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
            this.getKey(),
            this.getSortedSetDelegate().subSet(var1, var2),
            (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH)(this.COOICHRRRCRRCRCROIHOICOIRIICRR()
                  == null
               ? this
               : this.COOICHRRRCRRCRCROIHOICOIRIICRR())
         );
      }

      @Override
      public SortedSet<V> tailSet(V var1) {
         this.refreshIfEmpty();
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
            this.getKey(),
            this.getSortedSetDelegate().tailSet(var1),
            (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH)(this.COOICHRRRCRRCRCROIHOICOIRIICRR()
                  == null
               ? this
               : this.COOICHRRRCRRCRCROIHOICOIRIICRR())
         );
      }
   }

   class OCHHHRRCORHOOIICIROCOCIORICCOH extends AbstractCollection<V> {
      @Nullable
      final K IOIHCICIRIHIROHIIORCOOCCCHOICH;
      Collection<V> delegate;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH ORIRCCHHRHORHCIRIIHCRCHOCRHCHI;
      @Nullable
      final Collection<V> RHHORIRRRCOROCHRORORICIHIRIOHI;

      OCHHHRRCORHOOIICIROCOCIORICCOH(
         @Nullable K var2,
         Collection<V> var3,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH var4
      ) {
         this.IOIHCICIRIHIROHIIORCOOCCCHOICH = (K)var2;
         this.delegate = var3;
         this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI = var4;
         this.RHHORIRRRCOROCHRORORICIHIRIOHI = var4 == null ? null : var4.getDelegate();
      }

      void refreshIfEmpty() {
         if (this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI != null) {
            this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI.refreshIfEmpty();
            if (this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI.getDelegate() != this.RHHORIRRRCOROCHRORORICIHIRIOHI) {
               throw new ConcurrentModificationException();
            }
         } else if (this.delegate.isEmpty()) {
            Collection var1 = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.map.get(this.IOIHCICIRIHIROHIIORCOOCCCHOICH);
            if (var1 != null) {
               this.delegate = var1;
            }
         }
      }

      void removeIfEmpty() {
         if (this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI != null) {
            this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI.removeIfEmpty();
         } else if (this.delegate.isEmpty()) {
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.map.remove(this.IOIHCICIRIHIROHIIORCOOCCCHOICH);
         }
      }

      K getKey() {
         return this.IOIHCICIRIHIROHIIORCOOCCCHOICH;
      }

      void addToMap() {
         if (this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI != null) {
            this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI.addToMap();
         } else {
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.map.put(this.IOIHCICIRIHIROHIIORCOOCCCHOICH, this.delegate);
         }
      }

      @Override
      public int size() {
         this.refreshIfEmpty();
         return this.delegate.size();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else {
            this.refreshIfEmpty();
            return this.delegate.equals(var1);
         }
      }

      @Override
      public int hashCode() {
         this.refreshIfEmpty();
         return this.delegate.hashCode();
      }

      @Override
      public String toString() {
         this.refreshIfEmpty();
         return this.delegate.toString();
      }

      Collection<V> getDelegate() {
         return this.delegate;
      }

      @Override
      public Iterator<V> iterator() {
         this.refreshIfEmpty();
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            
         );
      }

      @Override
      public Spliterator<V> spliterator() {
         this.refreshIfEmpty();
         return this.delegate.spliterator();
      }

      @Override
      public boolean add(V var1) {
         this.refreshIfEmpty();
         boolean var2 = this.delegate.isEmpty();
         boolean var3 = this.delegate.add((V)var1);
         if (var3) {
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize++;
            if (var2) {
               this.addToMap();
            }
         }

         return var3;
      }

      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH COOICHRRRCRRCRCROIHOICOIRIICRR() {
         return this.ORIRCCHHRHORHCIRIIHCRCHOCRHCHI;
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         if (var1.isEmpty()) {
            return false;
         } else {
            int var2 = this.size();
            boolean var3 = this.delegate.addAll(var1);
            if (var3) {
               int var4 = this.delegate.size();
               CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize + (var4 - var2);
               if (var2 == 0) {
                  this.addToMap();
               }
            }

            return var3;
         }
      }

      @Override
      public boolean contains(Object var1) {
         this.refreshIfEmpty();
         return this.delegate.contains(var1);
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         this.refreshIfEmpty();
         return this.delegate.containsAll(var1);
      }

      @Override
      public void clear() {
         int var1 = this.size();
         if (var1 != 0) {
            this.delegate.clear();
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize - var1;
            this.removeIfEmpty();
         }
      }

      @Override
      public boolean remove(Object var1) {
         this.refreshIfEmpty();
         boolean var2 = this.delegate.remove(var1);
         if (var2) {
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize--;
            this.removeIfEmpty();
         }

         return var2;
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         if (var1.isEmpty()) {
            return false;
         } else {
            int var2 = this.size();
            boolean var3 = this.delegate.removeAll(var1);
            if (var3) {
               int var4 = this.delegate.size();
               CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize + (var4 - var2);
               this.removeIfEmpty();
            }

            return var3;
         }
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         int var2 = this.size();
         boolean var3 = this.delegate.retainAll(var1);
         if (var3) {
            int var4 = this.delegate.size();
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize + (var4 - var2);
            this.removeIfEmpty();
         }

         return var3;
      }

      class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Iterator<V> {
         final Iterator<V> IOOCIORHOIHIIHOOIIHRRIIICCCRHC;
         final Collection<V> CCHOOCHIICHOCCICHCCOHCCOHCIHRR;

         RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
            this.CCHOOCHIICHOCCICHCCOHCCOHCIHRR = OCHHHRRCORHOOIICIROCOCIORICCOH.this.delegate;
            this.IOOCIORHOIHIIHOOIIHRRIIICCCRHC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.iteratorOrListIterator(
               OCHHHRRCORHOOIICIROCOCIORICCOH.this.delegate
            );
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(Iterator<V> var2) {
            this.CCHOOCHIICHOCCICHCCOHCCOHCIHRR = OCHHHRRCORHOOIICIROCOCIORICCOH.this.delegate;
            this.IOOCIORHOIHIIHOOIIHRRIIICCCRHC = var2;
         }

         void validateIterator() {
            OCHHHRRCORHOOIICIROCOCIORICCOH.this.refreshIfEmpty();
            if (OCHHHRRCORHOOIICIROCOCIORICCOH.this.delegate != this.CCHOOCHIICHOCCICHCCOHCCOHCIHRR) {
               throw new ConcurrentModificationException();
            }
         }

         @Override
         public boolean hasNext() {
            this.validateIterator();
            return this.IOOCIORHOIHIIHOOIIHRRIIICCCRHC.hasNext();
         }

         @Override
         public V next() {
            this.validateIterator();
            return this.IOOCIORHOIHIIHOOIIHRRIIICCCRHC.next();
         }

         @Override
         public void remove() {
            this.IOOCIORHOIHIIHOOIIHRRIIICCCRHC.remove();
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize--;
            OCHHHRRCORHOOIICIROCOCIORICCOH.this.removeIfEmpty();
         }

         Iterator<V> getDelegateIterator() {
            this.validateIterator();
            return this.IOOCIORHOIHIIHOOIIHRRIIICCCRHC;
         }
      }
   }

   private class ORHIICHHOORORCHROCCICIIICCRHHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<K, Collection<V>> {
      ORHIICHHOORORCHROCCICIIICCRHHI(Map<K, Collection<V>> var2) {
         super(var2);
      }

      @Override
      public Iterator<K> iterator() {
         final Iterator var1 = this.map().entrySet().iterator();
         return new Iterator<K>() {
            @Nullable
            Entry<K, Collection<V>> entry;

            @Override
            public boolean hasNext() {
               return var1.hasNext();
            }

            @Override
            public K next() {
               this.entry = (Entry<K, Collection<V>>)var1.next();
               return this.entry.getKey();
            }

            @Override
            public void remove() {
               IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.entry != null);
               Collection var1x = this.entry.getValue();
               var1.remove();
               CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize - var1x.size();
               var1x.clear();
               this.entry = null;
            }
         };
      }

      @Override
      public Spliterator<K> spliterator() {
         return this.map().keySet().spliterator();
      }

      @Override
      public boolean remove(Object var1) {
         int var2 = 0;
         Collection var3 = (Collection)this.map().remove(var1);
         if (var3 != null) {
            var2 = var3.size();
            var3.clear();
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize - var2;
         }

         return var2 > 0;
      }

      @Override
      public void clear() {
         CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(this.iterator());
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return this.map().keySet().containsAll(var1);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return this == var1 || this.map().keySet().equals(var1);
      }

      @Override
      public int hashCode() {
         return this.map().keySet().hashCode();
      }
   }

   private abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI<T> implements Iterator<T> {
      final Iterator<Entry<K, Collection<V>>> HHCCOHIIORHHCIOHHCOOHRHIHHIOCR = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.map.entrySet().iterator();
      @Nullable
      K key = (K)null;
      @Nullable
      Collection<V> collection = null;
      Iterator<V> valueIterator = CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.emptyModifiableIterator();

      OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      abstract T output(K var1, V var2);

      @Override
      public boolean hasNext() {
         return this.HHCCOHIIORHHCIOHHCOOHRHIHHIOCR.hasNext() || this.valueIterator.hasNext();
      }

      @Override
      public T next() {
         if (!this.valueIterator.hasNext()) {
            Entry var1 = this.HHCCOHIIORHHCIOHHCOOHRHIHHIOCR.next();
            this.key = (K)var1.getKey();
            this.collection = (Collection<V>)var1.getValue();
            this.valueIterator = this.collection.iterator();
         }

         return this.output((V)this.key, this.valueIterator.next());
      }

      @Override
      public void remove() {
         this.valueIterator.remove();
         if (this.collection.isEmpty()) {
            this.HHCCOHIIORHHCIOHHCOOHRHIHHIOCR.remove();
         }

         CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize--;
      }
   }

   private class RCOORCCHCORROOCRICIICHHOIOROOI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.CRROROCORRCIRRHIIORHICIRIHICIH
      implements RandomAccess {
      RCOORCCHCORROOCRICIICHHOIOROOI(
         @Nullable K var2,
         List<V> var3,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH var4
      ) {
         super(var2, var3, var4);
      }
   }

   private class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, Collection<V>> {
      final transient Map<K, Collection<V>> HOIHCCICHOOIOIHOHORHCICOCCRHHC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<K, Collection<V>> var2) {
         this.HOIHCCICHOOIOIHOHORHCICOCCRHHC = var2;
      }

      @Override
      protected Set<Entry<K, Collection<V>>> createEntrySet() {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            
         );
      }

      @Override
      public boolean containsKey(Object var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.safeContainsKey(this.HOIHCCICHOOIOIHOHORHCICOCCRHHC, var1);
      }

      public Collection<V> get(Object var1) {
         Collection var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.HOIHCCICHOOIOIHOHORHCICOCCRHHC, var1);
         return var2 == null ? null : CCCRIROROCORHRRIIOCIOHRCROIOHH.this.wrapCollection((K)var1, var2);
      }

      @Override
      public Set<K> keySet() {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.keySet();
      }

      @Override
      public int size() {
         return this.HOIHCCICHOOIOIHOHORHCICOCCRHHC.size();
      }

      public Collection<V> remove(Object var1) {
         Collection var2 = this.HOIHCCICHOOIOIHOHORHCICOCCRHHC.remove(var1);
         if (var2 == null) {
            return null;
         } else {
            Collection var3 = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.createCollection();
            var3.addAll(var2);
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize - var2.size();
            var2.clear();
            return var3;
         }
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return this == var1 || this.HOIHCCICHOOIOIHOHORHCICOCCRHHC.equals(var1);
      }

      @Override
      public int hashCode() {
         return this.HOIHCCICHOOIOIHOHORHCICOCCRHHC.hashCode();
      }

      @Override
      public String toString() {
         return this.HOIHCCICHOOIOIHOHORHCICOCCRHHC.toString();
      }

      @Override
      public void clear() {
         if (this.HOIHCCICHOOIOIHOHORHCICOCCRHHC == CCCRIROROCORHRRIIOCIOHRCROIOHH.this.map) {
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.clear();
         } else {
            CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(
               new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  
               )
            );
         }
      }

      Entry<K, Collection<V>> wrapEntry(Entry<K, Collection<V>> var1) {
         Object var2 = var1.getKey();
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(
            (K)var2, CCCRIROROCORHRRIIOCIOHRCROIOHH.this.wrapCollection((K)var2, (Collection<V>)var1.getValue())
         );
      }

      class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Iterator<Entry<K, Collection<V>>> {
         final Iterator<Entry<K, Collection<V>>> CICCOOIRORIICHICHCRHICCHIIIHCI = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.HOIHCCICHOOIOIHOHORHCICOCCRHHC
            .entrySet()
            .iterator();
         @Nullable
         Collection<V> collection;

         @Override
         public boolean hasNext() {
            return this.CICCOOIRORIICHICHCRHICCHIIIHCI.hasNext();
         }

         public Entry<K, Collection<V>> next() {
            Entry var1 = this.CICCOOIRORIICHICHCRHICCHIIIHCI.next();
            this.collection = (Collection<V>)var1.getValue();
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.wrapEntry(var1);
         }

         @Override
         public void remove() {
            IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.collection != null);
            this.CICCOOIRORIICHICHCRHICCHIIIHCI.remove();
            CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize = CCCRIROROCORHRRIIOCIOHRCROIOHH.this.totalSize - this.collection.size();
            this.collection.clear();
            this.collection = null;
         }
      }

      class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, Collection<V>> {
         @Override
         Map<K, Collection<V>> map() {
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this;
         }

         @Override
         public Iterator<Entry<K, Collection<V>>> iterator() {
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI();
         }

         @Override
         public Spliterator<Entry<K, Collection<V>>> spliterator() {
            return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.HOIHCCICHOOIOIHOHORHCICOCCRHHC.entrySet().spliterator(), RHCIRCIHHHIORORHORCHCOIHCRHRHR.this::wrapEntry
            );
         }

         @Override
         public boolean contains(Object var1) {
            return HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.HOIHCCICHOOIOIHOHORHCICOCCRHHC.entrySet(), var1);
         }

         @Override
         public boolean remove(Object var1) {
            if (!this.contains(var1)) {
               return false;
            } else {
               Entry var2 = (Entry)var1;
               CCCRIROROCORHRRIIOCIOHRCROIOHH.this.removeValuesForKey(var2.getKey());
               return true;
            }
         }
      }
   }

   private class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      implements SortedMap<K, Collection<V>> {
      @Nullable
      SortedSet<K> sortedKeySet;

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(SortedMap<K, Collection<V>> var2) {
         super(var2);
      }

      SortedMap<K, Collection<V>> sortedMap() {
         return (SortedMap<K, Collection<V>>)this.HOIHCCICHOOIOIHOHORHCICOCCRHHC;
      }

      @Override
      public Comparator<? super K> comparator() {
         return this.sortedMap().comparator();
      }

      @Override
      public K firstKey() {
         return (K)this.sortedMap().firstKey();
      }

      @Override
      public K lastKey() {
         return (K)this.sortedMap().lastKey();
      }

      @Override
      public SortedMap<K, Collection<V>> headMap(K var1) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this.sortedMap().headMap(var1));
      }

      @Override
      public SortedMap<K, Collection<V>> subMap(K var1, K var2) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this.sortedMap().subMap(var1, var2));
      }

      @Override
      public SortedMap<K, Collection<V>> tailMap(K var1) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this.sortedMap().tailMap(var1));
      }

      public SortedSet<K> keySet() {
         SortedSet var1 = this.sortedKeySet;
         return var1 == null ? (this.sortedKeySet = this.createKeySet()) : var1;
      }

      SortedSet<K> createKeySet() {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.sortedMap());
      }
   }

   class RORCHCRHRCIRHCHROIRCOCCICRHOIR
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
      implements NavigableSet<V> {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         @Nullable K var2,
         NavigableSet<V> var3,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH var4
      ) {
         super(var2, var3, var4);
      }

      NavigableSet<V> getSortedSetDelegate() {
         return (NavigableSet<V>)super.getSortedSetDelegate();
      }

      @Override
      public V lower(V var1) {
         return (V)this.getSortedSetDelegate().lower(var1);
      }

      @Override
      public V floor(V var1) {
         return (V)this.getSortedSetDelegate().floor(var1);
      }

      @Override
      public V ceiling(V var1) {
         return (V)this.getSortedSetDelegate().ceiling(var1);
      }

      @Override
      public V higher(V var1) {
         return (V)this.getSortedSetDelegate().higher(var1);
      }

      @Override
      public V pollFirst() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.iterator());
      }

      @Override
      public V pollLast() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.descendingIterator());
      }

      private NavigableSet<V> wrap(NavigableSet<V> var1) {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.new RORCHCRHRCIRHCHROIRCOCCICRHOIR(
            this.IOIHCICIRIHIROHIIORCOOCCCHOICH,
            var1,
            (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>.OCHHHRRCORHOOIICIROCOCIORICCOH)(this.COOICHRRRCRRCRCROIHOICOIRIICRR()
                  == null
               ? this
               : this.COOICHRRRCRRCRCROIHOICOIRIICRR())
         );
      }

      @Override
      public NavigableSet<V> descendingSet() {
         return this.wrap(this.getSortedSetDelegate().descendingSet());
      }

      @Override
      public Iterator<V> descendingIterator() {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getSortedSetDelegate().descendingIterator()
         );
      }

      @Override
      public NavigableSet<V> subSet(V var1, boolean var2, V var3, boolean var4) {
         return this.wrap((NavigableSet<V>)this.getSortedSetDelegate().subSet(var1, var2, var3, var4));
      }

      @Override
      public NavigableSet<V> headSet(V var1, boolean var2) {
         return this.wrap((NavigableSet<V>)this.getSortedSetDelegate().headSet(var1, var2));
      }

      @Override
      public NavigableSet<V> tailSet(V var1, boolean var2) {
         return this.wrap((NavigableSet<V>)this.getSortedSetDelegate().tailSet(var1, var2));
      }
   }
}
