package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
public class HOOIOIORCICCRRCIOCCRCIROIIHCIC<K, V> extends IROORICIORORHHCIRCHOCRHIOOCHHR<K, V> {
   private transient Comparator<? super K> keyComparator;
   private transient Comparator<? super V> valueComparator;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final long COHROCCCOCHIORRCCHHOOHRIHHHOIC = 0L;

   public static <K extends Comparable, V extends Comparable> HOOIOIORCICCRRCIOCCRCIROIIHCIC<K, V> COCOCOOCIIRRRCHRHOHHCIOHCCCCII() {
      return new HOOIOIORCICCRRCIOCCRCIROIIHCIC<>(
         RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI()
      );
   }

   public static <K, V> HOOIOIORCICCRRCIOCCRCIROIIHCIC<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(Comparator<? super K> var0, Comparator<? super V> var1) {
      return new HOOIOIORCICCRRCIOCCRCIROIIHCIC<>(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         ),
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         )
      );
   }

   public static <K extends Comparable, V extends Comparable> HOOIOIORCICCRRCIOCCRCIROIIHCIC<K, V> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(
      RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var0
   ) {
      return new HOOIOIORCICCRRCIOCCRCIROIIHCIC<>(
         RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), var0
      );
   }

   HOOIOIORCICCRRCIOCCRCIROIIHCIC(Comparator<? super K> var1, Comparator<? super V> var2) {
      super(new TreeMap<>(var1));
      this.keyComparator = var1;
      this.valueComparator = var2;
   }

   private HOOIOIORCICCRRCIOCCRCIROIIHCIC(Comparator<? super K> var1, Comparator<? super V> var2, RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var3) {
      this(var1, var2);
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3);
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return this.IIRRIROCHIOORIIOOHHHRIIROIORIH();
   }

   @Override
   SortedSet<V> createCollection() {
      return new TreeSet<>(this.valueComparator);
   }

   @Override
   Collection<V> createCollection(@Nullable K var1) {
      if (var1 == null) {
         this.keyComparator().compare((K)var1, (K)var1);
      }

      return super.createCollection((K)var1);
   }

   @Deprecated
   public Comparator<? super K> keyComparator() {
      return this.keyComparator;
   }

   @Override
   public Comparator<? super V> valueComparator() {
      return this.valueComparator;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public NavigableSet<V> get(@Nullable K var1) {
      return (NavigableSet<V>)super.get((K)var1);
   }

   public NavigableSet<K> keySet() {
      return (NavigableSet<K>)super.keySet();
   }

   public NavigableMap<K, Collection<V>> asMap() {
      return (NavigableMap<K, Collection<V>>)super.asMap();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeObject(this.keyComparator());
      var1.writeObject(this.valueComparator());
      HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      this.keyComparator = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         (Comparator<? super K>)var1.readObject()
      );
      this.valueComparator = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         (Comparator<? super V>)var1.readObject()
      );
      this.RORHIICOCCORRHOOCIHRHRCOCRHHOR(new TreeMap<>(this.keyComparator));
      HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }
}
