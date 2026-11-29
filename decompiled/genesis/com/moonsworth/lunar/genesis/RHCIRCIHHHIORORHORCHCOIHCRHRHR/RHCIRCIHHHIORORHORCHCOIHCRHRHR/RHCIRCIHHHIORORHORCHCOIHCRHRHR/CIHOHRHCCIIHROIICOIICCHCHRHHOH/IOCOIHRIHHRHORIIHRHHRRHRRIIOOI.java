package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
class IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V> extends AbstractMap<K, V> implements Serializable {
   private static final Object OOICIOHRHRHRHOHHHOHHRHRCHCHCOH = new Object();
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static final double RRCHIOIRCRHOOOCRRICIORCOIIRHOO = 0.001;
   private static final int CRRIHHOHHOCOORIOOIIOCOICOHRROO = 9;
   @Nullable
   private transient Object table;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   @Nullable
   transient int[] entries;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   @Nullable
   transient Object[] keys;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   @Nullable
   transient Object[] values;
   private transient int metadata;
   private transient int size;
   @Nullable
   private transient Set<K> keySetView;
   @Nullable
   private transient Set<Entry<K, V>> entrySetView;
   @Nullable
   private transient Collection<V> valuesView;

   public static <K, V> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V> RRCIIOHCRCIIHHCICRCHHCRHHRIRCC() {
      return new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<>();
   }

   public static <K, V> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V> ROCHHIHRIHRRCCIHOHORHROHHOCOOO(int var0) {
      return new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<>(var0);
   }

   IOCOIHRIHHRHORIIHRHHRRHRRIIOOI() {
      this.init(3);
   }

   IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(int var1) {
      this.init(var1);
   }

