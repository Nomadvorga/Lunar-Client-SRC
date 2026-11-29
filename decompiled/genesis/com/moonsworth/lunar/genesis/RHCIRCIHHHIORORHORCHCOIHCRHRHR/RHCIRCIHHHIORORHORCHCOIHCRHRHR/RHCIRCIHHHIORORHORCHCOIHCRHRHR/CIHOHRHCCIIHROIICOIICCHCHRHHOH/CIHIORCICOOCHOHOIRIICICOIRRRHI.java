package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
final class CIHIORCICOOCHOHOIRIICICOIRRRHI<E> extends HOHCIIORCRCOOHROHHCICROHIIIHIR<E> {
   static final CIHIORCICOOCHOHOIRIICICOIRRRHI<Comparable> IIRIORICIOOORIRHOIHHOCHCRCORHC = new CIHIORCICOOCHOHOIRIICICOIRRRHI<>(
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRIOHCOHCIOHCIHIOCCRCCHIROCOOR(), RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI()
   );
   private final transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> ROHICRHCOCOOIHOOOORRHRIIOIOCCC;

   CIHIORCICOOCHOHOIRIICICOIRRRHI(CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> var1, Comparator<? super E> var2) {
      super(var2);
      this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC = var1;
   }

   @Override
   Object[] internalArray() {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.internalArray();
   }

   @Override
   int internalArrayStart() {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.internalArrayStart();
   }

   @Override
   int internalArrayEnd() {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.internalArrayEnd();
   }

   @Override
   public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.COCHRCIRHHRCROOORIHRCIRHRHHCIH();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @Override
   public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> IIIHRHHIRHIOIIRRRHCIRRHICHRCOC() {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.COOHCRCICHCHCIORHCOOCHCCIOHOCC().COCHRCIRHHRCROOORIHRCIRHRHHCIH();
   }

   @Override
   public Spliterator<E> spliterator() {
      return this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().spliterator();
   }

   @Override
   public void forEach(Consumer<? super E> var1) {
      this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.forEach(var1);
   }

   @Override
   public int size() {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.size();
   }

   @Override
   public boolean contains(@Nullable Object var1) {
      try {
         return var1 != null && this.unsafeBinarySearch(var1) >= 0;
      } catch (ClassCastException var3) {
         return false;
      }
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      if (var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC) {
         var1 = ((CICCCORRCIIORIRHIRRCORRRCOIHCC)var1).elementSet();
      }

      if (OCRRCCIOIOHIIICHIHRCOOHRORHIOI.hasSameComparator(this.comparator(), (Iterable<?>)var1) && var1.size() > 1) {
         HIIRRCRRCIICRRIRICCOHRROHIOICO var2 = this.COCHRCIRHHRCROOORIHRCIRHRHHCIH();
         Iterator var3 = var1.iterator();
         if (!var2.hasNext()) {
            return false;
         } else {
            Object var4 = var3.next();
            Object var5 = var2.next();

            try {
               while (true) {
                  int var6 = this.unsafeCompare(var5, var4);
                  if (var6 < 0) {
                     if (!var2.hasNext()) {
                        return false;
                     }

                     var5 = var2.next();
                  } else if (var6 == 0) {
                     if (!var3.hasNext()) {
                        return true;
                     }

                     var4 = var3.next();
                  } else if (var6 > 0) {
                     return false;
                  }
               }
            } catch (ClassCastException | NullPointerException var7) {
               return false;
            }
         }
      } else {
         return super.containsAll((Collection<?>)var1);
      }
   }

   private int unsafeBinarySearch(Object var1) {
      return Collections.binarySearch(this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC, (E)var1, this.unsafeComparator());
   }

