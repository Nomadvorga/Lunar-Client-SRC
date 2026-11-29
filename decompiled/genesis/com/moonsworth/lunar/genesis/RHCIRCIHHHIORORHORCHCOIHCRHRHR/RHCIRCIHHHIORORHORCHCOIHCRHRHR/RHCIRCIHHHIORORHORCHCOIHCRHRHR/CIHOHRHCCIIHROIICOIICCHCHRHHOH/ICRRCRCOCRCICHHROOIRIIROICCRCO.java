package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class ICRRCRCOCRCICHHROOIRIIROICCRCO<R, C, V> extends CIHROOHRCHRHHHHROHIIOIRHCRROCR implements OOCCHCHCHICHHCOORHRCOIRIOIORHR<R, C, V> {
   protected ICRRCRCOCRCICHHROOIRIIROICCRCO() {
   }

   protected abstract OOCCHCHCHICHHCOORHRCOIRIOIORHR<R, C, V> OHHICCIOOOOCORRORCRIOCCOHRCIHI();

   @Override
   public Set<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSet() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().cellSet();
   }

   @Override
   public void clear() {
      this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().clear();
   }

   @Override
   public Map<R, V> column(C var1) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().column((C)var1);
   }

   @Override
   public Set<C> columnKeySet() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().columnKeySet();
   }

   @Override
   public Map<C, Map<R, V>> columnMap() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().columnMap();
   }

   @Override
   public boolean contains(Object var1, Object var2) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().contains(var1, var2);
   }

   @Override
   public boolean containsColumn(Object var1) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().containsColumn(var1);
   }

   @Override
   public boolean containsRow(Object var1) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().containsRow(var1);
   }

   @Override
   public boolean containsValue(Object var1) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().containsValue(var1);
   }

   @Override
   public V get(Object var1, Object var2) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().get(var1, var2);
   }

   @Override
   public boolean isEmpty() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().isEmpty();
   }

   @CanIgnoreReturnValue
   @Override
   public V put(R var1, C var2, V var3) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().put((R)var1, (C)var2, (V)var3);
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCCHCHCHICHHCOORHRCOIRIOIORHR<? extends R, ? extends C, ? extends V> var1) {
      this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public V remove(Object var1, Object var2) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().remove(var1, var2);
   }

   @Override
   public Map<C, V> row(R var1) {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().row((R)var1);
   }

   @Override
   public Set<R> rowKeySet() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().rowKeySet();
   }

   @Override
   public Map<R, Map<C, V>> rowMap() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().rowMap();
   }

   @Override
   public int size() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().size();
   }

   @Override
   public Collection<V> values() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().values();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 == this || this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().equals(var1);
   }

   @Override
   public int hashCode() {
      return this.OHHICCIOOOOCORRORCRIOCCOHRCIHI().hashCode();
   }
}