   void init(int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 >= 0, "Expected size must be >= 0"
      );
      this.metadata = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.constrainToRange(
         var1, 1, 1073741823
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   boolean needsAllocArrays() {
      return this.table == null;
   }

   @CanIgnoreReturnValue
   int allocArrays() {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         this.needsAllocArrays(), "Arrays already allocated"
      );
      int var1 = this.metadata;
      int var2 = COIIHHICRRRHRRCHHOIIORHHICIOOO.tableSize(var1);
      this.table = COIIHHICRRRHRRCHHOIIORHHICIOOO.createTable(var2);
      this.setHashTableMask(var2 - 1);
      this.entries = new int[var1];
      this.keys = new Object[var1];
      this.values = new Object[var1];
      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   @Nullable
   Map<K, V> delegateOrNull() {
      return this.table instanceof Map ? (Map)this.table : null;
   }

   Map<K, V> createHashFloodingResistantDelegate(int var1) {
      return new LinkedHashMap<>(var1, 1.0F);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   @CanIgnoreReturnValue
   Map<K, V> convertToHashFloodingResistantImplementation() {
      Map var1 = this.createHashFloodingResistantDelegate(this.hashTableMask() + 1);

      for (int var2 = this.firstEntryIndex(); var2 >= 0; var2 = this.getSuccessor(var2)) {
         var1.put(this.keys[var2], this.values[var2]);
      }

      this.table = var1;
      this.entries = null;
      this.keys = null;
      this.values = null;
      this.incrementModCount();
      return var1;
   }

   private void setHashTableMask(int var1) {
      int var2 = 32 - Integer.numberOfLeadingZeros(var1);
      this.metadata = COIIHHICRRRHRRCHHOIIORHHICIOOO.maskCombine(this.metadata, var2, 31);
   }

   private int hashTableMask() {
      return (1 << (this.metadata & 31)) - 1;
   }

   void incrementModCount() {
      this.metadata += 32;
   }

   void accessEntry(int var1) {
   }

   @CanIgnoreReturnValue
   @Override
   public V put(K var1, V var2) {
      if (this.needsAllocArrays()) {
         this.allocArrays();
      }

      Map var3 = this.delegateOrNull();
      if (var3 != null) {
         return (V)var3.put(var1, var2);
      } else {
         int[] var4 = this.entries;
         Object[] var5 = this.keys;
         Object[] var6 = this.values;
         int var7 = this.size;
         int var8 = var7 + 1;
         int var9 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smearedHash(var1);
         int var10 = this.hashTableMask();
         int var11 = var9 & var10;
         int var12 = COIIHHICRRRHRRCHHOIIORHHICIOOO.tableGet(this.table, var11);
         if (var12 == 0) {
            if (var8 > var10) {
               var10 = this.resizeTable(var10, COIIHHICRRRHRRCHHOIIORHHICIOOO.newCapacity(var10), var9, var7);
            } else {
               COIIHHICRRRHRRCHHOIIORHHICIOOO.tableSet(this.table, var11, var7 + 1);
            }
         } else {
            int var15 = COIIHHICRRRHRRCHHOIIORHHICIOOO.getHashPrefix(var9, var10);
            int var16 = 0;

            int var13;
            int var14;
            do {
               var13 = var12 - 1;
               var14 = var4[var13];
               if (COIIHHICRRRHRRCHHOIIORHHICIOOO.getHashPrefix(var14, var10) == var15
                  && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                     var1, var5[var13]
                  )) {
                  Object var17 = var6[var13];
                  var6[var13] = var2;
                  this.accessEntry(var13);
                  return (V)var17;
               }

               var12 = COIIHHICRRRHRRCHHOIIORHHICIOOO.getNext(var14, var10);
               var16++;
            } while (var12 != 0);

            if (var16 >= 9) {
               return this.convertToHashFloodingResistantImplementation().put((K)var1, (V)var2);
            }

            if (var8 > var10) {
               var10 = this.resizeTable(var10, COIIHHICRRRHRRCHHOIIORHHICIOOO.newCapacity(var10), var9, var7);
            } else {
               var4[var13] = COIIHHICRRRHRRCHHOIIORHHICIOOO.maskCombine(var14, var7 + 1, var10);
            }
         }

         this.resizeMeMaybe(var8);
         this.insertEntry(var7, (K)var1, (V)var2, var9, var10);
         this.size = var8;
         this.incrementModCount();
         return null;
      }
   }

   void insertEntry(int var1, @Nullable K var2, @Nullable V var3, int var4, int var5) {
      this.entries[var1] = COIIHHICRRRHRRCHHOIIORHHICIOOO.maskCombine(var4, 0, var5);
      this.keys[var1] = var2;
      this.values[var1] = var3;
   }

   private void resizeMeMaybe(int var1) {
      int var2 = this.entries.length;
      if (var1 > var2) {
         int var3 = Math.min(1073741823, var2 + Math.max(1, var2 >>> 1) | 1);
         if (var3 != var2) {
            this.resizeEntries(var3);
         }
      }
   }

   void resizeEntries(int var1) {
      this.entries = Arrays.copyOf(this.entries, var1);
      this.keys = Arrays.copyOf(this.keys, var1);
      this.values = Arrays.copyOf(this.values, var1);
   }

   @CanIgnoreReturnValue
   private int resizeTable(int var1, int var2, int var3, int var4) {
      Object var5 = COIIHHICRRRHRRCHHOIIORHHICIOOO.createTable(var2);
      int var6 = var2 - 1;
      if (var4 != 0) {
         COIIHHICRRRHRRCHHOIIORHHICIOOO.tableSet(var5, var3 & var6, var4 + 1);
      }

      Object var7 = this.table;
      int[] var8 = this.entries;

      for (int var9 = 0; var9 <= var1; var9++) {
         int var10 = COIIHHICRRRHRRCHHOIIORHHICIOOO.tableGet(var7, var9);

         while (var10 != 0) {
            int var11 = var10 - 1;
            int var12 = var8[var11];
            int var13 = COIIHHICRRRHRRCHHOIIORHHICIOOO.getHashPrefix(var12, var1) | var9;
            int var14 = var13 & var6;
            int var15 = COIIHHICRRRHRRCHHOIIORHHICIOOO.tableGet(var5, var14);
            COIIHHICRRRHRRCHHOIIORHHICIOOO.tableSet(var5, var14, var10);
            var8[var11] = COIIHHICRRRHRRCHHOIIORHHICIOOO.maskCombine(var13, var15, var6);
            var10 = COIIHHICRRRHRRCHHOIIORHHICIOOO.getNext(var12, var1);
         }
      }

      this.table = var5;
      this.setHashTableMask(var6);
      return var6;
   }

   private int indexOf(@Nullable Object var1) {
      if (this.needsAllocArrays()) {
         return -1;
      } else {
         int var2 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smearedHash(var1);
         int var3 = this.hashTableMask();
         int var4 = COIIHHICRRRHRRCHHOIIORHHICIOOO.tableGet(this.table, var2 & var3);
         if (var4 == 0) {
            return -1;
         } else {
            int var5 = COIIHHICRRRHRRCHHOIIORHHICIOOO.getHashPrefix(var2, var3);

            do {
               int var6 = var4 - 1;
               int var7 = this.entries[var6];
               if (COIIHHICRRRHRRCHHOIIORHHICIOOO.getHashPrefix(var7, var3) == var5
                  && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                     var1, this.keys[var6]
                  )) {
                  return var6;
               }

               var4 = COIIHHICRRRHRRCHHOIIORHHICIOOO.getNext(var7, var3);
            } while (var4 != 0);

            return -1;
         }
      }
   }

