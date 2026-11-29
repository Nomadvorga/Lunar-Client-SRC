package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class OORCIIICCRCICIIOORRCHCROCRHCII<T> extends RIIRCHROICOICIIOHCRRRIRRROCORI<T> implements Serializable {
   final Comparator<? super T>[] CRHICRRRIOCRIICRHIRIICOHHHRIOH;
   private static final long HHRHHRROORROCIHOHRIOHIIROOOORI = 0L;

   OORCIIICCRCICIIOORRCHCROCRHCII(Comparator<? super T> var1, Comparator<? super T> var2) {
      this.CRHICRRRIOCRIICRHIRIICOHHHRIOH = new Comparator[]{var1, var2};
   }

   OORCIIICCRCICIIOORRCHCROCRHCII(Iterable<? extends Comparator<? super T>> var1) {
      this.CRHICRRRIOCRIICRHIRIICOHHHRIOH = OICRCCIHHCROIIIRRIOIIOOOHOHOIC.toArray(var1, new Comparator[0]);
   }

   @Override
   public int compare(T var1, T var2) {
      for (int var3 = 0; var3 < this.CRHICRRRIOCRIICRHIRIICOHHHRIOH.length; var3++) {
         int var4 = this.CRHICRRRIOCRIICRHIRIICOHHHRIOH[var3].compare((T)var1, (T)var2);
         if (var4 != 0) {
            return var4;
         }
      }

      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof OORCIIICCRCICIIOORRCHCROCRHCII) {
         OORCIIICCRCICIIOORRCHCROCRHCII var2 = (OORCIIICCRCICIIOORRCHCROCRHCII)var1;
         return Arrays.equals((Object[])this.CRHICRRRIOCRIICRHIRIICOHHHRIOH, (Object[])var2.CRHICRRRIOCRIICRHIRIICOHHHRIOH);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode((Object[])this.CRHICRRRIOCRIICRHIRIICOHHHRIOH);
   }

   @Override
   public String toString() {
      return "Ordering.compound(" + Arrays.toString((Object[])this.CRHICRRRIOCRIICRHIRIICOHHHRIOH) + ")";
   }
}
