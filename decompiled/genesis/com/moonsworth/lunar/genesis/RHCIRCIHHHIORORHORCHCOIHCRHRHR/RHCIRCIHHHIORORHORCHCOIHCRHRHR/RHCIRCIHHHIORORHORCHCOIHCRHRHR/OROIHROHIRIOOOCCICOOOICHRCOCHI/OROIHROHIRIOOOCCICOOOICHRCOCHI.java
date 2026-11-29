package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI<T> implements Iterator<T> {
   private OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCIOCCIRICRHHIIHRCIHHOHOOOOROO = OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NOT_READY;
   @Nullable
   private T next;

   protected OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   protected abstract T computeNext();

   @CanIgnoreReturnValue
   @Nullable
   protected final T IHOHCIOCHCOCCHOOOHOHIRORRCCORH() {
      this.HCIOCCIRICRHHIIHRCIHHOHOOOOROO = OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DONE;
      return null;
   }

   @Override
   public final boolean hasNext() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.HCIOCCIRICRHHIIHRCIHHOHOOOOROO != OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FAILED);
      switch (this.HCIOCCIRICRHHIIHRCIHHOHOOOOROO) {
         case DONE:
            return false;
         case READY:
            return true;
         default:
            return this.tryToComputeNext();
      }
   }

   private boolean tryToComputeNext() {
      this.HCIOCCIRICRHHIIHRCIHHOHOOOOROO = OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FAILED;
      this.next = this.computeNext();
      if (this.HCIOCCIRICRHHIIHRCIHHOHOOOOROO != OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DONE) {
         this.HCIOCCIRICRHHIIHRCIHHOHOOOOROO = OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.READY;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public final T next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         this.HCIOCCIRICRHHIIHRCIHHOHOOOOROO = OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NOT_READY;
         Object var1 = this.next;
         this.next = null;
         return (T)var1;
      }
   }

   @Override
   public final void remove() {
      throw new UnsupportedOperationException();
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      READY,
      NOT_READY,
      DONE,
      FAILED;
   }
}
