package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class OHIIIROCRIRROCICORRCCHHHCCHCIR<K, V> extends CIHROOHRCHRHHHHROHIIOIRHCRROCR implements Map<K, V> {
   protected OHIIIROCRIRROCICORRCCHHHCCHCIR() {
   }

   protected abstract Map<K, V> delegate();

   @Override
   public int size() {
      return this.delegate().size();
   }

   @Override
   public boolean isEmpty() {
      return this.delegate().isEmpty();
   }

   @CanIgnoreReturnValue
   @Override
   public V remove(Object var1) {
      return this.delegate().remove(var1);
   }

   @Override
   public void clear() {
      this.delegate().clear();
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.delegate().containsKey(var1);
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return this.delegate().containsValue(var1);
   }

   @Override
   public V get(@Nullable Object var1) {
      return this.delegate().get(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public V put(K var1, V var2) {
      return this.delegate().put((K)var1, (V)var2);
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      this.delegate().putAll(var1);
   }

   @Override
   public Set<K> keySet() {
      return this.delegate().keySet();
   }

   @Override
   public Collection<V> values() {
      return this.delegate().values();
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      return this.delegate().entrySet();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return var1 == this || this.delegate().equals(var1);
   }

   @Override
   public int hashCode() {
      return this.delegate().hashCode();
   }

   protected void standardPutAll(Map<? extends K, ? extends V> var1) {
      RRIOHIIROHIROCIHCICIIHRORCCRRC.putAllImpl(this, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected V standardRemove(@Nullable Object var1) {
      Iterator var2 = this.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
            var3.getKey(), var1
         )) {
            Object var4 = var3.getValue();
            var2.remove();
            return (V)var4;
         }
      }

      return null;
   }

   protected void standardClear() {
      CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(this.entrySet().iterator());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected boolean standardContainsKey(@Nullable Object var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.containsKeyImpl(this, var1);
   }

   protected boolean standardContainsValue(@Nullable Object var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.containsValueImpl(this, var1);
   }

   protected boolean standardIsEmpty() {
      return !this.entrySet().iterator().hasNext();
   }

   protected boolean standardEquals(@Nullable Object var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.equalsImpl(this, var1);
   }

   protected int standardHashCode() {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.hashCodeImpl(this.entrySet());
   }

   protected String standardToString() {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.toStringImpl(this);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected class ORHIICHHOORORCHROCCICIIICCRHHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<K, V> {
      public ORHIICHHOORORCHROCCICIIICCRHHI() {
         super(OHIIIROCRIRROCICORRCCHHHCCHCIR.this);
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<K, V> {
      public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         super(OHIIIROCRIRROCICORRCCHHHCCHCIR.this);
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> {
      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      Map<K, V> map() {
         return OHIIIROCRIRROCICORRCCHHHCCHCIR.this;
      }
   }
}
