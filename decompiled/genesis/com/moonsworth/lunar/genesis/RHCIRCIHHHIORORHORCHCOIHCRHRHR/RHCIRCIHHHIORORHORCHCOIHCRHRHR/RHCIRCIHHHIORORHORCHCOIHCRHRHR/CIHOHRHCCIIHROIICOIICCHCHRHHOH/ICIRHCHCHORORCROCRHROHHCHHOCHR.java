package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.List;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class ICIRHCHCHORORCROCRHROHHCHHOCHR<T> extends RIIRCHROICOICIIOHCRRRIRRROCORI<T> implements Serializable {
   final IRHCOCCOCCIHRORORCRHOHHRIIOORO<T, Integer> RHHHCIHORRRCOCRRHCRCCCHHRRIOIH;
   private static final long ORRIHCIOHHHRRROIHRHICIIHICCRRR = 0L;

   ICIRHCHCHORORCROCRHROHHCHHOCHR(List<T> var1) {
      this(RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var1));
   }

   ICIRHCHCHORORCROCRHROHHCHHOCHR(IRHCOCCOCCIHRORORCRHOHHRIIOORO<T, Integer> var1) {
      this.RHHHCIHORRRCOCRRHCRCCCHHRRIOIH = var1;
   }

   @Override
   public int compare(T var1, T var2) {
      return this.rank((T)var1) - this.rank((T)var2);
   }

   private int rank(T var1) {
      Integer var2 = this.RHHHCIHORRRCOCRRHCRCCCHHRRIOIH.get(var1);
      if (var2 == null) {
         throw new RIIRCHROICOICIIOHCRRRIRRROCORI.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
      } else {
         return var2;
      }
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 instanceof ICIRHCHCHORORCROCRHROHHCHHOCHR) {
         ICIRHCHCHORORCROCRHROHHCHHOCHR var2 = (ICIRHCHCHORORCROCRHROHHCHHOCHR)var1;
         return this.RHHHCIHORRRCOCRRHCRCCCHHRRIOIH.equals(var2.RHHHCIHORRRCOCRRHCRCCCHHRRIOIH);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.RHHHCIHORRRCOCRRHCRCCCHHRRIOIH.hashCode();
   }

   @Override
   public String toString() {
      return "Ordering.explicit(" + this.RHHHCIHORRRCOCRRHCRCCCHHRRIOIH.CHCIHOOHOIHCIORRRHHCOOORCHHCOI() + ")";
   }
}
