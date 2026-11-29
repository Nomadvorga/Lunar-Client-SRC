package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI<T> extends HIIRRCRRCIICRRIRICCOHRROHIOICO<T> {
   private ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR HIORCOOOHICOIRICRRIICOCHRIORIH = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NOT_READY;
   @Nullable
   private T next;

   protected ORHIICHHOORORCHROCCICIIICCRHHI() {
   }

   protected abstract T computeNext();

   @CanIgnoreReturnValue
   protected final T CRCROHRCORCCHIIORHCRIIRRRRCOCC() {
      this.HIORCOOOHICOIRICRRIICOCHRIORIH = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DONE;
      return null;
   }

   @CanIgnoreReturnValue
   @Override
   public final boolean hasNext() {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         this.HIORCOOOHICOIRICRRIICOCHRIORIH != ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FAILED
      );
      switch (this.HIORCOOOHICOIRICRRIICOCHRIORIH) {
         case DONE:
            return false;
         case READY:
            return true;
         default:
            return this.tryToComputeNext();
      }
   }

   private boolean tryToComputeNext() {
      this.HIORCOOOHICOIRICRRIICOCHRIORIH = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FAILED;
      this.next = this.computeNext();
      if (this.HIORCOOOHICOIRICRRIICOCHRIORIH != ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DONE) {
         this.HIORCOOOHICOIRICRRIICOCHRIORIH = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.READY;
         return true;
      } else {
         return false;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public final T next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         this.HIORCOOOHICOIRICRRIICOCHRIORIH = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NOT_READY;
         Object var1 = this.next;
         this.next = null;
         return (T)var1;
      }
   }

   public final T HRRORHROCIORROCOCHIOIIHRRIRRHH() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return this.next;
      }
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      READY,
      NOT_READY,
      DONE,
      FAILED;
   }
}
