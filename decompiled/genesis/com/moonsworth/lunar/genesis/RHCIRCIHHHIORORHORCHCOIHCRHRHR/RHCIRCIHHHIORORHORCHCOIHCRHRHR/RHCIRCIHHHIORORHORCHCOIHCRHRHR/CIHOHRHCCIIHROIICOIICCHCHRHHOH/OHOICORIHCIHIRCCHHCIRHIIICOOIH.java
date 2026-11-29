package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.List;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class OHOICORIHCIHIRCCHHCIRHIIICOOIH extends RIIRCHROICOICIIOHCRRRIRRROCORI<Object> implements Serializable {
   static final OHOICORIHCIHIRCCHHCIRHIIICOOIH ROICOIICOIHCHIHOHICHCHHCIIRCHC = new OHOICORIHCIHIRCCHHCIRHIIICOOIH();
   private static final long ROIICIHICHCOCHHCCRHCHCRCHHICRC = 0L;

   @Override
   public int compare(@Nullable Object var1, @Nullable Object var2) {
      return 0;
   }

   @Override
   public <E> List<E> sortedCopy(Iterable<E> var1) {
      return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(var1);
   }

   @Override
   public <E> CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OCHHHRRCORHOOIICIROCOCIORICCOH(Iterable<E> var1) {
      return CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH(var1);
   }

   @Override
   public <S> RIIRCHROICOICIIOHCRRRIRRROCORI<S> ROORHHOHIRRIOCOIRCORRRICIOROCH() {
      return this;
   }

   private Object readResolve() {
      return ROICOIICOIHCHIHOHICHCHHCIIRCHC;
   }

   @Override
   public String toString() {
      return "Ordering.allEqual()";
   }
}
