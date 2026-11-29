package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
class CORIHOICIHRRCRRHHRROHCICCHRRCC<R, C, V> extends HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V> implements RHRCOIOIHCOCRCIORROCCOCRIRHCIH<R, C, V> {
   private static final long CCOORHCCOORHCHCOOHRRRHCCCOROII = 0L;

   CORIHOICIHRRCRRHHRROHCICCHRRCC(
      SortedMap<R, Map<C, V>> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<? extends Map<C, V>> var2
   ) {
      super(var1, var2);
   }

   private SortedMap<R, Map<C, V>> sortedBackingMap() {
      return (SortedMap<R, Map<C, V>>)this.CRROIOHHHHRRCHOIHHRRRRICOORRHH;
   }

   @Override
   public SortedSet<R> rowKeySet() {
      return (SortedSet<R>)this.rowMap().keySet();
   }

   @Override
   public SortedMap<R, Map<C, V>> rowMap() {
      return (SortedMap<R, Map<C, V>>)super.rowMap();
   }

   SortedMap<R, Map<C, V>> createRowMap() {
      return new CORIHOICIHRRCRRHHRROHCICCHRRCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   private class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      extends HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
      implements SortedMap<R, Map<C, V>> {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      public SortedSet<R> keySet() {
         return (SortedSet<R>)super.keySet();
      }

      SortedSet<R> createKeySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH<>(this);
      }

      @Override
      public Comparator<? super R> comparator() {
         return CORIHOICIHRRCRRHHRROHCICCHRRCC.this.sortedBackingMap().comparator();
      }

      @Override
      public R firstKey() {
         return CORIHOICIHRRCRRHHRROHCICCHRRCC.this.sortedBackingMap().firstKey();
      }

      @Override
      public R lastKey() {
         return CORIHOICIHRRCRRHHRROHCICCHRRCC.this.sortedBackingMap().lastKey();
      }

      @Override
      public SortedMap<R, Map<C, V>> headMap(R var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return new CORIHOICIHRRCRRHHRROHCICCHRRCC<>(
               CORIHOICIHRRCRRHHRROHCICCHRRCC.this.sortedBackingMap().headMap((R)var1), CORIHOICIHRRCRRHHRROHCICCHRRCC.this.HIORRRIIROIHRRRHIOCCHRIICHOCOR
            )
            .rowMap();
      }

      @Override
      public SortedMap<R, Map<C, V>> subMap(R var1, R var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
         return new CORIHOICIHRRCRRHHRROHCICCHRRCC<>(
               CORIHOICIHRRCRRHHRROHCICCHRRCC.this.sortedBackingMap().subMap((R)var1, (R)var2),
               CORIHOICIHRRCRRHHRROHCICCHRRCC.this.HIORRRIIROIHRRRHIOCCHRIICHOCOR
            )
            .rowMap();
      }

      @Override
      public SortedMap<R, Map<C, V>> tailMap(R var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return new CORIHOICIHRRCRRHHRROHCICCHRRCC<>(
               CORIHOICIHRRCRRHHRROHCICCHRRCC.this.sortedBackingMap().tailMap((R)var1), CORIHOICIHRRCRRHHRROHCICCHRRCC.this.HIORRRIIROIHRRRHIOCCHRIICHOCOR
            )
            .rowMap();
      }
   }
}
