package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH<T> extends RIIRCHROICOICIIOHCRRRIRRROCORI<Iterable<T>> implements Serializable {
   final Comparator<? super T> IROHCRORIOHCHOCOHIHHCHIHHORHIR;
   private static final long OCROHHOCOHRCOCORIRHOIOCCCIOCHR = 0L;

   CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH(Comparator<? super T> var1) {
      this.IROHCRORIOHCHOCOHIHHCHIHHORHIR = var1;
   }

   public int compare(Iterable<T> var1, Iterable<T> var2) {
      Iterator var3 = var1.iterator();
      Iterator var4 = var2.iterator();

      while (var3.hasNext()) {
         if (!var4.hasNext()) {
            return 1;
         }

         int var5 = this.IROHCRORIOHCHOCOHIHHCHIHHORHIR.compare((T)var3.next(), (T)var4.next());
         if (var5 != 0) {
            return var5;
         }
      }

      return var4.hasNext() ? -1 : 0;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH) {
         CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH var2 = (CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH)var1;
         return this.IROHCRORIOHCHOCOHIHHCHIHHORHIR.equals(var2.IROHCRORIOHCHOCOHIHHCHIHHORHIR);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.IROHCRORIOHCHOCOHIHHCHIHHORHIR.hashCode() ^ 2075626741;
   }

   @Override
   public String toString() {
      return this.IROHCRORIOHCHOCOHIHHCHIHHORHIR + ".lexicographical()";
   }
}
