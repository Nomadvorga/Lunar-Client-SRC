package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR<C extends Comparable> implements CCIORHHIIICOIHCICHROIRCIRICCHC<C> {
   @Override
   public boolean contains(C var1) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((C)var1) != null;
   }

   @Override
   public abstract IROOHRICRICIIIIIRHOHCRRRICHORO<C> RHCIRCIHHHIORORHORCHCOIHCRHRHR(C var1);

   @Override
   public boolean isEmpty() {
      return this.asRanges().isEmpty();
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROOHRICRICIIIIIRHOHCRRRICHORO<C> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(IROOHRICRICIIIIIRHOHCRRRICHORO<C> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void clear() {
      this.OROIHROHIRIOOOCCICOOOICHRCOCHI(IROOHRICRICIIIIIRHOHCRRRICHORO.OIIOIHIOCCHCIROHOOIHHCOIIOHCRH());
   }

   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CCIORHHIIICOIHCICHROIRCIRICCHC<C> var1) {
      return this.enclosesAll(var1.asRanges());
   }

   @Override
   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(CCIORHHIIICOIHCICHROIRCIRICCHC<C> var1) {
      this.addAll(var1.asRanges());
   }

   @Override
   public void ORHIICHHOORORCHROCCICIIICCRHHI(CCIORHHIIICOIHCICHROIRCIRICCHC<C> var1) {
      this.removeAll(var1.asRanges());
   }

   @Override
   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(IROOHRICRICIIIIIRHOHCRRRICHORO<C> var1) {
      return !this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1).isEmpty();
   }

   @Override
   public abstract boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(IROOHRICRICIIIIIRHOHCRRRICHORO<C> var1);

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof CCIORHHIIICOIHCICHROIRCIRICCHC) {
         CCIORHHIIICOIHCICHROIRCIRICCHC var2 = (CCIORHHIIICOIHCICHROIRCIRICCHC)var1;
         return this.asRanges().equals(var2.asRanges());
      } else {
         return false;
      }
   }

   @Override
   public final int hashCode() {
      return this.asRanges().hashCode();
   }

   @Override
   public final String toString() {
      return this.asRanges().toString();
   }
}
