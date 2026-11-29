package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class IIHHCRCCHOIORICCOIICCRHOHCHRRR<T> extends RIIRCHROICOICIIOHCRRRIRRROCORI<T> implements Serializable {
   final RIIRCHROICOICIIOHCRRRIRRROCORI<? super T> CHIRORHIRIOORCHHIRICRRHICORHOO;
   private static final long HOIIHIRCICCIOCHHCOOCOIIIOCHIHR = 0L;

   IIHHCRCCHOIORICCOIICCRHOHCHRRR(RIIRCHROICOICIIOHCRRRIRRROCORI<? super T> var1) {
      this.CHIRORHIRIOORCHHIRICRRHICORHOO = var1;
   }

   @Override
   public int compare(@Nullable T var1, @Nullable T var2) {
      if (var1 == var2) {
         return 0;
      } else if (var1 == null) {
         return -1;
      } else {
         return var2 == null ? 1 : this.CHIRORHIRIOORCHHIRICRRHICORHOO.compare((T)var1, (T)var2);
      }
   }

   @Override
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> ROORHHOHIRRIOCOIRCORRRICIOROCH() {
      return this.CHIRORHIRIOORCHHIRICRRHICORHOO.ROORHHOHIRRIOCOIRCORRRICIOROCH().OOOCOIIHIRCOCRCHIIHOOIOCHHRIOH();
   }

   @Override
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> CIHIRRRICCCOCIHCORCRHHOCORCHOC() {
      return this;
   }

   @Override
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> OOOCOIIHIRCOCRCHIIHOOIOCHHRIOH() {
      return this.CHIRORHIRIOORCHHIRICRRHICORHOO.OOOCOIIHIRCOCRCHIIHOOIOCHHRIOH();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof IIHHCRCCHOIORICCOIICCRHOHCHRRR) {
         IIHHCRCCHOIORICCOIICCRHOHCHRRR var2 = (IIHHCRCCHOIORICCOIICCRHOHCHRRR)var1;
         return this.CHIRORHIRIOORCHHIRICRRHICORHOO.equals(var2.CHIRORHIRIOORCHHIRICRRHICORHOO);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.CHIRORHIRIOORCHHIRICRRHICORHOO.hashCode() ^ 957692532;
   }

   @Override
   public String toString() {
      return this.CHIRORHIRIOORCHHIRICRRHICORHOO + ".nullsFirst()";
   }
}
