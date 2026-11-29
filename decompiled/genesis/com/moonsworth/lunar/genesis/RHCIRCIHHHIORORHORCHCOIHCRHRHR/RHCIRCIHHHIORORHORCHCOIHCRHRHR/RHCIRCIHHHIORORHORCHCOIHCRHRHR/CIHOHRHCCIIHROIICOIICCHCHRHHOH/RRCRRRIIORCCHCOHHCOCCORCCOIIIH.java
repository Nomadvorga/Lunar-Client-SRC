package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.ListIterator;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class RRCRRRIIORCCHCOHHCOCCORCCOIIIH<F, T> extends IIHRORROCCCIOOHICIHRRROIIIOIOC<F, T> implements ListIterator<T> {
   RRCRRRIIORCCHCOHHCOCCORCCOIIIH(ListIterator<? extends F> var1) {
      super(var1);
   }

   private ListIterator<? extends F> backingIterator() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.cast(this.HIHIORHIIIOCIIRIIIRHCRHIHOOCRR);
   }

   @Override
   public final boolean hasPrevious() {
      return this.backingIterator().hasPrevious();
   }

   @Override
   public final T previous() {
      return this.transform((F)this.backingIterator().previous());
   }

   @Override
   public final int nextIndex() {
      return this.backingIterator().nextIndex();
   }

   @Override
   public final int previousIndex() {
      return this.backingIterator().previousIndex();
   }

   @Override
   public void set(T var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void add(T var1) {
      throw new UnsupportedOperationException();
   }
}
