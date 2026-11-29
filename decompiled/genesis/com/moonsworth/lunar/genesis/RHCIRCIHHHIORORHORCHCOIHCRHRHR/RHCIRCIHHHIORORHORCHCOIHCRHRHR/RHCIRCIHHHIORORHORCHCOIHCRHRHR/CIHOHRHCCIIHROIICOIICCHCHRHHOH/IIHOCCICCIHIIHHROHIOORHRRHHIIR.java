package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.List;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class IIHOCCICCIHIIHHROHIOORHRRHHIIR<K, V> extends CCHOOORCCOCHOHRRHORCCROCOIOICI<K, V> implements IOOOCRCIIHOICIOORHRRICRHROICRC<K, V> {
   protected IIHOCCICCIHIIHHROHIOORHRRHHIIR() {
   }

   protected abstract IOOOCRCIIHOICIOORHRRICRHROICRC<K, V> RRCIRHIHORIICOOHRIRRRHCHIRIHHH();

   @Override
   public List<V> get(@Nullable K var1) {
      return this.RRCIRHIHORIICOOHRIRRRHCHIRIHHH().get((K)var1);
   }

   @CanIgnoreReturnValue
   @Override
   public List<V> removeAll(@Nullable Object var1) {
      return this.RRCIRHIHORIICOOHRIRRRHCHIRIHHH().removeAll(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public List<V> replaceValues(K var1, Iterable<? extends V> var2) {
      return this.RRCIRHIHORIICOOHRIRRRHCHIRIHHH().replaceValues((K)var1, var2);
   }
}
