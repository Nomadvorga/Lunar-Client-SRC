package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class RROOCIICCCCRRCROHRRIIIOHIOIRRR<T> extends RIIRCHROICOICIIOHCRRRIRRROCORI<T> implements Serializable {
   final RIIRCHROICOICIIOHCRRRIRRROCORI<? super T> IROICRCIIRIOCCHOCOOOHOCRIHCICH;
   private static final long RRIRHRICCIICORHICRHRORROCCICHH = 0L;

   RROOCIICCCCRRCROHRRIIIOHIOIRRR(RIIRCHROICOICIIOHCRRRIRRROCORI<? super T> var1) {
      this.IROICRCIIRIOCCHOCOOOHOCRIHCICH = var1;
   }

   @Override
   public int compare(@Nullable T var1, @Nullable T var2) {
      if (var1 == var2) {
         return 0;
      } else if (var1 == null) {
         return 1;
      } else {
         return var2 == null ? -1 : this.IROICRCIIRIOCCHOCOOOHOCRIHCICH.compare((T)var1, (T)var2);
      }
   }

   @Override
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> ROORHHOHIRRIOCOIRCORRRICIOROCH() {
      return this.IROICRCIIRIOCCHOCOOOHOCRIHCICH.ROORHHOHIRRIOCOIRCORRRICIOROCH().CIHIRRRICCCOCIHCORCRHHOCORCHOC();
   }

   @Override
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> CIHIRRRICCCOCIHCORCRHHOCORCHOC() {
      return this.IROICRCIIRIOCCHOCOOOHOCRIHCICH.CIHIRRRICCCOCIHCORCRHHOCORCHOC();
   }

   @Override
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> OOOCOIIHIRCOCRCHIIHOOIOCHHRIOH() {
      return this;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof RROOCIICCCCRRCROHRRIIIOHIOIRRR) {
         RROOCIICCCCRRCROHRRIIIOHIOIRRR var2 = (RROOCIICCCCRRCROHRRIIIOHIOIRRR)var1;
         return this.IROICRCIIRIOCCHOCOOOHOCRIHCICH.equals(var2.IROICRCIIRIOCCHOCOOOHOCRIHCICH);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.IROICRCIIRIOCCHOCOOOHOCRIHCICH.hashCode() ^ -921210296;
   }

   @Override
   public String toString() {
      return this.IROICRCIIRIOCCHOCOOOHOCRIHCICH + ".nullsLast()";
   }
}
