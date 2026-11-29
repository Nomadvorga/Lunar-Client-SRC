package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class OIOHOIHIOIHOOIRCICHCHROCIHIHCR<K, V> extends ROHCICOOOIRIROCCCORIROIOOORRCH<K, V> implements CCHCIRIHRCIORCCICROORRCCRORRCC<K, V> {
   OIOHOIHIOIHOOIRCICHCHROCIHIHCR(
      RHCRHIRRCHRHCHHRIIRICOCOIIOCOO<K, V> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super K> var2
   ) {
      super(var1, var2);
   }

   @Override
   public RHCRHIRRCHRHCHHRIIRICOCOIIOCOO<K, V> HCOCCHICIHIHOCRCCHORRRHIRIOHOC() {
      return (RHCRHIRRCHRHCHHRIIRICOCOIIOCOO<K, V>)this.HIORIOOOCRORHOOIHRCRRRHCOHHHCH;
   }

   @Override
   public Set<V> get(K var1) {
      return (Set<V>)super.get((K)var1);
   }

   @Override
   public Set<V> removeAll(Object var1) {
      return (Set<V>)super.removeAll(var1);
   }

   @Override
   public Set<V> replaceValues(K var1, Iterable<? extends V> var2) {
      return (Set<V>)super.replaceValues((K)var1, var2);
   }

   @Override
   public Set<Entry<K, V>> entries() {
      return (Set<Entry<K, V>>)super.entries();
   }

   Set<Entry<K, V>> createEntries() {
      return new OIOHOIHIOIHOOIRCICHCHROCIHIHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ROHCICOOOIRIROCCCORIROIOOORRCH<K, V>.ORHIICHHOORORCHROCCICIIICCRHHI implements Set<Entry<K, V>> {
      @Override
      public int hashCode() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.hashCodeImpl(this);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.equalsImpl(this, var1);
      }
   }
}
