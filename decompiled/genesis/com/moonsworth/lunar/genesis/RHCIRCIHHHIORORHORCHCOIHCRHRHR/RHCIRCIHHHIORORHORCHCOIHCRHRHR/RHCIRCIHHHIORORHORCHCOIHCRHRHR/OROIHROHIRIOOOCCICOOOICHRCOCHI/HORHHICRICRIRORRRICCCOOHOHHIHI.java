package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.util.Iterator;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class HORHHICRICRIRORRRICCCOOHOHHIHI<T> extends IHCOHCICCORIIRCIRIORIICICHOIRC<Iterable<T>> implements Serializable {
   final IHCOHCICCORIIRCIRIORIICICHOIRC<? super T> CCORRRRRCCRHRRRCCHIHHCIOOHICIC;
   private static final long CICIOCHIRCHRIHICIHHOHHOIOOORCR = 1L;

   HORHHICRICRIRORRRICCCOOHOHHIHI(IHCOHCICCORIIRCIRIORIICICHOIRC<? super T> var1) {
      this.CCORRRRRCCRHRRRCCHIHHCIOOHICIC = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
   }

   protected boolean doEquivalent(Iterable<T> var1, Iterable<T> var2) {
      Iterator var3 = var1.iterator();
      Iterator var4 = var2.iterator();

      while (var3.hasNext() && var4.hasNext()) {
         if (!this.CCORRRRRCCRHRRRCCHIHHCIOOHICIC.RORCHCRHRCIRHCHROIRCOCCICRHOIR((T)var3.next(), (T)var4.next())) {
            return false;
         }
      }

      return !var3.hasNext() && !var4.hasNext();
   }

   protected int doHash(Iterable<T> var1) {
      int var2 = 78721;

      for (Object var4 : var1) {
         var2 = var2 * 24943 + this.CCORRRRRCCRHRRRCCHIHHCIOOHICIC.CRRIOOIOHICROIIHOROHOCRIRHRRHC((T)var4);
      }

      return var2;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 instanceof HORHHICRICRIRORRRICCCOOHOHHIHI) {
         HORHHICRICRIRORRRICCCOOHOHHIHI var2 = (HORHHICRICRIRORRRICCCOOHOHHIHI)var1;
         return this.CCORRRRRCCRHRRRCCHIHHCIOOHICIC.equals(var2.CCORRRRRCCRHRRRCCHIHHCIOOHICIC);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.CCORRRRRCCRHRRRCCHIHHCIOOHICIC.hashCode() ^ 1185147655;
   }

   @Override
   public String toString() {
      return this.CCORRRRRCCRHRRRCCHIHHCIOOHICIC + ".pairwise()";
   }
}
