package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

@DoNotMock("Use Maps.difference")
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public interface CCIROOOHIHOICOORHICRIORICOICIO<K, V> {
   boolean areEqual();

   Map<K, V> entriesOnlyOnLeft();

   Map<K, V> entriesOnlyOnRight();

   Map<K, V> entriesInCommon();

   Map<K, CCIROOOHIHOICOORHICRIORICOICIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>> entriesDiffering();

   @Override
   boolean equals(@Nullable Object var1);

   @Override
   int hashCode();

   @DoNotMock("Use Maps.difference")
   public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR<V> {
      V leftValue();

      V rightValue();

      @Override
      boolean equals(@Nullable Object var1);

      @Override
      int hashCode();
   }
}
