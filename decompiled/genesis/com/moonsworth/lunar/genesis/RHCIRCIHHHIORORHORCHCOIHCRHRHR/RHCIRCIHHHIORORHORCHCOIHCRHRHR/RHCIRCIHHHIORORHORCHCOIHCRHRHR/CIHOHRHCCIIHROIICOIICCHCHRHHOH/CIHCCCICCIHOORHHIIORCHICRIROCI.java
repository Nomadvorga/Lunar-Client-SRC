package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class CIHCCCICCIHOORHHIIORCHICRIROCI<R, C, V> implements OOCCHCHCHICHHCOORHRCOIRIOIORHR<R, C, V> {
   @LazyInit
   @Nullable
   private transient Set<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSet;
   @LazyInit
   @Nullable
   private transient Collection<V> values;

   @Override
   public boolean containsRow(@Nullable Object var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.safeContainsKey(this.rowMap(), var1);
   }

   @Override
   public boolean containsColumn(@Nullable Object var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.safeContainsKey(this.columnMap(), var1);
   }

   @Override
   public Set<R> rowKeySet() {
      return this.rowMap().keySet();
   }

   @Override
   public Set<C> columnKeySet() {
      return this.columnMap().keySet();
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      for (Map var3 : this.rowMap().values()) {
         if (var3.containsValue(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean contains(@Nullable Object var1, @Nullable Object var2) {
      Map var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.rowMap(), var1);
      return var3 != null && RRIOHIIROHIROCIHCICIIHRORCCRRC.safeContainsKey(var3, var2);
   }

   @Override
   public V get(@Nullable Object var1, @Nullable Object var2) {
      Map var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.rowMap(), var1);
      return var3 == null ? null : RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(var3, var2);
   }

   @Override
   public boolean isEmpty() {
      return this.size() == 0;
   }

   @Override
   public void clear() {
      CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(this.cellSet().iterator());
   }

   @CanIgnoreReturnValue
   @Override
   public V remove(@Nullable Object var1, @Nullable Object var2) {
      Map var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.rowMap(), var1);
      return var3 == null ? null : RRIOHIIROHIROCIHCICIIHRORCCRRC.safeRemove(var3, var2);
   }

   @CanIgnoreReturnValue
   @Override
   public V put(R var1, C var2, V var3) {
      return this.row((R)var1).put((C)var2, (V)var3);
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCCHCHCHICHHCOORHRCOIRIOIORHR<? extends R, ? extends C, ? extends V> var1) {
      for (OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 : var1.cellSet()) {
         this.put((R)var3.getRowKey(), (C)var3.getColumnKey(), (V)var3.getValue());
      }
   }

   @Override
   public Set<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSet() {
      Set var1 = this.cellSet;
      return var1 == null ? (this.cellSet = this.createCellSet()) : var1;
   }

   Set<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> createCellSet() {
      return new CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   abstract Iterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellIterator();

   abstract Spliterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSpliterator();

   @Override
   public Collection<V> values() {
      Collection var1 = this.values;
      return var1 == null ? (this.values = this.createValues()) : var1;
   }

   Collection<V> createValues() {
      return new CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI();
   }

   Iterator<V> valuesIterator() {
      return new IIHRORROCCCIOOHICIHRRROIIIOIOC<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>, V>(this.cellSet().iterator()) {
         V RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V> var1) {
            return (V)var1.getValue();
         }
      };
   }

   Spliterator<V> valuesSpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(this.cellSpliterator(), OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR::getValue);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return ICCIOCIRCHHIIHHHOHIOROOHHROOHO.OROIHROHIRIOOOCCICOOOICHRCOCHI(this, var1);
   }

   @Override
   public int hashCode() {
      return this.cellSet().hashCode();
   }

   @Override
   public String toString() {
      return this.rowMap().toString();
   }

   class OROIHROHIRIOOOCCICOOOICHRCOCHI extends AbstractCollection<V> {
      @Override
      public Iterator<V> iterator() {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.this.valuesIterator();
      }

      @Override
      public Spliterator<V> spliterator() {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.this.valuesSpliterator();
      }

      @Override
      public boolean contains(Object var1) {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.this.containsValue(var1);
      }

      @Override
      public void clear() {
         CIHCCCICCIHOORHHIIORCHICRIROCI.this.clear();
      }

      @Override
      public int size() {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.this.size();
      }
   }

   class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractSet<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> {
      @Override
      public boolean contains(Object var1) {
         if (!(var1 instanceof OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)) {
            return false;
         } else {
            OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            Map var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(CIHCCCICCIHOORHHIIORCHICRIROCI.this.rowMap(), var2.getRowKey());
            return var3 != null
               && HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(
                  var3.entrySet(), RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(var2.getColumnKey(), var2.getValue())
               );
         }
      }

      @Override
      public boolean remove(@Nullable Object var1) {
         if (!(var1 instanceof OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)) {
            return false;
         } else {
            OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            Map var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(CIHCCCICCIHOORHHIIORCHICRIROCI.this.rowMap(), var2.getRowKey());
            return var3 != null
               && HCCOHCHROCCHIOOHCORCHCOORICRIO.safeRemove(
                  var3.entrySet(), RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(var2.getColumnKey(), var2.getValue())
               );
         }
      }

      @Override
      public void clear() {
         CIHCCCICCIHOORHHIIORCHICRIROCI.this.clear();
      }

      @Override
      public Iterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> iterator() {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.this.cellIterator();
      }

      @Override
      public Spliterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> spliterator() {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.this.cellSpliterator();
      }

      @Override
      public int size() {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.this.size();
      }
   }
}
