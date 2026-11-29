package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class HHOCCRHIIHHCOCRHHCCICROIHRORCC<K, V> extends CCHOOORCCOCHOHRRHORCCROCOIOICI<K, V> implements RHCRHIRRCHRHCHHRIIRICOCOIIOCOO<K, V> {
   protected abstract RHCRHIRRCHRHCHHRIIRICOCOIIOCOO<K, V> RCIORIIHIRHIROOOCIRRCHICCRHCOC();

   @Override
   public Set<Entry<K, V>> entries() {
      return this.RCIORIIHIRHIROOOCIRRCHICCRHCOC().entries();
   }

   @Override
   public Set<V> get(@Nullable K var1) {
      return this.RCIORIIHIRHIROOOCIRRCHICCRHCOC().get((K)var1);
   }

   @CanIgnoreReturnValue
   @Override
   public Set<V> removeAll(@Nullable Object var1) {
      return this.RCIORIIHIRHIROOOCIRRCHICCRHCOC().removeAll(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public Set<V> replaceValues(K var1, Iterable<? extends V> var2) {
      return this.RCIORIIHIRHIROOOCIRRCHICCRHCOC().replaceValues((K)var1, var2);
   }
}
