package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.Comparator;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class HICIOHHOROCHOCRHOHCCHHOCCIHOHO<T> extends RIIRCHROICOICIIOHCRRRIRRROCORI<T> implements Serializable {
   final Comparator<T> RHORRRRHIRHOCIOHIHROHCHCHIOORO;
   private static final long OHIHORHIHHOIRICCORROROOOOIHIHO = 0L;

   HICIOHHOROCHOCRHOHCCHHOCCIHOHO(Comparator<T> var1) {
      this.RHORRRRHIRHOCIOHIHROHCHCHIOORO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   @Override
   public int compare(T var1, T var2) {
      return this.RHORRRRHIRHOCIOHIHROHCHCHIOORO.compare((T)var1, (T)var2);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof HICIOHHOROCHOCRHOHCCHHOCCIHOHO) {
         HICIOHHOROCHOCRHOHCCHHOCCIHOHO var2 = (HICIOHHOROCHOCRHOHCCHHOCCIHOHO)var1;
         return this.RHORRRRHIRHOCIOHIHROHCHCHIOORO.equals(var2.RHORRRRHIRHOCIOHIHROHCHCHIOORO);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.RHORRRRHIRHOCIOHIHROHCHCHIOORO.hashCode();
   }

   @Override
   public String toString() {
      return this.RHORRRRHIRHOCIOHIHROHCHCHIOORO.toString();
   }
}