   @Override
   public boolean containsKey(Object var1) {
      Map var2 = this.delegateOrNull();
      return var2 != null ? var2.containsKey(var1) : this.indexOf(var1) != -1;
   }

   @Override
   public V get(Object var1) {
      Map var2 = this.delegateOrNull();
      if (var2 != null) {
         return (V)var2.get(var1);
      } else {
         int var3 = this.indexOf(var1);
         if (var3 == -1) {
            return null;
         } else {
            this.accessEntry(var3);
            return (V)this.values[var3];
         }
      }
   }

   @CanIgnoreReturnValue
   @Override
   public V remove(Object var1) {
      Map var2 = this.delegateOrNull();
      if (var2 != null) {
         return (V)var2.remove(var1);
      } else {
         Object var3 = this.removeHelper(var1);
         return (V)(var3 == OOICIOHRHRHRHOHHHOHHRHRCHCHCOH ? null : var3);
      }
   }

   private Object removeHelper(Object var1) {
      if (this.needsAllocArrays()) {
         return OOICIOHRHRHRHOHHHOHHRHRCHCHCOH;
      } else {
         int var2 = this.hashTableMask();
         int var3 = COIIHHICRRRHRRCHHOIIORHHICIOOO.remove(var1, null, var2, this.table, this.entries, this.keys, null);
         if (var3 == -1) {
            return OOICIOHRHRHRHOHHHOHHRHRCHCHCOH;
         } else {
            Object var4 = this.values[var3];
            this.moveLastEntry(var3, var2);
            this.size--;
            this.incrementModCount();
            return var4;
         }
      }
   }

   void moveLastEntry(int var1, int var2) {
      int var3 = this.size() - 1;
      if (var1 < var3) {
         Object var4 = this.keys[var3];
         this.keys[var1] = var4;
         this.values[var1] = this.values[var3];
         this.keys[var3] = null;
         this.values[var3] = null;
         this.entries[var1] = this.entries[var3];
         this.entries[var3] = 0;
         int var5 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smearedHash(var4) & var2;
         int var6 = COIIHHICRRRHRRCHHOIIORHHICIOOO.tableGet(this.table, var5);
         int var7 = var3 + 1;
         if (var6 == var7) {
            COIIHHICRRRHRRCHHOIIORHHICIOOO.tableSet(this.table, var5, var1 + 1);
         } else {
            int var8;
            int var9;
            do {
               var8 = var6 - 1;
               var9 = this.entries[var8];
               var6 = COIIHHICRRRHRRCHHOIIORHHICIOOO.getNext(var9, var2);
            } while (var6 != var7);

            this.entries[var8] = COIIHHICRRRHRRCHHOIIORHHICIOOO.maskCombine(var9, var1 + 1, var2);
         }
      } else {
         this.keys[var1] = null;
         this.values[var1] = null;
         this.entries[var1] = 0;
      }
   }

   int firstEntryIndex() {
      return this.isEmpty() ? -1 : 0;
   }

   int getSuccessor(int var1) {
      return var1 + 1 < this.size ? var1 + 1 : -1;
   }

   int adjustAfterRemove(int var1, int var2) {
      return var1 - 1;
   }

   @Override
   public void replaceAll(BiFunction<? super K, ? super V, ? extends V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Map var2 = this.delegateOrNull();
      if (var2 != null) {
         var2.replaceAll(var1);
      } else {
         for (int var3 = 0; var3 < this.size; var3++) {
            this.values[var3] = var1.apply(this.keys[var3], this.values[var3]);
         }
      }
   }

