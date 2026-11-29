package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class CCHOOORCCOCHOHRRHORCCROCOIOICI<K, V> extends CIHROOHRCHRHHHHROHIIOIRHCRROCR implements RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> {
   protected CCHOOORCCOCHOHRRHORCCROCOIOICI() {
   }

   protected abstract RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> HCRCCICCRIROIOIOCOORIOOCOHICCO();

   @Override
   public Map<K, Collection<V>> asMap() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().asMap();
   }

   @Override
   public void clear() {
      this.HCRCCICCRIROIOIOCOORIOOCOHICCO().clear();
   }

   @Override
   public boolean containsEntry(@Nullable Object var1, @Nullable Object var2) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().containsEntry(var1, var2);
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().containsKey(var1);
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().containsValue(var1);
   }

   @Override
   public Collection<Entry<K, V>> entries() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().entries();
   }

   @Override
   public Collection<V> get(@Nullable K var1) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().get((K)var1);
   }

   @Override
   public boolean isEmpty() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().isEmpty();
   }

   @Override
   public CICCCORRCIIORIRHIRRCORRRCOIHCC<K> OCIRRCOHHIRRCCIROHRIHCRCICHIII() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().OCIRRCOHHIRRCCIROHRIHCRCICHIII();
   }

   @Override
   public Set<K> keySet() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().keySet();
   }

   @CanIgnoreReturnValue
   @Override
   public boolean put(K var1, V var2) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().put((K)var1, (V)var2);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean putAll(K var1, Iterable<? extends V> var2) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().putAll((K)var1, var2);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var1) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean remove(@Nullable Object var1, @Nullable Object var2) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().remove(var1, var2);
   }

   @CanIgnoreReturnValue
   @Override
   public Collection<V> removeAll(@Nullable Object var1) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().removeAll(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public Collection<V> replaceValues(K var1, Iterable<? extends V> var2) {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().replaceValues((K)var1, var2);
   }

   @Override
   public int size() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().size();
   }

   @Override
   public Collection<V> values() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().values();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return var1 == this || this.HCRCCICCRIROIOIOCOORIOOCOHICCO().equals(var1);
   }

   @Override
   public int hashCode() {
      return this.HCRCCICCRIROIOIOCOORIOOCOHICCO().hashCode();
   }
}
