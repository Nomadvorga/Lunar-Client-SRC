package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
class HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V> extends CIHCCCICCIHOORHHIIORCHICRIROCI<R, C, V> implements Serializable {
   @RHCCCOROCRCCHHHOROOIRCIIIIRCHO
   final Map<R, Map<C, V>> CRROIOHHHHRRCHOIHHRRRRICOORRHH;
   @RHCCCOROCRCCHHHOROOIRCIIIIRCHO
   final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<? extends Map<C, V>> HIORRRIIROIHRRRHIOCCHRIICHOCOR;
   @Nullable
   private transient Set<C> columnKeySet;
   @Nullable
   private transient Map<R, Map<C, V>> rowMap;
   private transient HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V>.CCCRIROROCORHRRIIOCIOHRCROIOHH RCIROHOHCHHROHIICIHIHCCOHIIOOI;
   private static final long OHRCIIOOCIOCCROCIHHCIICHICORRR = 0L;

   HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
      Map<R, Map<C, V>> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<? extends Map<C, V>> var2
   ) {
      this.CRROIOHHHHRRCHOIHHRRRRICOORRHH = var1;
      this.HIORRRIIROIHRRRHIOCCHRIICHOCOR = var2;
   }

   @Override
   public boolean contains(@Nullable Object var1, @Nullable Object var2) {
      return var1 != null && var2 != null && super.contains(var1, var2);
   }

   @Override
   public boolean containsColumn(@Nullable Object var1) {
      if (var1 == null) {
         return false;
      } else {
         for (Map var3 : this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values()) {
            if (RRIOHIIROHIROCIHCICIIHRORCCRRC.safeContainsKey(var3, var1)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean containsRow(@Nullable Object var1) {
      return var1 != null && RRIOHIIROHIROCIHCICIIHRORCCRRC.safeContainsKey(this.CRROIOHHHHRRCHOIHHRRRRICOORRHH, var1);
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return var1 != null && super.containsValue(var1);
   }

   @Override
   public V get(@Nullable Object var1, @Nullable Object var2) {
      return var1 != null && var2 != null ? super.get(var1, var2) : null;
   }

   @Override
   public boolean isEmpty() {
      return this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.isEmpty();
   }

   @Override
   public int size() {
      int var1 = 0;

      for (Map var3 : this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values()) {
         var1 += var3.size();
      }

      return var1;
   }

   @Override
   public void clear() {
      this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.clear();
   }

   private Map<C, V> getOrCreate(R var1) {
      Map var2 = this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.get(var1);
      if (var2 == null) {
         var2 = this.HIORRRIIROIHRRRHIOCCHRIICHOCOR.get();
         this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.put((R)var1, var2);
      }

      return var2;
   }

   @CanIgnoreReturnValue
   @Override
   public V put(R var1, C var2, V var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var3
      );
      return this.getOrCreate((R)var1).put((C)var2, (V)var3);
   }

   @CanIgnoreReturnValue
   @Override
   public V remove(@Nullable Object var1, @Nullable Object var2) {
      if (var1 != null && var2 != null) {
         Map var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.CRROIOHHHHRRCHOIHHRRRRICOORRHH, var1);
         if (var3 == null) {
            return null;
         } else {
            Object var4 = var3.remove(var2);
            if (var3.isEmpty()) {
               this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.remove(var1);
            }

            return (V)var4;
         }
      } else {
         return null;
      }
   }

   @CanIgnoreReturnValue
   private Map<R, V> removeColumn(Object var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      Iterator var3 = this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         Object var5 = ((Map)var4.getValue()).remove(var1);
         if (var5 != null) {
            var2.put(var4.getKey(), var5);
            if (((Map)var4.getValue()).isEmpty()) {
               var3.remove();
            }
         }
      }

      return var2;
   }

   private boolean containsMapping(Object var1, Object var2, Object var3) {
      return var3 != null && var3.equals(this.get(var1, var2));
   }

   private boolean removeMapping(Object var1, Object var2, Object var3) {
      if (this.containsMapping(var1, var2, var3)) {
         this.remove(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public Set<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSet() {
      return super.cellSet();
   }

   @Override
   Iterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellIterator() {
      return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   @Override
   Spliterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.flatMap(
         this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.entrySet().spliterator(),
         var0 -> COCRRIIORICRHHIIIIORHRCHRIOCHR.map(
               var0.getValue().entrySet().spliterator(),
               var1 -> ICCIOCIRCHHIIHHHOHIOROOHHROOHO.CRROROCORRCIRRHIIORHICIRIHICIH(var0.getKey(), var1.getKey(), var1.getValue())
            ),
         65,
         (long)this.size()
      );
   }

   @Override
   public Map<C, V> row(R var1) {
      return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.RCOORCCHCORROOCRICIICHHOIOROOI(var1);
   }

   @Override
   public Map<R, V> column(C var1) {
      return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
   }

   @Override
   public Set<R> rowKeySet() {
      return this.rowMap().keySet();
   }

   @Override
   public Set<C> columnKeySet() {
      Set var1 = this.columnKeySet;
      return var1 == null ? (this.columnKeySet = new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH()) : var1;
   }

   Iterator<C> createColumnKeyIterator() {
      return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.ORHIICHHOORORCHROCCICIIICCRHHI();
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   @Override
   public Map<R, Map<C, V>> rowMap() {
      Map var1 = this.rowMap;
      return var1 == null ? (this.rowMap = this.createRowMap()) : var1;
   }

   Map<R, Map<C, V>> createRowMap() {
      return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
   }

   @Override
   public Map<C, Map<R, V>> columnMap() {
      HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = this.RCIROHOHCHHROHIICIHIHCCOHIIOOI;
      return var1 == null ? (this.RCIROHOHCHHROHIICIHIHCCOHIIOOI = new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH()) : var1;
   }

   private class CCCRIROROCORHRRIIOCIOHRCROIOHH extends RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<C, Map<R, V>> {
      private CCCRIROROCORHRRIIOCIOHRCROIOHH() {
      }

      public Map<R, V> get(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsColumn(var1) ? HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.column((C)var1) : null;
      }

      @Override
      public boolean containsKey(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsColumn(var1);
      }

      public Map<R, V> remove(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsColumn(var1) ? HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.removeColumn(var1) : null;
      }

      @Override
      public Set<Entry<C, Map<R, V>>> createEntrySet() {
         return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      public Set<C> keySet() {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.columnKeySet();
      }

      @Override
      Collection<Map<R, V>> createValues() {
         return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      }

      private class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<C, Map<R, V>> {
         OROIHROHIRIOOOCCICOOOICHRCOCHI() {
            super(CCCRIROROCORHRRIIOCIOHRCROIOHH.this);
         }

         @Override
         public boolean remove(Object var1) {
            for (Entry var3 : CCCRIROROCORHRRIIOCIOHRCROIOHH.this.entrySet()) {
               if (((Map)var3.getValue()).equals(var1)) {
                  HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.removeColumn(var3.getKey());
                  return true;
               }
            }

            return false;
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            );
            boolean var2 = false;

            for (Object var4 : RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.columnKeySet().iterator())) {
               if (var1.contains(HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.column((C)var4))) {
                  HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.removeColumn(var4);
                  var2 = true;
               }
            }

            return var2;
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            );
            boolean var2 = false;

            for (Object var4 : RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.columnKeySet().iterator())) {
               if (!var1.contains(HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.column((C)var4))) {
                  HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.removeColumn(var4);
                  var2 = true;
               }
            }

            return var2;
         }
      }

      class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V>.CRRCORCHIOCRROCCCHRORCOORCCRCI<Entry<C, Map<R, V>>> {
         @Override
         public Iterator<Entry<C, Map<R, V>>> iterator() {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.columnKeySet(),
               new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<C, Map<R, V>>(
                  
               ) {
                  public Map<R, V> apply(C var1) {
                     return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.column((C)var1);
                  }
               }
            );
         }

         @Override
         public int size() {
            return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.columnKeySet().size();
         }

         @Override
         public boolean contains(Object var1) {
            if (var1 instanceof Entry) {
               Entry var2 = (Entry)var1;
               if (HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsColumn(var2.getKey())) {
                  Object var3 = var2.getKey();
                  return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.get(var3).equals(var2.getValue());
               }
            }

            return false;
         }

         @Override
         public boolean remove(Object var1) {
            if (this.contains(var1)) {
               Entry var2 = (Entry)var1;
               HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.removeColumn(var2.getKey());
               return true;
            } else {
               return false;
            }
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            );
            return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.removeAllImpl(this, var1.iterator());
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            );
            boolean var2 = false;

            for (Object var4 : RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.columnKeySet().iterator())) {
               if (!var1.contains(RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(var4, HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.column((C)var4)))) {
                  HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.removeColumn(var4);
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   private class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V>.CRRCORCHIOCRROCCCHRORCOORCCRCI<C> {
      private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      }

      @Override
      public Iterator<C> iterator() {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.createColumnKeyIterator();
      }

      @Override
      public int size() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.size(this.iterator());
      }

      @Override
      public boolean remove(Object var1) {
         if (var1 == null) {
            return false;
         } else {
            boolean var2 = false;
            Iterator var3 = HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values().iterator();

            while (var3.hasNext()) {
               Map var4 = (Map)var3.next();
               if (var4.keySet().remove(var1)) {
                  var2 = true;
                  if (var4.isEmpty()) {
                     var3.remove();
                  }
               }
            }

            return var2;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         boolean var2 = false;
         Iterator var3 = HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values().iterator();

         while (var3.hasNext()) {
            Map var4 = (Map)var3.next();
            if (CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.removeAll(var4.keySet().iterator(), var1)) {
               var2 = true;
               if (var4.isEmpty()) {
                  var3.remove();
               }
            }
         }

         return var2;
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         boolean var2 = false;
         Iterator var3 = HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values().iterator();

         while (var3.hasNext()) {
            Map var4 = (Map)var3.next();
            if (var4.keySet().retainAll(var1)) {
               var2 = true;
               if (var4.isEmpty()) {
                  var3.remove();
               }
            }
         }

         return var2;
      }

      @Override
      public boolean contains(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsColumn(var1);
      }
   }

   private abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI<T> extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<T> {
      private CRRCORCHIOCRROCCCHRORCOORCCRCI() {
      }

      @Override
      public boolean isEmpty() {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.isEmpty();
      }

      @Override
      public void clear() {
         HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.clear();
      }
   }

   private class ORHIICHHOORORCHROCCICIIICCRHHI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<C> {
      final Map<C, V> CCOCOCHOIOOHRRRCOORICIRHHHORCC = (Map<C, V>)HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.HIORRRIIROIHRRRHIOCCHRIICHOCOR.get();
      final Iterator<Map<C, V>> ICHICROOHHRHOCIROOROCHHHCHCHCI = HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values().iterator();
      Iterator<Entry<C, V>> entryIterator = CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.HIHHRIOIIHCRRRCOIOCHHIRCHCIOCI();

      private ORHIICHHOORORCHROCCICIIICCRHHI() {
      }

      @Override
      protected C computeNext() {
         while (true) {
            if (this.entryIterator.hasNext()) {
               Entry var1 = this.entryIterator.next();
               if (!this.CCOCOCHOIOOHRRRCOORICIRHHHORCC.containsKey(var1.getKey())) {
                  this.CCOCOCHOIOOHRRRCOORICIRHHHORCC.put((C)var1.getKey(), (V)var1.getValue());
                  return (C)var1.getKey();
               }
            } else {
               if (!this.ICHICROOHHRHOCIROOROCHHHCHCHCI.hasNext()) {
                  return (C)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
               }

               this.entryIterator = this.ICHICROOHHRHOCIROOROCHHHCHCHCI.next().entrySet().iterator();
            }
         }
      }
   }

   private class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<R, V> {
      final C IRROHOCRCIIIRCRORORCIOIOOORCIC;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(C var2) {
         this.IRROHOCRCIIIRCRORORCIOIOOORCIC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            (C)var2
         );
      }

      @Override
      public V put(R var1, V var2) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.put((R)var1, this.IRROHOCRCIIIRCRORORCIOIOOORCIC, (V)var2);
      }

      @Override
      public V get(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.get(var1, this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
      }

      @Override
      public boolean containsKey(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.contains(var1, this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
      }

      @Override
      public V remove(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.remove(var1, this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
      }

      @CanIgnoreReturnValue
      boolean IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<R, V>> var1
      ) {
         boolean var2 = false;
         Iterator var3 = HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            Map var5 = (Map)var4.getValue();
            Object var6 = var5.get(this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
            if (var6 != null && var1.apply(RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(var4.getKey(), var6))) {
               var5.remove(this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
               var2 = true;
               if (var5.isEmpty()) {
                  var3.remove();
               }
            }
         }

         return var2;
      }

      @Override
      Set<Entry<R, V>> createEntrySet() {
         return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      Set<R> createKeySet() {
         return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI();
      }

      @Override
      Collection<V> createValues() {
         return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
      }

      private class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<R, V> {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
            super(OROIHROHIRIOOOCCICOOOICHRCOCHI.this);
         }

         @Override
         public boolean remove(Object var1) {
            return var1 != null
               && OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                  RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.CICCHHOOCIHHOIIORCICIIHCCHRHOI(
                        (V)var1
                     )
                  )
               );
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
               RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var1
                  )
               )
            );
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
               RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                        var1
                     )
                  )
               )
            );
         }
      }

      private class ORHIICHHOORORCHROCCICIIICCRHHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<R, V> {
         ORHIICHHOORORCHROCCICIIICCRHHI() {
            super(OROIHROHIRIOOOCCICOOOICHRCOCHI.this);
         }

         @Override
         public boolean contains(Object var1) {
            return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.contains(var1, OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
         }

         @Override
         public boolean remove(Object var1) {
            return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.remove(var1, OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC) != null;
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
               RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                        var1
                     )
                  )
               )
            );
         }
      }

      private class OROIHROHIRIOOOCCICOOOICHRCOCHI
         extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<Entry<R, V>> {
         final Iterator<Entry<R, Map<C, V>>> HCIRCRHRHOIIIHORORRHOOORRIHOOI = HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH
            .entrySet()
            .iterator();

         private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         }

         protected Entry<R, V> computeNext() {
            while (this.HCIRCRHRHOIIIHORORRHOOORRIHOOI.hasNext()) {
               final Entry var1 = this.HCIRCRHRHOIIIHORORRHOOORRIHOOI.next();
               if (((Map)var1.getValue()).containsKey(OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC)) {
                  class RHCIRCIHHHIORORHORCHCOIHCRHRHR
                     extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<R, V> {
                     @Override
                     public R getKey() {
                        return (R)var1.getKey();
                     }

                     @Override
                     public V getValue() {
                        return (V)((Map)var1.getValue()).get(OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
                     }

                     @Override
                     public V setValue(V var1x) {
                        return (V)((Map)var1.getValue())
                           .put(
                              OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC,
                              com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                                 (V)var1x
                              )
                           );
                     }
                  }

                  return new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
               }
            }

            return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
         }
      }

      private class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<Entry<R, V>> {
         private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         }

         @Override
         public Iterator<Entry<R, V>> iterator() {
            return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI();
         }

         @Override
         public int size() {
            int var1 = 0;

            for (Map var3 : HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.values()) {
               if (var3.containsKey(OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC)) {
                  var1++;
               }
            }

            return var1;
         }

         @Override
         public boolean isEmpty() {
            return !HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsColumn(OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC);
         }

         @Override
         public void clear() {
            OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.COHOIOHOCHCCIROCCCCRCHOHHHRCRO()
            );
         }

         @Override
         public boolean contains(Object var1) {
            if (var1 instanceof Entry) {
               Entry var2 = (Entry)var1;
               return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsMapping(
                  var2.getKey(), OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC, var2.getValue()
               );
            } else {
               return false;
            }
         }

         @Override
         public boolean remove(Object var1) {
            if (var1 instanceof Entry) {
               Entry var2 = (Entry)var1;
               return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.removeMapping(
                  var2.getKey(), OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRROHOCRCIIIRCRORORCIOIOOORCIC, var2.getValue()
               );
            } else {
               return false;
            }
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var1
                  )
               )
            );
         }
      }
   }

   class RCOORCCHCORROOCRICIICHHOIOROOI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.OOIOHIROHHHOCIRHHIIIRROOOCHOCR<C, V> {
      final R OIIHHHOCHOCHCCRHICCIROHRORHHIC;
      @Nullable
      Map<C, V> backingRowMap;

      RCOORCCHCORROOCRICIICHHOIOROOI(R var2) {
         this.OIIHHHOCHOCHCCRHICCIROHRORHHIC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            (R)var2
         );
      }

      Map<C, V> backingRowMap() {
         return this.backingRowMap != null
               && (
                  !this.backingRowMap.isEmpty()
                     || !HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.containsKey(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC)
               )
            ? this.backingRowMap
            : (this.backingRowMap = this.computeBackingRowMap());
      }

      Map<C, V> computeBackingRowMap() {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.get(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC);
      }

      void maintainEmptyInvariant() {
         if (this.backingRowMap() != null && this.backingRowMap.isEmpty()) {
            HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.remove(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC);
            this.backingRowMap = null;
         }
      }

      @Override
      public boolean containsKey(Object var1) {
         Map var2 = this.backingRowMap();
         return var1 != null && var2 != null && RRIOHIIROHIROCIHCICIIHRORCCRRC.safeContainsKey(var2, var1);
      }

      @Override
      public V get(Object var1) {
         Map var2 = this.backingRowMap();
         return var1 != null && var2 != null ? RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(var2, var1) : null;
      }

      @Override
      public V put(C var1, V var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
         return this.backingRowMap != null && !this.backingRowMap.isEmpty()
            ? this.backingRowMap.put((C)var1, (V)var2)
            : HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.put(this.OIIHHHOCHOCHCCRHICCIROHRORHHIC, (C)var1, (V)var2);
      }

      @Override
      public V remove(Object var1) {
         Map var2 = this.backingRowMap();
         if (var2 == null) {
            return null;
         } else {
            Object var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeRemove(var2, var1);
            this.maintainEmptyInvariant();
            return (V)var3;
         }
      }

      @Override
      public void clear() {
         Map var1 = this.backingRowMap();
         if (var1 != null) {
            var1.clear();
         }

         this.maintainEmptyInvariant();
      }

      @Override
      public int size() {
         Map var1 = this.backingRowMap();
         return var1 == null ? 0 : var1.size();
      }

      @Override
      Iterator<Entry<C, V>> entryIterator() {
         Map var1 = this.backingRowMap();
         if (var1 == null) {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.emptyModifiableIterator();
         } else {
            final Iterator var2 = var1.entrySet().iterator();
            return new Iterator<Entry<C, V>>() {
               @Override
               public boolean hasNext() {
                  return var2.hasNext();
               }

               public Entry<C, V> next() {
                  return RCOORCCHCORROOCRICIICHHOIOROOI.this.wrapEntry((Entry<C, V>)var2.next());
               }

               @Override
               public void remove() {
                  var2.remove();
                  RCOORCCHCORROOCRICIICHHOIOROOI.this.maintainEmptyInvariant();
               }
            };
         }
      }

      @Override
      Spliterator<Entry<C, V>> entrySpliterator() {
         Map var1 = this.backingRowMap();
         return var1 == null ? Spliterators.emptySpliterator() : COCRRIIORICRHHIIIIORHRCHRIOCHR.map(var1.entrySet().spliterator(), this::wrapEntry);
      }

      Entry<C, V> wrapEntry(final Entry<C, V> var1) {
         return new CICIRIHIHICHRCICCCHORCIHCORROO<C, V>() {
            @Override
            protected Entry<C, V> delegate() {
               return var1;
            }

            @Override
            public V setValue(V var1x) {
               return (V)super.setValue(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                     (V)var1x
                  )
               );
            }

            @Override
            public boolean equals(Object var1x) {
               return this.standardEquals(var1x);
            }
         };
      }
   }

   private class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Iterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> {
      final Iterator<Entry<R, Map<C, V>>> CIHIIRIRRHOIIHHICCIOOIHOHOORCI = HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH
         .entrySet()
         .iterator();
      @Nullable
      Entry<R, Map<C, V>> rowEntry;
      Iterator<Entry<C, V>> columnIterator = CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.emptyModifiableIterator();

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      public boolean hasNext() {
         return this.CIHIIRIRRHOIIHHICCIOOIHOHOORCI.hasNext() || this.columnIterator.hasNext();
      }

      public OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V> OROHIIIIHIIOIRHCOOIIOHICOIIROC() {
         if (!this.columnIterator.hasNext()) {
            this.rowEntry = this.CIHIIRIRRHOIIHHICCIOOIHOHOORCI.next();
            this.columnIterator = this.rowEntry.getValue().entrySet().iterator();
         }

         Entry var1 = this.columnIterator.next();
         return ICCIOCIRCHHIIHHHOHIOROOHHROOHO.CRROROCORRCIRRHIIORHICIRIHICIH(this.rowEntry.getKey(), (C)var1.getKey(), (V)var1.getValue());
      }

      @Override
      public void remove() {
         this.columnIterator.remove();
         if (this.rowEntry.getValue().isEmpty()) {
            this.CIHIIRIRRHOIIHHICCIOOIHOHOORCI.remove();
            this.rowEntry = null;
         }
      }
   }

   class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<R, Map<C, V>> {
      @Override
      public boolean containsKey(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsRow(var1);
      }

      public Map<C, V> get(Object var1) {
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.containsRow(var1) ? HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.row((R)var1) : null;
      }

      public Map<C, V> remove(Object var1) {
         return var1 == null ? null : HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.remove(var1);
      }

      @Override
      protected Set<Entry<R, Map<C, V>>> createEntrySet() {
         return new HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V>.CRRCORCHIOCRROCCCHRORCOORCCRCI<Entry<R, Map<C, V>>> {
         @Override
         public Iterator<Entry<R, Map<C, V>>> iterator() {
            return RRIOHIIROHIROCIHCICIIHRORCCRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.keySet(),
               new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<R, Map<C, V>>(
                  
               ) {
                  public Map<C, V> apply(R var1) {
                     return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.row((R)var1);
                  }
               }
            );
         }

         @Override
         public int size() {
            return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.size();
         }

         @Override
         public boolean contains(Object var1) {
            if (!(var1 instanceof Entry)) {
               return false;
            } else {
               Entry var2 = (Entry)var1;
               return var2.getKey() != null
                  && var2.getValue() instanceof Map
                  && HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.entrySet(), var2);
            }
         }

         @Override
         public boolean remove(Object var1) {
            if (!(var1 instanceof Entry)) {
               return false;
            } else {
               Entry var2 = (Entry)var1;
               return var2.getKey() != null
                  && var2.getValue() instanceof Map
                  && HIHCCOCHOIOOHRIORIHHHCIIHRHIRH.this.CRROIOHHHHRRCHOIHHRRRRICOORRHH.entrySet().remove(var2);
            }
         }
      }
   }
}
