package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
public class HIHORHCOOHICHOIOORCRCIRRRRHIOI<R, C, V> extends CORIHOICIHRRCRRHHRROHCICCHRRCC<R, C, V> {
   private final Comparator<? super C> COOIHCIHCHOCOIHRCOHRRCCRRIICOC;
   private static final long OHICHOIHRIRHCCIHRIOHOCCIRHIHRI = 0L;

   public static <R extends Comparable, C extends Comparable, V> HIHORHCOOHICHOIOORCRCIRRRRHIOI<R, C, V> CICIOCROIOCOOCOHHOICIRHROHOOCC() {
      return new HIHORHCOOHICHOIOORCRCIRRRRHIOI<>(
         RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI()
      );
   }

   public static <R, C, V> HIHORHCOOHICHOIOORCRCIRRRRHIOI<R, C, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Comparator<? super R> var0, Comparator<? super C> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new HIHORHCOOHICHOIOORCRCIRRRRHIOI<>(var0, var1);
   }

   public static <R, C, V> HIHORHCOOHICHOIOORCRCIRRRRHIOI<R, C, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(HIHORHCOOHICHOIOORCRCIRRRRHIOI<R, C, ? extends V> var0) {
      HIHORHCOOHICHOIOORCRCIRRRRHIOI var1 = new HIHORHCOOHICHOIOORCRCIRRRRHIOI(var0.rowComparator(), var0.columnComparator());
      var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
      return var1;
   }

   HIHORHCOOHICHOIOORCRCIRRRRHIOI(Comparator<? super R> var1, Comparator<? super C> var2) {
      super(new TreeMap<>(var1), new HIHORHCOOHICHOIOORCRCIRRRRHIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var2));
      this.COOIHCIHCHOCOIHRCOHRRCCRRIICOC = var2;
   }

   @Deprecated
   public Comparator<? super R> rowComparator() {
      return this.rowKeySet().comparator();
   }

   @Deprecated
   public Comparator<? super C> columnComparator() {
      return this.COOIHCIHCHOCOIHRCOHRRCCRRIICOC;
   }

   public SortedMap<C, V> row(R var1) {
      return new HIHORHCOOHICHOIOORCRCIRRRRHIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
   }

   @Override
   public SortedSet<R> rowKeySet() {
      return super.rowKeySet();
   }

   @Override
   public SortedMap<R, Map<C, V>> rowMap() {
      return super.rowMap();
   }

   @Override
   Iterator<C> createColumnKeyIterator() {
      final Comparator var1 = this.columnComparator();
      final HIIRRCRRCIICRRIRICCOHRROHIOICO var2 = CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values(),
            new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Map<C, V>, Iterator<C>>(
               
            ) {
               public Iterator<C> apply(Map<C, V> var1) {
                  return var1.keySet().iterator();
               }
            }
         ),
         var1
      );
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<C>(
         
      ) {
         @Nullable
         C lastValue;

         @Override
         protected C computeNext() {
            while (var2.hasNext()) {
               Object var1x = var2.next();
               boolean var2x = this.lastValue != null && var1.compare(var1x, this.lastValue) == 0;
               if (!var2x) {
                  this.lastValue = (C)var1x;
                  return this.lastValue;
               }
            }

            this.lastValue = null;
            return (C)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
         }
      };
   }

   private class OROIHROHIRIOOOCCICOOOICHRCOCHI extends HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V>.RCOORCCHCORROOCRICIICHHOIOROOI implements SortedMap<C, V> {
      @Nullable
      final C IORCCCICCIOHCCIROHORICCHIIICRI;
      @Nullable
      final C HCIRIRIHHIOCIHORCOHOOHRIICIHCC;
      @Nullable
      transient SortedMap<C, V> wholeRow;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(R var2) {
         this(var2, null, null);
      }

      OROIHROHIRIOOOCCICOOOICHRCOCHI(R var2, @Nullable C var3, @Nullable C var4) {
         super(var2);
         this.IORCCCICCIOHCCIROHORICCHIIICRI = (C)var3;
         this.HCIRIRIHHIOCIHORCOHOOHRIICIHCC = (C)var4;
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var3 == null || var4 == null || this.compare(var3, var4) <= 0
         );
      }

      public SortedSet<C> keySet() {
         return new RRIOHIIROHIROCIHCICIIHRORCCRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH<>(this);
      }

      @Override
      public Comparator<? super C> comparator() {
         return HIHORHCOOHICHOIOORCRCIRRRRHIOI.this.columnComparator();
      }

      int compare(Object var1, Object var2) {
         Comparator var3 = this.comparator();
         return var3.compare(var1, var2);
      }

      boolean rangeContains(@Nullable Object var1) {
         return var1 != null
            && (this.IORCCCICCIOHCCIROHORICCHIIICRI == null || this.compare(this.IORCCCICCIOHCCIROHORICCHIIICRI, var1) <= 0)
            && (this.HCIRIRIHHIOCIHORCOHOOHRIICIHCC == null || this.compare(this.HCIRIRIHHIOCIHORCOHOOHRIICIHCC, var1) > 0);
      }

      @Override
      public SortedMap<C, V> subMap(C var1, C var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.rangeContains(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                     var1
                  )
               )
               && this.rangeContains(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                     var2
                  )
               )
         );
         return HIHORHCOOHICHOIOORCRCIRRRRHIOI.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC, var1, var2);
      }

      @Override
      public SortedMap<C, V> headMap(C var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.rangeContains(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            )
         );
         return HIHORHCOOHICHOIOORCRCIRRRRHIOI.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.OIIHHHOCHOCHCCRHICCIROHRORHHIC, this.IORCCCICCIOHCCIROHORICCHIIICRI, var1
         );
      }

      @Override
      public SortedMap<C, V> tailMap(C var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.rangeContains(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            )
         );
         return HIHORHCOOHICHOIOORCRCIRRRRHIOI.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.OIIHHHOCHOCHCCRHICCIROHRORHHIC, var1, this.HCIRIRIHHIOCIHORCOHOOHRIICIHCC
         );
      }

      @Override
      public C firstKey() {
         SortedMap var1 = this.backingRowMap();
         if (var1 == null) {
            throw new NoSuchElementException();
         } else {
            return (C)this.backingRowMap().firstKey();
         }
      }

      @Override
      public C lastKey() {
         SortedMap var1 = this.backingRowMap();
         if (var1 == null) {
            throw new NoSuchElementException();
         } else {
            return (C)this.backingRowMap().lastKey();
         }
      }

      SortedMap<C, V> wholeRow() {
         if (this.wholeRow == null
            || this.wholeRow.isEmpty() && HIHORHCOOHICHOIOORCRCIRRRRHIOI.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.containsKey(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC)) {
            this.wholeRow = (SortedMap<C, V>)HIHORHCOOHICHOIOORCRCIRRRRHIOI.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.get(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC);
         }

         return this.wholeRow;
      }

      SortedMap<C, V> backingRowMap() {
         return (SortedMap<C, V>)super.backingRowMap();
      }

      SortedMap<C, V> computeBackingRowMap() {
         SortedMap var1 = this.wholeRow();
         if (var1 != null) {
            if (this.IORCCCICCIOHCCIROHORICCHIIICRI != null) {
               var1 = var1.tailMap(this.IORCCCICCIOHCCIROHORICCHIIICRI);
            }

            if (this.HCIRIRIHHIOCIHORCOHOOHRIICIHCC != null) {
               var1 = var1.headMap(this.HCIRIRIHHIOCIHORCOHOOHRIICIHCC);
            }

            return var1;
         } else {
            return null;
         }
      }

      @Override
      void maintainEmptyInvariant() {
         if (this.wholeRow() != null && this.wholeRow.isEmpty()) {
            HIHORHCOOHICHOIOORCRCIRRRRHIOI.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.remove(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC);
            this.wholeRow = null;
            this.backingRowMap = null;
         }
      }

      @Override
      public boolean containsKey(Object var1) {
         return this.rangeContains(var1) && super.containsKey(var1);
      }

      @Override
      public V put(C var1, V var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.rangeContains(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            )
         );
         return (V)super.put(var1, (V)var2);
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<C, V>
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<TreeMap<C, V>>,
      Serializable {
      final Comparator<? super C> CCHHICHCCOCRROORHHROROROORICHC;
      private static final long CCIOHCCHIHIRRCIOOIIHHRCOCIIHCI = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Comparator<? super C> var1) {
         this.CCHHICHCCOCRROORHHROROROORICHC = var1;
      }

      public TreeMap<C, V> get() {
         return new TreeMap<>(this.CCHHICHCCOCRROORHHROROROORICHC);
      }
   }
}