   @Override
   boolean isPartialView() {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.isPartialView();
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.copyIntoArray(var1, var2);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Set)) {
         return false;
      } else {
         Set var2 = (Set)var1;
         if (this.size() != var2.size()) {
            return false;
         } else if (this.isEmpty()) {
            return true;
         } else if (OCRRCCIOIOHIIICHIHRCOOHRORHIOI.hasSameComparator(this.ICCOIOIIHOICCIHHCHOICROCCHCCCH, var2)) {
            Iterator var3 = var2.iterator();

            try {
               HIIRRCRRCIICRRIRICCOHRROHIOICO var4 = this.COCHRCIRHHRCROOORIHRCIRHRHHCIH();

               while (var4.hasNext()) {
                  Object var5 = var4.next();
                  Object var6 = var3.next();
                  if (var6 == null || this.unsafeCompare(var5, var6) != 0) {
                     return false;
                  }
               }

               return true;
            } catch (ClassCastException var7) {
               return false;
            } catch (NoSuchElementException var8) {
               return false;
            }
         } else {
            return this.containsAll(var2);
         }
      }
   }

   @Override
   public E first() {
      if (this.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.get(0);
      }
   }

   @Override
   public E last() {
      if (this.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         return this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.get(this.size() - 1);
      }
   }

   @Override
   public E lower(E var1) {
      int var2 = this.headIndex((E)var1, false) - 1;
      return var2 == -1 ? null : this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.get(var2);
   }

   @Override
   public E floor(E var1) {
      int var2 = this.headIndex((E)var1, true) - 1;
      return var2 == -1 ? null : this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.get(var2);
   }

   @Override
   public E ceiling(E var1) {
      int var2 = this.tailIndex((E)var1, true);
      return var2 == this.size() ? null : this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.get(var2);
   }

   @Override
   public E higher(E var1) {
      int var2 = this.tailIndex((E)var1, false);
      return var2 == this.size() ? null : this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.get(var2);
   }

   @Override
   HOHCIIORCRCOOHROHHCICROHIIIHIR<E> CRRCORCHIOCRROCCCHRORCOORCCRCI(E var1, boolean var2) {
      return this.ROOCIRHOHIOCIHIHHHORIIHOCIOROH(0, this.headIndex((E)var1, var2));
   }

   int headIndex(E var1, boolean var2) {
      int var3 = Collections.binarySearch(
         this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            (E)var1
         ),
         this.comparator()
      );
      if (var3 >= 0) {
         return var2 ? var3 + 1 : var3;
      } else {
         return ~var3;
      }
   }

   @Override
   HOHCIIORCRCOOHROHHCICROHIIIHIR<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(E var1, boolean var2, E var3, boolean var4) {
      return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((E)var1, var2).CRRCORCHIOCRROCCCHRORCOORCCRCI((E)var3, var4);
   }

   @Override
   HOHCIIORCRCOOHROHHCICROHIIIHIR<E> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(E var1, boolean var2) {
      return this.ROOCIRHOHIOCIHIHHHORIIHOCIOROH(this.tailIndex((E)var1, var2), this.size());
   }

   int tailIndex(E var1, boolean var2) {
      int var3 = Collections.binarySearch(
         this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            (E)var1
         ),
         this.comparator()
      );
      if (var3 >= 0) {
         return var2 ? var3 : var3 + 1;
      } else {
         return ~var3;
      }
   }

   Comparator<Object> unsafeComparator() {
      return this.ICCOIOIIHOICCIHHCHOICROCCHCCCH;
   }

   CIHIORCICOOCHOHOIRIICICOIRRRHI<E> ROOCIRHOHIOCIHIHHHORIIHOCIOROH(int var1, int var2) {
      if (var1 == 0 && var2 == this.size()) {
         return this;
      } else {
         return var1 < var2
            ? new CIHIORCICOOCHOHOIRIICICOIRRRHI<>(
               this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(var1, var2), this.ICCOIOIIHOICCIHHCHOICROCCHCCCH
            )
            : IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(this.ICCOIOIIHOICCIHHCHOICROCCHCCCH);
      }
   }

   @Override
   int indexOf(@Nullable Object var1) {
      if (var1 == null) {
         return -1;
      } else {
         int var2;
         try {
            var2 = Collections.binarySearch(this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC, (E)var1, this.unsafeComparator());
         } catch (ClassCastException var4) {
            return -1;
         }

         return var2 >= 0 ? var2 : -1;
      }
   }

   @Override
   CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
      return (CIIRCOCIRRROCRCICORRRIOCRRIRRC<E>)(this.size() <= 1
         ? this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC
         : new ICIOORHRIRIRORIRCCHCRRRRHCRRRI<>(this, this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC));
   }

   @Override
   HOHCIIORCRCOOHROHHCICROHIIIHIR<E> OHIICCHORHIHHHIIIROIOCCRRCRROC() {
      Comparator var1 = Collections.reverseOrder(this.ICCOIOIIHOICCIHHCHOICROCCHCCCH);
      return this.isEmpty()
         ? IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1)
         : new CIHIORCICOOCHOHOIRIICICOIRRRHI<>(this.ROHICRHCOCOOIHOOOORRHRIIOIOCCC.COOHCRCICHCHCIORHCOOCHCCIOHOCC(), var1);
   }
}
