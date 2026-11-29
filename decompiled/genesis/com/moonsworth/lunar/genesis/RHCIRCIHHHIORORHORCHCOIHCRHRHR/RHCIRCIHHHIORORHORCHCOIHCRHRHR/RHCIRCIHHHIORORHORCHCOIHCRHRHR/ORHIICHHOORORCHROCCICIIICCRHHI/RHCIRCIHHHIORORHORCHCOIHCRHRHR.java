package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRHCOCCOCCIHRORORCRHOHHRIIOORO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRIOHIIROHIROCIHCICIIHRORCCRRC;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> implements ORHIICHHOORORCHROCCICIIICCRHHI<K, V> {
   protected RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
   }

   @Override
   public V get(K var1, Callable<? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Iterable<?> var1) {
      LinkedHashMap var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newLinkedHashMap();

      for (Object var4 : var1) {
         if (!var2.containsKey(var4)) {
            Object var6 = this.getIfPresent(var4);
            if (var6 != null) {
               var2.put(var4, var6);
            }
         }
      }

      return IRHCOCCOCCIHRORORCRHOHHRIIOORO.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(var2);
   }

   @Override
   public void put(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      for (Entry var3 : var1.entrySet()) {
         this.put((K)var3.getKey(), (V)var3.getValue());
      }
   }

   @Override
   public void cleanUp() {
   }

   @Override
   public long size() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void invalidate(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void invalidateAll(Iterable<?> var1) {
      for (Object var3 : var1) {
         this.invalidate(var3);
      }
   }

   @Override
   public void invalidateAll() {
      throw new UnsupportedOperationException();
   }

   @Override
   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR RROOOIIOIROHRCIRIOIRHIHHROCCHI() {
      throw new UnsupportedOperationException();
   }

   @Override
   public ConcurrentMap<K, V> asMap() {
      throw new UnsupportedOperationException();
   }

   public interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
      void recordHits(int var1);

      void recordMisses(int var1);

      void recordLoadSuccess(long var1);

      void recordLoadException(long var1);

      void recordEviction();

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR IOCCIIOCCHOCIOOROIHRICCCOCOHCH();
   }

   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private final IHCOHCICCORIIRCIRIORIICICHOIRC CCRRCHHROHHCCCHRRRORICIIOROIRR = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HCOIICOCRCIIHHOIHIRIRHHIOHOCHC();
      private final IHCOHCICCORIIRCIRIORIICICHOIRC CCCIOOCIRCROHHHOICIOCIOHIHHHIC = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HCOIICOCRCIIHHOIHIRIRHHIOHOCHC();
      private final IHCOHCICCORIIRCIRIORIICICHOIRC IIIHHCOHHCHORHHCHCHCOIHIHIHHHO = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HCOIICOCRCIIHHOIHIRIRHHIOHOCHC();
      private final IHCOHCICCORIIRCIRIORIICICHOIRC IHRHIHRCHCICICCOHIHORHOOIIORRO = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HCOIICOCRCIIHHOIHIRIRHHIOHOCHC();
      private final IHCOHCICCORIIRCIRIORIICICHOIRC IIHHOOOHIIORCHOCROIRHOIRHOCRHO = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HCOIICOCRCIIHHOIHIRIRHHIOHOCHC();
      private final IHCOHCICCORIIRCIRIORIICICHOIRC CIIRHRIRROOHRCOOIIRRHCCHIRHOHH = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HCOIICOCRCIIHHOIHIRIRHHIOHOCHC();

      @Override
      public void recordHits(int var1) {
         this.CCRRCHHROHHCCCHRRRORICIIOROIRR.add((long)var1);
      }

      @Override
      public void recordMisses(int var1) {
         this.CCCIOOCIRCROHHHOICIOCIOHIHHHIC.add((long)var1);
      }

      @Override
      public void recordLoadSuccess(long var1) {
         this.IIIHHCOHHCHORHHCHCHCOIHIHIHHHO.increment();
         this.IIHHOOOHIIORCHOCROIRHOIRHOCRHO.add(var1);
      }

      @Override
      public void recordLoadException(long var1) {
         this.IHRHIHRCHCICICCOHIHORHOOIIORRO.increment();
         this.IIHHOOOHIIORCHOCROIRHOIRHOCRHO.add(var1);
      }

      @Override
      public void recordEviction() {
         this.CIIRHRIRROOHRCOOIIRRHCCHIRHOHH.increment();
      }

      @Override
      public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR IOCCIIOCCHOCIOOROIHRICCCOCOHCH() {
         return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
            negativeToMaxValue(this.CCRRCHHROHHCCCHRRRORICIIOROIRR.sum()),
            negativeToMaxValue(this.CCCIOOCIRCROHHHOICIOCIOHIHHHIC.sum()),
            negativeToMaxValue(this.IIIHHCOHHCHORHHCHCHCOIHIHIHHHO.sum()),
            negativeToMaxValue(this.IHRHIHRCHCICICCOHIHORHOOIIORRO.sum()),
            negativeToMaxValue(this.IIHHOOOHIIORCHOCROIRHOIRHOCRHO.sum()),
            negativeToMaxValue(this.CIIRHRIRROOHRCOOIIRRHCCHIRHOHH.sum())
         );
      }

      private static long negativeToMaxValue(long var0) {
         return var0 >= 0L ? var0 : Long.MAX_VALUE;
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
      ) {
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = var1.IOCCIIOCCHOCIOOROIHRICCCOCOHCH();
         this.CCRRCHHROHHCCCHRRRORICIIOROIRR.add(var2.hitCount());
         this.CCCIOOCIRCROHHHOICIOCIOHIHHHIC.add(var2.missCount());
         this.IIIHHCOHHCHORHHCHCHCOIHIHIHHHO.add(var2.loadSuccessCount());
         this.IHRHIHRCHCICICCOHIHORHOOIIORRO.add(var2.loadExceptionCount());
         this.IIHHOOOHIIORCHOCROIRHOIRHOCRHO.add(var2.totalLoadTime());
         this.CIIRHRIRROOHRCOOIIRRHCCHIRHOHH.add(var2.evictionCount());
      }
   }
}
