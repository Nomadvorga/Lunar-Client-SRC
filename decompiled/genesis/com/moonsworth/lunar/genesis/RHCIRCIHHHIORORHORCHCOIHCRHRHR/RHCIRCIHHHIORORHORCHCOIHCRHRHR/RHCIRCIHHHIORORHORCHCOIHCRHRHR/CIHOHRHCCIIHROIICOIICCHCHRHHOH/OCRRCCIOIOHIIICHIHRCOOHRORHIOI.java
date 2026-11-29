package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Comparator;
import java.util.SortedSet;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class OCRRCCIOIOHIIICHIHRCOOHRORHIOI {
   private OCRRCCIOIOHIIICHIHRCOOHRORHIOI() {
   }

   public static boolean hasSameComparator(Comparator<?> var0, Iterable<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Comparator var2;
      if (var1 instanceof SortedSet) {
         var2 = comparator((SortedSet)var1);
      } else {
         if (!(var1 instanceof HOHCICRCRCCOIHRHIRCRROIORCCHII)) {
            return false;
         }

         var2 = ((HOHCICRCRCCOIHRHIRCRROIORCCHII)var1).comparator();
      }

      return var0.equals(var2);
   }

   public static <E> Comparator<? super E> comparator(SortedSet<E> var0) {
      Object var1 = var0.comparator();
      if (var1 == null) {
         var1 = RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI();
      }

      return (Comparator<? super E>)var1;
   }
}