   @Override
   public Set<K> keySet() {
      return this.keySetView == null ? (this.keySetView = this.createKeySet()) : this.keySetView;
   }

   Set<K> createKeySet() {
      return new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI();
   }

   Iterator<K> keySetIterator() {
      Map var1 = this.delegateOrNull();
      return (Iterator<K>)(var1 != null ? var1.keySet().iterator() : new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V>.OROIHROHIRIOOOCCICOOOICHRCOCHI<K>() {
         @Override
         K getOutput(int var1) {
            return (K)IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys[var1];
         }
      });
   }

   @Override
   public void forEach(BiConsumer<? super K, ? super V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Map var2 = this.delegateOrNull();
      if (var2 != null) {
         var2.forEach(var1);
      } else {
         for (int var3 = this.firstEntryIndex(); var3 >= 0; var3 = this.getSuccessor(var3)) {
            var1.accept(this.keys[var3], this.values[var3]);
         }
      }
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      return this.entrySetView == null ? (this.entrySetView = this.createEntrySet()) : this.entrySetView;
   }

   Set<Entry<K, V>> createEntrySet() {
      return new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   Iterator<Entry<K, V>> entrySetIterator() {
      Map var1 = this.delegateOrNull();
      return (Iterator<Entry<K, V>>)(var1 != null
         ? var1.entrySet().iterator()
         : new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V>.OROIHROHIRIOOOCCICOOOICHRCOCHI<Entry<K, V>>() {
            Entry<K, V> getOutput(int var1) {
               return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
            }
         });
   }

   @Override
   public int size() {
      Map var1 = this.delegateOrNull();
      return var1 != null ? var1.size() : this.size;
   }

   @Override
   public boolean isEmpty() {
      return this.size() == 0;
   }

   @Override
   public boolean containsValue(Object var1) {
      Map var2 = this.delegateOrNull();
      if (var2 != null) {
         return var2.containsValue(var1);
      } else {
         for (int var3 = 0; var3 < this.size; var3++) {
            if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
               var1, this.values[var3]
            )) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public Collection<V> values() {
      return this.valuesView == null ? (this.valuesView = this.createValues()) : this.valuesView;
   }

   Collection<V> createValues() {
      return new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.CCCRIROROCORHRRIIOCIOHRCROIOHH();
   }

   Iterator<V> valuesIterator() {
      Map var1 = this.delegateOrNull();
      return (Iterator<V>)(var1 != null ? var1.values().iterator() : new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, V>.OROIHROHIRIOOOCCICOOOICHRCOCHI<V>() {
         @Override
         V getOutput(int var1) {
            return (V)IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values[var1];
         }
      });
   }

   public void trimToSize() {
      if (!this.needsAllocArrays()) {
         Map var1 = this.delegateOrNull();
         if (var1 != null) {
            Map var5 = this.createHashFloodingResistantDelegate(this.size());
            var5.putAll(var1);
            this.table = var5;
         } else {
            int var2 = this.size;
            if (var2 < this.entries.length) {
               this.resizeEntries(var2);
            }

            int var3 = COIIHHICRRRHRRCHHOIIORHHICIOOO.tableSize(var2);
            int var4 = this.hashTableMask();
            if (var3 < var4) {
               this.resizeTable(var4, var3, 0, 0);
            }
         }
      }
   }

   @Override
   public void clear() {
      if (!this.needsAllocArrays()) {
         this.incrementModCount();
         Map var1 = this.delegateOrNull();
         if (var1 != null) {
            this.metadata = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.constrainToRange(
               this.size(), 3, 1073741823
            );
            var1.clear();
            this.table = null;
            this.size = 0;
         } else {
            Arrays.fill(this.keys, 0, this.size, null);
            Arrays.fill(this.values, 0, this.size, null);
            COIIHHICRRRHRRCHHOIIORHHICIOOO.tableClear(this.table);
            Arrays.fill(this.entries, 0, this.size, 0);
            this.size = 0;
         }
      }
   }

   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeInt(this.size());
      Iterator var2 = this.entrySetIterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         var1.writeObject(var3.getKey());
         var1.writeObject(var3.getValue());
      }
   }

   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      int var2 = var1.readInt();
      if (var2 < 0) {
         throw new InvalidObjectException("Invalid size: " + var2);
      } else {
         this.init(var2);

         for (int var3 = 0; var3 < var2; var3++) {
            Object var4 = var1.readObject();
            Object var5 = var1.readObject();
            this.put((K)var4, (V)var5);
         }
      }
   }

   class CCCRIROROCORHRRIIOCIOHRCROIOHH extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<K, V> {
      CCCRIROROCORHRRIIOCIOHRCROIOHH() {
         super(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this);
      }

      @Override
      public Iterator<V> iterator() {
         return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.valuesIterator();
      }

      @Override
      public void forEach(Consumer<? super V> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         if (var2 != null) {
            var2.values().forEach(var1);
         } else {
            for (int var3 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.firstEntryIndex(); var3 >= 0; var3 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.getSuccessor(var3)) {
               var1.accept(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values[var3]);
            }
         }
      }

      @Override
      public Spliterator<V> spliterator() {
         if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.needsAllocArrays()) {
            return Spliterators.spliterator(new Object[0], 16);
         } else {
            Map var1 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
            return var1 != null
               ? var1.values().spliterator()
               : Spliterators.spliterator(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values, 0, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size, 16);
         }
      }

      @Override
      public Object[] toArray() {
         if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.needsAllocArrays()) {
            return new Object[0];
         } else {
            Map var1 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
            return var1 != null
               ? var1.values().toArray()
               : CHORRCOHCRROIOCRHRCCHRIIIHCHIR.copyAsObjectArray(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values, 0, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size);
         }
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.needsAllocArrays()) {
            if (var1.length > 0) {
               var1[0] = null;
            }

            return (T[])var1;
         } else {
            Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
            return (T[])(var2 != null
               ? var2.values().toArray(var1)
               : CHORRCOHCRROIOCRHRCCHRIIIHCHIR.toArrayImpl(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values, 0, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size, var1));
         }
      }
   }

   final class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> {
      @Nullable
      private final K HOHIORIIHRCHCHCORIOOORHHHIOHIH;
      private int lastKnownIndex;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var2) {
         this.HOHIORIIHRCHCHCORIOOORHHHIOHIH = (K)IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys[var2];
         this.lastKnownIndex = var2;
      }

      @Nullable
      @Override
      public K getKey() {
         return this.HOHIORIIHRCHCHCORIOOORHHHIOHIH;
      }

      private void updateLastKnownIndex() {
         if (this.lastKnownIndex == -1
            || this.lastKnownIndex >= IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size()
            || !com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
               this.HOHIORIIHRCHCHCORIOOORHHHIOHIH, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys[this.lastKnownIndex]
            )) {
            this.lastKnownIndex = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.indexOf(this.HOHIORIIHRCHCHCORIOOORHHHIOHIH);
         }
      }

      @Override
      public V getValue() {
         Map var1 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         if (var1 != null) {
            return (V)var1.get(this.HOHIORIIHRCHCHCORIOOORHHHIOHIH);
         } else {
            this.updateLastKnownIndex();
            return (V)(this.lastKnownIndex == -1 ? null : IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values[this.lastKnownIndex]);
         }
      }

      @Override
      public V setValue(V var1) {
         Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         if (var2 != null) {
            return (V)var2.put(this.HOHIORIIHRCHCHCORIOOORHHHIOHIH, var1);
         } else {
            this.updateLastKnownIndex();
            if (this.lastKnownIndex == -1) {
               IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.put(this.HOHIORIIHRCHCHCORIOOORHHHIOHIH, (V)var1);
               return null;
            } else {
               Object var3 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values[this.lastKnownIndex];
               IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values[this.lastKnownIndex] = var1;
               return (V)var3;
            }
         }
      }
   }

   class ORHIICHHOORORCHROCCICIIICCRHHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<K, V> {
      ORHIICHHOORORCHROCCICIIICCRHHI() {
         super(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this);
      }

      @Override
      public Object[] toArray() {
         if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.needsAllocArrays()) {
            return new Object[0];
         } else {
            Map var1 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
            return var1 != null
               ? var1.keySet().toArray()
               : CHORRCOHCRROIOCRHRCCHRIIIHCHIR.copyAsObjectArray(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys, 0, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size);
         }
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.needsAllocArrays()) {
            if (var1.length > 0) {
               var1[0] = null;
            }

            return (T[])var1;
         } else {
            Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
            return (T[])(var2 != null
               ? var2.keySet().toArray(var1)
               : CHORRCOHCRROIOCRHRCCHRIIIHCHIR.toArrayImpl(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys, 0, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size, var1));
         }
      }

      @Override
      public boolean remove(Object var1) {
         Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         return var2 != null
            ? var2.keySet().remove(var1)
            : IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.removeHelper(var1) != IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OOICIOHRHRHRHOHHHOHHRHRCHCHCOH;
      }

      @Override
      public Iterator<K> iterator() {
         return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keySetIterator();
      }

      @Override
      public Spliterator<K> spliterator() {
         if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.needsAllocArrays()) {
            return Spliterators.spliterator(new Object[0], 17);
         } else {
            Map var1 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
            return var1 != null
               ? var1.keySet().spliterator()
               : Spliterators.spliterator(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys, 0, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size, 17);
         }
      }

      @Override
      public void forEach(Consumer<? super K> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         if (var2 != null) {
            var2.keySet().forEach(var1);
         } else {
            for (int var3 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.firstEntryIndex(); var3 >= 0; var3 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.getSuccessor(var3)) {
               var1.accept(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys[var3]);
            }
         }
      }
   }

   private abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI<T> implements Iterator<T> {
      int expectedMetadata = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.metadata;
      int currentIndex = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.firstEntryIndex();
      int indexToRemove = -1;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      @Override
      public boolean hasNext() {
         return this.currentIndex >= 0;
      }

      abstract T getOutput(int var1);

      @Override
      public T next() {
         this.checkForConcurrentModification();
         if (!this.hasNext()) {
            throw new NoSuchElementException();
         } else {
            this.indexToRemove = this.currentIndex;
            Object var1 = this.getOutput(this.currentIndex);
            this.currentIndex = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.getSuccessor(this.currentIndex);
            return (T)var1;
         }
      }

      @Override
      public void remove() {
         this.checkForConcurrentModification();
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.indexToRemove >= 0);
         this.incrementExpectedModCount();
         IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.remove(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys[this.indexToRemove]);
         this.currentIndex = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.adjustAfterRemove(this.currentIndex, this.indexToRemove);
         this.indexToRemove = -1;
      }

      void incrementExpectedModCount() {
         this.expectedMetadata += 32;
      }

      private void checkForConcurrentModification() {
         if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.metadata != this.expectedMetadata) {
            throw new ConcurrentModificationException();
         }
      }
   }

   class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> {
      @Override
      Map<K, V> map() {
         return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.entrySetIterator();
      }

      @Override
      public Spliterator<Entry<K, V>> spliterator() {
         Map var1 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         return var1 != null
            ? var1.entrySet().spliterator()
            : COCRRIIORICRHHIIIIORHRCHRIOCHR.indexed(
               IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size, 17, var1x -> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1x)
            );
      }

      @Override
      public boolean contains(Object var1) {
         Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         if (var2 != null) {
            return var2.entrySet().contains(var1);
         } else if (!(var1 instanceof Entry)) {
            return false;
         } else {
            Entry var3 = (Entry)var1;
            int var4 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.indexOf(var3.getKey());
            return var4 != -1
               && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values[var4], var3.getValue()
               );
         }
      }

      @Override
      public boolean remove(Object var1) {
         Map var2 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.delegateOrNull();
         if (var2 != null) {
            return var2.entrySet().remove(var1);
         } else if (var1 instanceof Entry) {
            Entry var3 = (Entry)var1;
            if (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.needsAllocArrays()) {
               return false;
            } else {
               int var4 = IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.hashTableMask();
               int var5 = COIIHHICRRRHRRCHHOIIORHHICIOOO.remove(
                  var3.getKey(),
                  var3.getValue(),
                  var4,
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.table,
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.entries,
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.keys,
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.values
               );
               if (var5 == -1) {
                  return false;
               } else {
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.moveLastEntry(var5, var4);
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.size--;
                  IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.this.incrementModCount();
                  return true;
               }
            }
         } else {
            return false;
         }
      }
   }
}
