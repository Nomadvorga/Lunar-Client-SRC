package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
class ROHCICOOOIRIROCCCORIROIOOORRCH<K, V> extends CRRCORCHIOCRROCCCHRORCOORCCRCI<K, V> implements IHORCHICRROCRHOIHCOIRHCIHIHCII<K, V> {
   final RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> HIORIOOOCRORHOOIHRCRRRHCOHHHCH;
   final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> RCCCOHOHOOCCHHIOCICICOICOCHHCC;

   ROHCICOOOIRIROCCCORIROIOOORRCH(
      RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var2
   ) {
      this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.RCCCOHOHOOCCHHIOCICICOICOCHHCC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
   }

   @Override
   public RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> CCHRHRCHCOHHROOIOOROCRIHHIOCCH() {
      return this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH;
   }

   @Override
   public com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> COICHHIHCCHIRICOCIIHCCCOIICHRC() {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH(this.RCCCOHOHOOCCHHIOCICICOICOCHHCC);
   }

   @Override
   public int size() {
      int var1 = 0;

      for (Collection var3 : this.asMap().values()) {
         var1 += var3.size();
      }

      return var1;
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.containsKey(var1) ? this.RCCCOHOHOOCCHHIOCICICOICOCHHCC.apply((K)var1) : false;
   }

   @Override
   public Collection<V> removeAll(Object var1) {
      return this.containsKey(var1) ? this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.removeAll(var1) : this.unmodifiableEmptyCollection();
   }

   Collection<V> unmodifiableEmptyCollection() {
      return (Collection<V>)(this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH instanceof RHCRHIRRCHRHCHHRIIRICOCOIIOCOO
         ? RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI()
         : CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRIOHCOHCIOHCIHIOCCRCCHIROCOOR());
   }

   @Override
   public void clear() {
      this.keySet().clear();
   }

   @Override
   Set<K> createKeySet() {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.keySet(), this.RCCCOHOHOOCCHHIOCICICOICOCHHCC);
   }

   @Override
   public Collection<V> get(K var1) {
      if (this.RCCCOHOHOOCCHHIOCICICOICOCHHCC.apply((K)var1)) {
         return this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.get((K)var1);
      } else {
         return (Collection<V>)(this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH instanceof RHCRHIRRCHRHCHHRIIRICOCOIIOCOO
            ? new ROHCICOOOIRIROCCCORIROIOOORRCH.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var1)
            : new ROHCICOOOIRIROCCCORIROIOOORRCH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var1));
      }
   }

   @Override
   Iterator<Entry<K, V>> entryIterator() {
      throw new AssertionError("should never be called");
   }

   @Override
   Collection<Entry<K, V>> createEntries() {
      return new ROHCICOOOIRIROCCCORIROIOOORRCH.ORHIICHHOORORCHROCCICIIICCRHHI();
   }

   @Override
   Collection<V> createValues() {
      return new OOOIOHHCHOHCIROHHHOCRIIHHCCCRR<>(this);
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.asMap(), this.RCCCOHOHOOCCHHIOCICICOICOCHHCC);
   }

   @Override
   CICCCORRCIIORIRHIRRCORRRCOIHCC<K> RHOCHIOIIOHCRIOIICIIROCOHRHHCC() {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.OCIRRCOHHIRRCCIROHRIHCRCICHIII(), this.RCCCOHOHOOCCHHIOCICICOICOCHHCC
      );
   }

   class ORHIICHHOORORCHROCCICIIICCRHHI extends IOIRHRCORCORHCHIIIOOCHIRICCCRC<Entry<K, V>> {
      @Override
      protected Collection<Entry<K, V>> delegate() {
         return HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            ROHCICOOOIRIROCCCORIROIOOORRCH.this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.entries(), ROHCICOOOIRIROCCCORIROIOOORRCH.this.COICHHIHCCHIRICOCIIHCCCOIICHRC()
         );
      }

      @Override
      public boolean remove(@Nullable Object var1) {
         if (var1 instanceof Entry) {
            Entry var2 = (Entry)var1;
            if (ROHCICOOOIRIROCCCORIROIOOORRCH.this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.containsKey(var2.getKey())
               && ROHCICOOOIRIROCCCORIROIOOORRCH.this.RCCCOHOHOOCCHHIOCICICOICOCHHCC.apply((K)var2.getKey())) {
               return ROHCICOOOIRIROCCCORIROIOOORRCH.this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH.remove(var2.getKey(), var2.getValue());
            }
         }

         return false;
      }
   }

   static class OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> extends ICOHOOOOCRIRIHCIICICIRRCCROIHO<V> {
      final K RROOORHICRCRRCOHHCCRIOHHOOCHRO;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(K var1) {
         this.RROOORHICRCRRCOHHCCRIOHHOOCHRO = (K)var1;
      }

      @Override
      public boolean add(V var1) {
         throw new IllegalArgumentException("Key does not satisfy predicate: " + this.RROOORHICRCRRCOHHCCRIOHHOOCHRO);
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         throw new IllegalArgumentException("Key does not satisfy predicate: " + this.RROOORHICRCRRCOHHCCRIOHHOOCHRO);
      }

      @Override
      protected Set<V> delegate() {
         return Collections.emptySet();
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> extends CIHOCRHIICRCOCHOOCHIIIICCHOHHC<V> {
      final K COOCHCCOIOOHIHIRRRRRCCRIRIOHHR;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(K var1) {
         this.COOCHCCOIOOHIHIRRRRRCCRIRIOHHR = (K)var1;
      }

      @Override
      public boolean add(V var1) {
         this.add(0, (V)var1);
         return true;
      }

      @Override
      public void add(int var1, V var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
            var1, 0
         );
         throw new IllegalArgumentException("Key does not satisfy predicate: " + this.COOCHCCOIOOHIHIRRRRRCCRIRIOHHR);
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         this.addAll(0, var1);
         return true;
      }

      @CanIgnoreReturnValue
      @Override
      public boolean addAll(int var1, Collection<? extends V> var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
            var1, 0
         );
         throw new IllegalArgumentException("Key does not satisfy predicate: " + this.COOCHCCOIOOHIHIRRRRRCCRIRIOHHR);
      }

      @Override
      protected List<V> delegate() {
         return Collections.emptyList();
      }
   }
}
