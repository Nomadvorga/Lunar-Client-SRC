package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class RCOCICIRRIRHHCRHCIORHIROIOOCCI<E> extends IOIRHRCORCORHCHIIIOOCHIRICCCRC<E> implements CICCCORRCIIORIRHIRRCORRRCOIHCC<E> {
   protected RCOCICIRRIRHHCRHCIORHIROIOOCCI() {
   }

   protected abstract CICCCORRCIIORIRHIRRCORRRCOIHCC<E> HRCRCHOIOHIRCOHOIOCRORIROIICII();

   @Override
   public int count(Object var1) {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().count(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public int add(E var1, int var2) {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().add((E)var1, var2);
   }

   @CanIgnoreReturnValue
   @Override
   public int remove(Object var1, int var2) {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().remove(var1, var2);
   }

   @Override
   public Set<E> elementSet() {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().elementSet();
   }

   @Override
   public Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entrySet() {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().entrySet();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return var1 == this || this.HRCRCHOIOHIRCOHOIOCRORIROIICII().equals(var1);
   }

   @Override
   public int hashCode() {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().hashCode();
   }

   @CanIgnoreReturnValue
   @Override
   public int setCount(E var1, int var2) {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().setCount((E)var1, var2);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean setCount(E var1, int var2, int var3) {
      return this.HRCRCHOIOHIRCOHOIOCRORIROIICII().setCount((E)var1, var2, var3);
   }

   @Override
   protected boolean standardContains(@Nullable Object var1) {
      return this.count(var1) > 0;
   }

   @Override
   protected void standardClear() {
      CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(this.entrySet().iterator());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected int standardCount(@Nullable Object var1) {
      for (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 : this.entrySet()) {
         if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
            var3.getElement(), var1
         )) {
            return var3.getCount();
         }
      }

      return 0;
   }

   protected boolean standardAdd(E var1) {
      this.add((E)var1, 1);
      return true;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @Override
   protected boolean standardAddAll(Collection<? extends E> var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   @Override
   protected boolean standardRemove(Object var1) {
      return this.remove(var1, 1) > 0;
   }

   @Override
   protected boolean standardRemoveAll(Collection<?> var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this, var1);
   }

   @Override
   protected boolean standardRetainAll(Collection<?> var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI(this, var1);
   }

   protected int standardSetCount(E var1, int var2) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, (E)var1, var2);
   }

   protected boolean standardSetCount(E var1, int var2, int var3) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, (E)var1, var2, var3);
   }

   protected Iterator<E> standardIterator() {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI(this);
   }

   protected int standardSize() {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.CCCRIROROCORHRRIIOCIOHRCROIOHH(this);
   }

   protected boolean standardEquals(@Nullable Object var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   protected int standardHashCode() {
      return this.entrySet().hashCode();
   }

   @Override
   protected String standardToString() {
      return this.entrySet().toString();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI<E> {
      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RHHCHIORCRICHHROOCHCRIHOCIRCHH() {
         return RCOCICIRRIRHHCRHCIORHIROIOOCCI.this;
      }

      @Override
      public Iterator<E> iterator() {
         return ROCCCRCCICIHCICHCIROHOCCICCHCI.elementIterator(this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().entrySet().iterator());
      }
   }
}
