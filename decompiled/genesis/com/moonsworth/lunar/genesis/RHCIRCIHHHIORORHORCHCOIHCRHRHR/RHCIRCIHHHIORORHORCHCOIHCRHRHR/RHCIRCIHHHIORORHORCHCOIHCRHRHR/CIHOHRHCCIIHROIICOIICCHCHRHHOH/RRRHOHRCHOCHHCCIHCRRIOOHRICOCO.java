package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Comparator;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class RRRHOHRCHOCHHCCIHCRRIOOHRICOCO<K, V> extends HHOCCRHIIHHCOCRHHCCICROIHRORCC<K, V> implements CCRICORORHHCICOOOHOHCIORIOORHR<K, V> {
   protected RRRHOHRCHOCHHCCIHCRRIOOHRICOCO() {
   }

   protected abstract CCRICORORHHCICOOOHOHCIORIOORHR<K, V> HHIROCCRCOIOHCHCHROCHCOOICCROI();

   @Override
   public SortedSet<V> get(@Nullable K var1) {
      return this.HHIROCCRCOIOHCHCHROCHCOOICCROI().get((K)var1);
   }

   @Override
   public SortedSet<V> removeAll(@Nullable Object var1) {
      return this.HHIROCCRCOIOHCHCHROCHCOOICCROI().removeAll(var1);
   }

   @Override
   public SortedSet<V> replaceValues(K var1, Iterable<? extends V> var2) {
      return this.HHIROCCRCOIOHCHCHROCHCOOICCROI().replaceValues((K)var1, var2);
   }

   @Override
   public Comparator<? super V> valueComparator() {
      return this.HHIROCCRCOIOHCHCHROCHCOOICCROI().valueComparator();
   }
}
