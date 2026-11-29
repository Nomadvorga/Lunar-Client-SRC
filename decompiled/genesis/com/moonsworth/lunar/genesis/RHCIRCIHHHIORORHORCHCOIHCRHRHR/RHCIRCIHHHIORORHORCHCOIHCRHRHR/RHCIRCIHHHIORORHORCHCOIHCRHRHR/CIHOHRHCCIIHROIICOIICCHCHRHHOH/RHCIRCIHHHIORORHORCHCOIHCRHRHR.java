package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.RetainedWith;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> extends OHIIIROCRIRROCICORRCCHHHCCHCIR<K, V> implements ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V>, Serializable {
   @Nullable
   private transient Map<K, V> delegate;
   @RetainedWith
   @Nullable
   transient com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V, K> HOICOHIORHROIHRHCHORCORHIHIICR;
   @Nullable
   private transient Set<K> keySet;
   @Nullable
   private transient Set<V> valueSet;
   @Nullable
   private transient Set<Entry<K, V>> entrySet;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final long IIICCCROIROOHHRCCOHCIOHOORCHIR = 0L;

   RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<K, V> var1, Map<V, K> var2) {
      this.setDelegates(var1, var2);
   }

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Map<K, V> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V, K> var2
   ) {
      this.delegate = var1;
      this.HOICOHIORHROIHRHCHORCORHIHIICR = var2;
   }

   @Override
   protected Map<K, V> delegate() {
      return this.delegate;
   }

   @CanIgnoreReturnValue
   K checkKey(@Nullable K var1) {
      return (K)var1;
   }

   @CanIgnoreReturnValue
   V checkValue(@Nullable V var1) {
      return (V)var1;
   }

   void setDelegates(Map<K, V> var1, Map<V, K> var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         this.delegate == null
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         this.HOICOHIORHROIHRHCHORCORHIHIICR == null
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1.isEmpty()
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2.isEmpty()
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 != var2
      );
      this.delegate = var1;
      this.HOICOHIORHROIHRHCHORCORHIHIICR = this.IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var2);
   }

   com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V, K> IHOIHCCHCHHOHRIIHHHIIRICOCICHO(
      Map<V, K> var1
   ) {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI<>(
         var1, this
      );
   }

   void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V, K> var1
   ) {
      this.HOICOHIORHROIHRHCHORCORHIHIICR = var1;
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return this.HOICOHIORHROIHRHCHORCORHIHIICR.containsKey(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public V put(@Nullable K var1, @Nullable V var2) {
      return this.putInBothMaps((K)var1, (V)var2, false);
   }

   @CanIgnoreReturnValue
   @Override
   public V forcePut(@Nullable K var1, @Nullable V var2) {
      return this.putInBothMaps((K)var1, (V)var2, true);
   }

   private V putInBothMaps(@Nullable K var1, @Nullable V var2, boolean var3) {
      this.checkKey((K)var1);
      this.checkValue((V)var2);
      boolean var4 = this.containsKey(var1);
      if (var4
         && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
            var2, this.get(var1)
         )) {
         return (V)var2;
      } else {
         if (var3) {
            this.OCOCCRIOOCOHOIRORIOCIIOHRIIOHO().remove(var2);
         } else {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               !this.containsValue(var2), "value already present: %s", var2
            );
         }

         Object var5 = this.delegate.put((K)var1, (V)var2);
         this.updateInverseMap((K)var1, var4, (V)var5, (V)var2);
         return (V)var5;
      }
   }

   private void updateInverseMap(K var1, boolean var2, V var3, V var4) {
      if (var2) {
         this.removeFromInverseMap((V)var3);
      }

      this.HOICOHIORHROIHRHCHORCORHIHIICR.delegate.put((V)var4, (K)var1);
   }

   @CanIgnoreReturnValue
   @Override
   public V remove(@Nullable Object var1) {
      return this.containsKey(var1) ? this.removeFromBothMaps(var1) : null;
   }

   @CanIgnoreReturnValue
   private V removeFromBothMaps(Object var1) {
      Object var2 = this.delegate.remove(var1);
      this.removeFromInverseMap((V)var2);
      return (V)var2;
   }

   private void removeFromInverseMap(V var1) {
      this.HOICOHIORHROIHRHCHORCORHIHIICR.delegate.remove(var1);
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      for (Entry var3 : var1.entrySet()) {
         this.put((K)var3.getKey(), (V)var3.getValue());
      }
   }

   @Override
   public void replaceAll(BiFunction<? super K, ? super V, ? extends V> var1) {
      this.delegate.replaceAll(var1);
      this.HOICOHIORHROIHRHCHORCORHIHIICR.delegate.clear();
      Entry var2 = null;
      Iterator var3 = this.delegate.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         Object var5 = var4.getKey();
         Object var6 = var4.getValue();
         Object var7 = this.HOICOHIORHROIHRHCHORCORHIHIICR.delegate.putIfAbsent((V)var6, (K)var5);
         if (var7 != null) {
            var2 = var4;
            var3.remove();
         }
      }

      if (var2 != null) {
         throw new IllegalArgumentException("value already present: " + var2.getValue());
      }
   }

   @Override
   public void clear() {
      this.delegate.clear();
      this.HOICOHIORHROIHRHCHORCORHIHIICR.delegate.clear();
   }

   @Override
   public ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> OCOCCRIOOCOHOIRORIOCIIOHRIIOHO() {
      return this.HOICOHIORHROIHRHCHORCORHIHIICR;
   }

   @Override
   public Set<K> keySet() {
      Set var1 = this.keySet;
      return var1 == null
         ? (
            this.keySet = new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               
            )
         )
         : var1;
   }

   @Override
   public Set<V> values() {
      Set var1 = this.valueSet;
      return var1 == null
         ? (
            this.valueSet = new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               
            )
         )
         : var1;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      Set var1 = this.entrySet;
      return var1 == null
         ? (
            this.entrySet = new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               
            )
         )
         : var1;
   }

   Iterator<Entry<K, V>> entrySetIterator() {
      final Iterator var1 = this.delegate.entrySet().iterator();
      return new Iterator<Entry<K, V>>() {
         @Nullable
         Entry<K, V> entry;

         @Override
         public boolean hasNext() {
            return var1.hasNext();
         }

         public Entry<K, V> next() {
            this.entry = (Entry<K, V>)var1.next();
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.new RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.entry);
         }

         @Override
         public void remove() {
            IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.entry != null);
            Object var1x = this.entry.getValue();
            var1.remove();
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.removeFromInverseMap(var1x);
            this.entry = null;
         }
      };
   }

   private class CCCRIROROCORHRRIIOCIOHRCROIOHH extends ICOHOOOOCRIRIHCIICICIRRCCROIHO<V> {
      final Set<V> OIRRHIIRHRRRIIHRRIIRRCROCIIRRC = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.HOICOHIORHROIHRHCHORCORHIHIICR.keySet();

      private CCCRIROROCORHRRIIOCIOHRCROIOHH() {
      }

      @Override
      protected Set<V> delegate() {
         return this.OIRRHIIRHRRRIIHRRIIRRCROCIIRRC;
      }

      @Override
      public Iterator<V> iterator() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.valueIterator(RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.entrySet().iterator());
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray((T[])var1);
      }

      @Override
      public String toString() {
         return this.standardToString();
      }
   }

   private class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends ICOHOOOOCRIRIHCIICICIRRCCROIHO<K> {
      private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      }

      @Override
      protected Set<K> delegate() {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.delegate.keySet();
      }

      @Override
      public void clear() {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.clear();
      }

      @Override
      public boolean remove(Object var1) {
         if (!this.contains(var1)) {
            return false;
         } else {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.removeFromBothMaps(var1);
            return true;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         return this.standardRemoveAll(var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return this.standardRetainAll(var1);
      }

      @Override
      public Iterator<K> iterator() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyIterator(RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.entrySet().iterator());
      }
   }

   static class ORHIICHHOORORCHROCCICIIICCRHHI<K, V>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      private static final long ROIIOHHICRRCCRCORCCOCCIIOIIOIO = 0L;

      ORHIICHHOORORCHROCCICIIICCRHHI(
         Map<K, V> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V, K> var2
      ) {
         super(var1, var2);
      }

      @Override
      K checkKey(K var1) {
         return this.HOICOHIORHROIHRHCHORCORHIHIICR.checkValue((K)var1);
      }

      @Override
      V checkValue(V var1) {
         return this.HOICOHIORHROIHRHCHORCORHIHIICR.checkKey((V)var1);
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      private void writeObject(ObjectOutputStream var1) {
         var1.defaultWriteObject();
         var1.writeObject(this.OCOCCRIOOCOHOIRORIOCIIOHRIIOHO());
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      private void readObject(ObjectInputStream var1) {
         var1.defaultReadObject();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V, K>)var1.readObject()
         );
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      Object readResolve() {
         return this.OCOCCRIOOCOHOIRORIOCIIOHRIIOHO().OCOCCRIOOCOHOIRORIOCIIOHRIIOHO();
      }
   }

   private class OROIHROHIRIOOOCCICOOOICHRCOCHI extends ICOHOOOOCRIRIHCIICICIRRCCROIHO<Entry<K, V>> {
      final Set<Entry<K, V>> RCRHIIHHCIHCIIOCRHHRRCIOIROOOO = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.delegate.entrySet();

      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      @Override
      protected Set<Entry<K, V>> delegate() {
         return this.RCRHIIHHCIHCIIOCRHHRRCIOIROOOO;
      }

      @Override
      public void clear() {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.clear();
      }

      @Override
      public boolean remove(Object var1) {
         if (!this.RCRHIIHHCIHCIIOCRHHRRCIOIROOOO.contains(var1)) {
            return false;
         } else {
            Entry var2 = (Entry)var1;
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.HOICOHIORHROIHRHCHORCORHIHIICR.delegate.remove(var2.getValue());
            this.RCRHIIHHCIHCIIOCRHHRRCIOIROOOO.remove(var2);
            return true;
         }
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.entrySetIterator();
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray((T[])var1);
      }

      @Override
      public boolean contains(Object var1) {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.containsEntryImpl(this.delegate(), var1);
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return this.standardContainsAll(var1);
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         return this.standardRemoveAll(var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return this.standardRetainAll(var1);
      }
   }

   class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CICIRIHIHICHRCICCCHORCIHCORROO<K, V> {
      private final Entry<K, V> IHIRHOIRHROHORRHHOHORCOCCRORRO;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Entry<K, V> var2) {
         this.IHIRHOIRHROHORRHHOHORCOCCRORRO = var2;
      }

      @Override
      protected Entry<K, V> delegate() {
         return this.IHIRHOIRHROHORRHHOHORCOCCRORRO;
      }

      @Override
      public V setValue(V var1) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.checkValue((V)var1);
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.entrySet().contains(this), "entry no longer in map"
         );
         if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
            var1, this.getValue()
         )) {
            return (V)var1;
         } else {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               !RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.containsValue(var1), "value already present: %s", var1
            );
            Object var2 = this.IHIRHOIRHROHORRHHOHORCOCCRORRO.setValue((V)var1);
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  var1, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.get(this.getKey())
               ),
               "entry no longer in map"
            );
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.updateInverseMap((K)this.getKey(), true, (V)var2, (V)var1);
            return (V)var2;
         }
      }
   }
}
