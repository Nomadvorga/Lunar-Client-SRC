package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
abstract class CRROROCORRCIRRHIIORHICIRIHICIH<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.OOIOHIROHHHOCIRHHIIIRROOOCHOCR<K, V> implements NavigableMap<K, V> {
   @Nullable
   @Override
   public abstract V get(@Nullable Object var1);

   @Nullable
   @Override
   public Entry<K, V> firstEntry() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(this.entryIterator(), null);
   }

   @Nullable
   @Override
   public Entry<K, V> lastEntry() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(this.descendingEntryIterator(), null);
   }

   @Nullable
   @Override
   public Entry<K, V> pollFirstEntry() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.entryIterator());
   }

   @Nullable
   @Override
   public Entry<K, V> pollLastEntry() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.descendingEntryIterator());
   }

   @Override
   public K firstKey() {
      Entry var1 = this.firstEntry();
      if (var1 == null) {
         throw new NoSuchElementException();
      } else {
         return (K)var1.getKey();
      }
   }

   @Override
   public K lastKey() {
      Entry var1 = this.lastEntry();
      if (var1 == null) {
         throw new NoSuchElementException();
      } else {
         return (K)var1.getKey();
      }
   }

   @Nullable
   @Override
   public Entry<K, V> lowerEntry(K var1) {
      return this.headMap((K)var1, false).lastEntry();
   }

   @Nullable
   @Override
   public Entry<K, V> floorEntry(K var1) {
      return this.headMap((K)var1, true).lastEntry();
   }

   @Nullable
   @Override
   public Entry<K, V> ceilingEntry(K var1) {
      return this.tailMap((K)var1, true).firstEntry();
   }

   @Nullable
   @Override
   public Entry<K, V> higherEntry(K var1) {
      return this.tailMap((K)var1, false).firstEntry();
   }

   @Override
   public K lowerKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.lowerEntry((K)var1));
   }

   @Override
   public K floorKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.floorEntry((K)var1));
   }

   @Override
   public K ceilingKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.ceilingEntry((K)var1));
   }

   @Override
   public K higherKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.higherEntry((K)var1));
   }

   abstract Iterator<Entry<K, V>> descendingEntryIterator();

   @Override
   public SortedMap<K, V> subMap(K var1, K var2) {
      return this.subMap((K)var1, true, (K)var2, false);
   }

   @Override
   public SortedMap<K, V> headMap(K var1) {
      return this.headMap((K)var1, false);
   }

   @Override
   public SortedMap<K, V> tailMap(K var1) {
      return this.tailMap((K)var1, true);
   }

   @Override
   public NavigableSet<K> navigableKeySet() {
      return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<>(this);
   }

   @Override
   public Set<K> keySet() {
      return this.navigableKeySet();
   }

   @Override
   public NavigableSet<K> descendingKeySet() {
      return this.descendingMap().navigableKeySet();
   }

   @Override
   public NavigableMap<K, V> descendingMap() {
      return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V> {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      NavigableMap<K, V> forward() {
         return CRROROCORRCIRRHIIORHICIRIHICIH.this;
      }

      @Override
      Iterator<Entry<K, V>> entryIterator() {
         return CRROROCORRCIRRHIIORHICIRIHICIH.this.descendingEntryIterator();
      }
   }
}
