package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ListIterator;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class RCRHCHOORIOOIHHCIIIROHIOIOOCCO<E> extends CRCIIOHOIROCOOHIRIOHCCIOIIRRIC<E> implements ListIterator<E> {
   protected RCRHCHOORIOOIHHCIIIROHIOIOOCCO() {
   }

   protected abstract ListIterator<E> delegate();

   @Override
   public void add(E var1) {
      this.delegate().add((E)var1);
   }

   @Override
   public boolean hasPrevious() {
      return this.delegate().hasPrevious();
   }

   @Override
   public int nextIndex() {
      return this.delegate().nextIndex();
   }

   @CanIgnoreReturnValue
   @Override
   public E previous() {
      return this.delegate().previous();
   }

   @Override
   public int previousIndex() {
      return this.delegate().previousIndex();
   }

   @Override
   public void set(E var1) {
      this.delegate().set((E)var1);
   }
}
