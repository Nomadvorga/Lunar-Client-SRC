package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.EnumMap;
import java.util.Spliterator;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
final class OHCCHIOCOIOIOCOHICCOHHCRIOOOIR<K extends Enum<K>, V> extends IRHCOCCOCCIHRORORCRHOHHRIIOORO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> {
   private final transient EnumMap<K, V> ICRORCCROIOHROHHHRCORORROCHORR;

   static <K extends Enum<K>, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(EnumMap<K, V> var0) {
      switch (var0.size()) {
         case 0:
            return IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR();
         case 1:
            Entry var1 = OICRCCIHHCROIIIRRIOIIOOOHOHOIC.getOnlyElement(var0.entrySet());
            return IRHCOCCOCCIHRORORCRHOHHRIIOORO.HRHRHOIHHCROROIOIRHOCRRIROCIRH((K)var1.getKey(), (V)var1.getValue());
         default:
            return new OHCCHIOCOIOIOCOHICCOHHCRIOOOIR<>(var0);
      }
   }

   private OHCCHIOCOIOIOCOHICCOHHCRIOOOIR(EnumMap<K, V> var1) {
      this.ICRORCCROIOHROHHHRCORORROCHORR = var1;
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         !var1.isEmpty()
      );
   }

   @Override
   HIIRRCRRCIICRRIRICCOHRROHIOICO<K> CIORHIRIRORHIIOROOHOROIHHOIRHO() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(this.ICRORCCROIOHROHHHRCORORROCHORR.keySet().iterator());
   }

   @Override
   Spliterator<K> keySpliterator() {
      return this.ICRORCCROIOHROHHHRCORORROCHORR.keySet().spliterator();
   }

   @Override
   public int size() {
      return this.ICRORCCROIOHROHHHRCORORROCHORR.size();
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.ICRORCCROIOHROHHHRCORORROCHORR.containsKey(var1);
   }

   @Override
   public V get(Object var1) {
      return this.ICRORCCROIOHROHHHRCORORROCHORR.get(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else {
         if (var1 instanceof OHCCHIOCOIOIOCOHICCOHHCRIOOOIR) {
            var1 = ((OHCCHIOCOIOIOCOHICCOHHCRIOOOIR)var1).ICRORCCROIOHROHHHRCORORROCHORR;
         }

         return this.ICRORCCROIOHROHHHRCORORROCHORR.equals(var1);
      }
   }

   @Override
   HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>> OCRHIRRHCIOCCIHRHHCIHCROCICOHC() {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.CIHCCCICCIHOORHHIIORCHICRIROCI(this.ICRORCCROIOHROHHHRCORORROCHORR.entrySet().iterator());
   }

   @Override
   Spliterator<Entry<K, V>> entrySpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(this.ICRORCCROIOHROHHHRCORORROCHORR.entrySet().spliterator(), RRIOHIIROHIROCIHCICIIHRORCCRRC::unmodifiableEntry);
   }

   @Override
   public void forEach(BiConsumer<? super K, ? super V> var1) {
      this.ICRORCCROIOHROHHHRCORORROCHORR.forEach(var1);
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   Object writeReplace() {
      return new OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(this.ICRORCCROIOHROHHHRCORORROCHORR);
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K extends Enum<K>, V> implements Serializable {
      final EnumMap<K, V> CRHOIROHIOOHRIRIRCIHIOHOCCRCOC;
      private static final long HOHOHIRIIIOCHHOIRICRHHRCRHCCRC = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumMap<K, V> var1) {
         this.CRHOIROHIOOHRIRIRCIHIOHOCCRCOC = var1;
      }

      Object readResolve() {
         return new OHCCHIOCOIOIOCOHICCOHHCRIOOOIR(this.CRHOIROHIOOHRIRIRCIHIOHOCCRCOC);
      }
   }
}
