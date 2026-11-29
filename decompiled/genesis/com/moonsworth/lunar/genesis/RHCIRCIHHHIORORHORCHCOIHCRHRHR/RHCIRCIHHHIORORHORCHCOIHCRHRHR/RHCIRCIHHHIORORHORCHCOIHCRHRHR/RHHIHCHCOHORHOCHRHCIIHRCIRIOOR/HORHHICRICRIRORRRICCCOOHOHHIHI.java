package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.util.AbstractSet;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

abstract class HORHHICRICRIRORRRICCCOOHOHHIHI<N> extends AbstractSet<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> {
   protected final N RRHHOCRRIRCCIIIIIORRRRIRHHOHII;
   protected final CRRCORCHIOCRROCCCHRORCOORCCRCI<N> OCOCCCIHHRRCCRRHICHRCICHCOCROC;

   HORHHICRICRIRORRRICCCOOHOHHIHI(CRRCORCHIOCRROCCCHRORCOORCCRCI<N> var1, N var2) {
      this.OCOCCCIHHRRCCRRHICHRCICHCOCROC = var1;
      this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII = (N)var2;
   }

   @Override
   public boolean remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public int size() {
      return this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.isDirected()
         ? this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.inDegree(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII)
            + this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.outDegree(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII)
            - (this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.successors(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII).contains(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII) ? 1 : 0)
         : this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.adjacentNodes(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII).size();
   }

   @Override
   public boolean contains(@Nullable Object var1) {
      if (!(var1 instanceof IROORICIORORHHCIRCHOCRHIOOCHHR)) {
         return false;
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
         if (this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.isDirected()) {
            if (!var2.isOrdered()) {
               return false;
            } else {
               Object var6 = var2.source();
               Object var7 = var2.target();
               return this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII.equals(var6)
                     && this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.successors(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII).contains(var7)
                  || this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII.equals(var7)
                     && this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.predecessors(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII).contains(var6);
            }
         } else if (var2.isOrdered()) {
            return false;
         } else {
            Set var3 = this.OCOCCCIHHRRCCRRHICHRCICHCOCROC.adjacentNodes(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII);
            Object var4 = var2.OOHOHORIICHOOIHOCCOCIIHCHIRCCR();
            Object var5 = var2.CHHORRRCIRRHRICRORHHOCHCIRHIOI();
            return this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII.equals(var5) && var3.contains(var4)
               || this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII.equals(var4) && var3.contains(var5);
         }
      }
   }
}
