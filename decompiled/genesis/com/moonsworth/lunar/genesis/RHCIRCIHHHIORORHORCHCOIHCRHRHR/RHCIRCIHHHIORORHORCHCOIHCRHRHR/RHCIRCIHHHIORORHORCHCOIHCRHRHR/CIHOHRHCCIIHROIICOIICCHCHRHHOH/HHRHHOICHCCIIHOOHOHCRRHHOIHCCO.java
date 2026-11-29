package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.Weak;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<E> extends AbstractQueue<E> {
   private final HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<E>.OROIHROHIRIOOOCCICOOOICHRCOCHI CROHIHHOIROHCRCROOIOIRRRHOCRRI;
   private final HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<E>.OROIHROHIRIOOOCCICOOOICHRCOCHI OCRRICRRHOIHCOORRRCHHHHRRIROHO;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   final int IRIRORRIROROHHCRCROOCIRCIHHHHR;
   private Object[] queue;
   private int size;
   private int modCount;
   private static final int OCHRHHOCCHIIRHCCRRCOIROROCRCCC = 1431655765;
   private static final int IOHCHOCRHIOCROHOCCIOHCOOCHIHHR = -1431655766;
   private static final int HOCIIIHIHHCHRRCCROHIOCIIROIRII = 11;

   public static <E extends Comparable<E>> HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<E> CCRHCCOOHOCROHIHIHROOHORCIIOOH() {
      return new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI())
         .CCRHCCOOHOCROHIHIHROOHORCIIOOH();
   }

   public static <E extends Comparable<E>> HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<E> RRIICOOICHCROIHHHOHROHOIOROORH(Iterable<? extends E> var0) {
      return new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI())
         .RRIICOOICHCROIHHHOHROHOIOROORH(var0);
   }

   public static <B> HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<B> HORHHICRICRIRORRRICCCOOHOHHIHI(Comparator<B> var0) {
      return new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0);
   }

   public static HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<Comparable> HCIRCHOOOORCOHIIOCIICOHHHHHORO(int var0) {
      return new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<Comparable>(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI())
         .HCIRCHOOOORCOHIIOCIICOHHHHHORO(var0);
   }

   public static HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<Comparable> ROICIRIRIRHIICHHRHCOIHHOOCRCOH(int var0) {
      return new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<Comparable>(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI())
         .ROICIRIRIRHIICHHRHCOIHHOOCRCOH(var0);
   }

   private HHRHHOICHCCIIHOOHOHCRRHHOIHCCO(HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<? super E> var1, int var2) {
      RIIRCHROICOICIIOHCRRRIRRROCORI var3 = var1.ROCCHCIRRHOCHORRICICCOOHHCIROR();
      this.CROHIHHOIROHCRCROOIOIRRRHOCRRI = new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3);
      this.OCRRICRRHOIHCOORRRCHHHHRRIROHO = new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3.ROORHHOHIRRIOCOIRCORRRICIOROCH());
      this.CROHIHHOIROHCRCROOIOIRRRHOCRRI.ORORHCRHCIHCHROHCCCCOOICICHIII = this.OCRRICRRHOIHCOORRRCHHHHRRIROHO;
      this.OCRRICRRHOIHCOORRRCHHHHRRIROHO.ORORHCRHCIHCHROHCCCCOOICICHIII = this.CROHIHHOIROHCRCROOIOIRRRHOCRRI;
      this.IRIRORRIROROHHCRCROOCIRCIHHHHR = var1.maximumSize;
      this.queue = new Object[var2];
   }

   @Override
   public int size() {
      return this.size;
   }

   @CanIgnoreReturnValue
   @Override
   public boolean add(E var1) {
      this.offer((E)var1);
      return true;
   }

   @CanIgnoreReturnValue
   @Override
   public boolean addAll(Collection<? extends E> var1) {
      boolean var2 = false;

      for (Object var4 : var1) {
         this.offer((E)var4);
         var2 = true;
      }

      return var2;
   }

   @CanIgnoreReturnValue
   @Override
   public boolean offer(E var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.modCount++;
      int var2 = this.size++;
      this.growIfNeeded();
      this.OCROOCCHHROCHIOCHHRIHRORCRROHI(var2).bubbleUp(var2, (E)var1);
      return this.size <= this.IRIRORRIROROHHCRCROOCIRCIHHHHR || this.pollLast() != var1;
   }

   @CanIgnoreReturnValue
   @Override
   public E poll() {
      return this.isEmpty() ? null : this.removeAndGet(0);
   }

   E elementData(int var1) {
      return (E)this.queue[var1];
   }

   @Override
   public E peek() {
      return this.isEmpty() ? null : this.elementData(0);
   }

   private int getMaxElementIndex() {
      switch (this.size) {
         case 1:
            return 0;
         case 2:
            return 1;
         default:
            return this.OCRRICRRHOIHCOORRRCHHHHRRIROHO.compareElements(1, 2) <= 0 ? 1 : 2;
      }
   }

   @CanIgnoreReturnValue
   public E pollFirst() {
      return this.poll();
   }

   @CanIgnoreReturnValue
   public E removeFirst() {
      return this.remove();
   }

   public E peekFirst() {
      return this.peek();
   }

   @CanIgnoreReturnValue
   public E pollLast() {
      return this.isEmpty() ? null : this.removeAndGet(this.getMaxElementIndex());
   }

   @CanIgnoreReturnValue
   public E removeLast() {
      if (this.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         return this.removeAndGet(this.getMaxElementIndex());
      }
   }

   public E peekLast() {
      return this.isEmpty() ? null : this.elementData(this.getMaxElementIndex());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   @CanIgnoreReturnValue
   HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI<E> CRIHICRIIROOIOHHHRIHRHHHRIIHCI(int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
         var1, this.size
      );
      this.modCount++;
      this.size--;
      if (this.size == var1) {
         this.queue[this.size] = null;
         return null;
      } else {
         Object var2 = this.elementData(this.size);
         int var3 = this.OCROOCCHHROCHIOCHHRIHRORCRROHI(this.size).swapWithConceptuallyLastElement((E)var2);
         if (var3 == var1) {
            this.queue[this.size] = null;
            return null;
         } else {
            Object var4 = this.elementData(this.size);
            this.queue[this.size] = null;
            HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI var5 = this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1, (E)var4);
            if (var3 < var1) {
               return var5 == null
                  ? new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI<>((E)var2, (E)var4)
                  : new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI<>((E)var2, var5.HIHHOCRHICHOIICCRHHHCRIICIHIHR);
            } else {
               return var5;
            }
         }
      }
   }

   private HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI<E> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int var1, E var2) {
      HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.OCROOCCHHROCHIOCHHRIHRORCRROHI(var1);
      int var4 = var3.fillHoleAt(var1);
      int var5 = var3.bubbleUpAlternatingLevels(var4, (E)var2);
      if (var5 == var4) {
         return var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4, (E)var2);
      } else {
         return var5 < var1 ? new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI<>((E)var2, this.elementData(var1)) : null;
      }
   }

   private E removeAndGet(int var1) {
      Object var2 = this.elementData(var1);
      this.CRIHICRIIROOIOHHHRIHRHHHRIIHCI(var1);
      return (E)var2;
   }

   private HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<E>.OROIHROHIRIOOOCCICOOOICHRCOCHI OCROOCCHHROCHIOCHHRIHRORCRROHI(int var1) {
      return isEvenLevel(var1) ? this.CROHIHHOIROHCRCROOIOIRRRHOCRRI : this.OCRRICRRHOIHCOORRRCHHHHRRIROHO;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static boolean isEvenLevel(int var0) {
      int var1 = ~(~(var0 + 1));
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         var1 > 0, "negative index"
      );
      return (var1 & 1431655765) > (var1 & -1431655766);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   boolean isIntact() {
      for (int var1 = 1; var1 < this.size; var1++) {
         if (!this.OCROOCCHHROCHIOCHHRIHRORCRROHI(var1).verifyIndex(var1)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public Iterator<E> iterator() {
      return new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   @Override
   public void clear() {
      for (int var1 = 0; var1 < this.size; var1++) {
         this.queue[var1] = null;
      }

      this.size = 0;
   }

   @Override
   public Object[] toArray() {
      Object[] var1 = new Object[this.size];
      System.arraycopy(this.queue, 0, var1, 0, this.size);
      return var1;
   }

   public Comparator<? super E> comparator() {
      return this.CROHIHHOIROHCRCROOIOIRRRHOCRRI.CIROOCRIIIRHIICOOHICCOHIHIRHCC;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   int capacity() {
      return this.queue.length;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static int initialQueueSize(int var0, int var1, Iterable<?> var2) {
      int var3 = var0 == -1 ? 11 : var0;
      if (var2 instanceof Collection) {
         int var4 = ((Collection)var2).size();
         var3 = Math.max(var3, var4);
      }

      return capAtMaximumSize(var3, var1);
   }

   private void growIfNeeded() {
      if (this.size > this.queue.length) {
         int var1 = this.calculateNewCapacity();
         Object[] var2 = new Object[var1];
         System.arraycopy(this.queue, 0, var2, 0, this.queue.length);
         this.queue = var2;
      }
   }

   private int calculateNewCapacity() {
      int var1 = this.queue.length;
      int var2 = var1 < 64
         ? (var1 + 1) * 2
         : com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.checkedMultiply(
            var1 / 2, 3
         );
      return capAtMaximumSize(var2, this.IRIRORRIROROHHCRCROOCIRCIHHHHR);
   }

   private static int capAtMaximumSize(int var0, int var1) {
      return Math.min(var0 - 1, var1) + 1;
   }

   private class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements Iterator<E> {
      private int cursor = -1;
      private int nextCursor = -1;
      private int expectedModCount = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.modCount;
      @Nullable
      private Queue<E> forgetMeNot;
      @Nullable
      private List<E> skipMe;
      @Nullable
      private E lastFromForgetMeNot;
      private boolean canRemove;

      private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      }

      @Override
      public boolean hasNext() {
         this.checkModCount();
         this.nextNotInSkipMe(this.cursor + 1);
         return this.nextCursor < HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size() || this.forgetMeNot != null && !this.forgetMeNot.isEmpty();
      }

      @Override
      public E next() {
         this.checkModCount();
         this.nextNotInSkipMe(this.cursor + 1);
         if (this.nextCursor < HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size()) {
            this.cursor = this.nextCursor;
            this.canRemove = true;
            return HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(this.cursor);
         } else {
            if (this.forgetMeNot != null) {
               this.cursor = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size();
               this.lastFromForgetMeNot = this.forgetMeNot.poll();
               if (this.lastFromForgetMeNot != null) {
                  this.canRemove = true;
                  return this.lastFromForgetMeNot;
               }
            }

            throw new NoSuchElementException("iterator moved past last element in queue.");
         }
      }

      @Override
      public void remove() {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.canRemove);
         this.checkModCount();
         this.canRemove = false;
         this.expectedModCount++;
         if (this.cursor < HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size()) {
            HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI var1 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.CRIHICRIIROOIOHHHRIHRHHHRIIHCI(this.cursor);
            if (var1 != null) {
               if (this.forgetMeNot == null) {
                  this.forgetMeNot = new ArrayDeque<>();
                  this.skipMe = new ArrayList<>(3);
               }

               if (!this.foundAndRemovedExactReference(this.skipMe, var1.HOHOIOCRIHIHRHHCCRCROOCICIORCI)) {
                  this.forgetMeNot.add(var1.HOHOIOCRIHIHRHHCCRCROOCICIORCI);
               }

               if (!this.foundAndRemovedExactReference(this.forgetMeNot, var1.HIHHOCRHICHOIICCRHHHCRIICIHIHR)) {
                  this.skipMe.add(var1.HIHHOCRHICHOIICCRHHHCRIICIHIHR);
               }
            }

            this.cursor--;
            this.nextCursor--;
         } else {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
               this.removeExact(this.lastFromForgetMeNot)
            );
            this.lastFromForgetMeNot = null;
         }
      }

      private boolean foundAndRemovedExactReference(Iterable<E> var1, E var2) {
         Iterator var3 = var1.iterator();

         while (var3.hasNext()) {
            Object var4 = var3.next();
            if (var4 == var2) {
               var3.remove();
               return true;
            }
         }

         return false;
      }

      private boolean removeExact(Object var1) {
         for (int var2 = 0; var2 < HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size; var2++) {
            if (HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var2] == var1) {
               HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.CRIHICRIIROOIOHHHRIHRHHHRIIHCI(var2);
               return true;
            }
         }

         return false;
      }

      private void checkModCount() {
         if (HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
         }
      }

      private void nextNotInSkipMe(int var1) {
         if (this.nextCursor < var1) {
            if (this.skipMe != null) {
               while (
                  var1 < HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size()
                     && this.foundAndRemovedExactReference(this.skipMe, HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var1))
               ) {
                  var1++;
               }
            }

            this.nextCursor = var1;
         }
      }
   }

   static class ORHIICHHOORORCHROCCICIIICCRHHI<E> {
      final E HOHOIOCRIHIHRHHCCRCROOCICIORCI;
      final E HIHHOCRHICHOIICCRHHHCRIICIHIHR;

      ORHIICHHOORORCHROCCICIIICCRHHI(E var1, E var2) {
         this.HOHOIOCRIHIHRHHCCRCROOCICIORCI = (E)var1;
         this.HIHHOCRHICHOIICCRHHHCRIICIHIHR = (E)var2;
      }
   }

   private class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      final RIIRCHROICOICIIOHCRRRIRRROCORI<E> CIROOCRIIIRHIICOOHICCOHIHIRHCC;
      @Weak
      HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<E>.OROIHROHIRIOOOCCICOOOICHRCOCHI ORORHCRHCIHCHROHCCCCOOICICHIII;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(RIIRCHROICOICIIOHCRRRIRRROCORI<E> var2) {
         this.CIROOCRIIIRHIICOOHICCOHIHIRHCC = var2;
      }

      int compareElements(int var1, int var2) {
         return this.CIROOCRIIIRHIICOOHICCOHIHIRHCC
            .compare(HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var1), HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var2));
      }

      HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, int var2, E var3) {
         int var4 = this.crossOver(var2, (E)var3);
         if (var4 == var2) {
            return null;
         } else {
            Object var5;
            if (var4 < var1) {
               var5 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var1);
            } else {
               var5 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(this.getParentIndex(var1));
            }

            return this.ORORHCRHCIHCHROHCCCCOOICICHIII.bubbleUpAlternatingLevels(var4, (E)var3) < var1
               ? new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.ORHIICHHOORORCHROCCICIIICCRHHI<>((E)var3, (E)var5)
               : null;
         }
      }

      void bubbleUp(int var1, E var2) {
         int var3 = this.crossOverUp(var1, (E)var2);
         HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var4;
         if (var3 == var1) {
            var4 = this;
         } else {
            var1 = var3;
            var4 = this.ORORHCRHCIHCHROHCCCCOOICICHIII;
         }

         var4.bubbleUpAlternatingLevels(var1, (E)var2);
      }

      @CanIgnoreReturnValue
      int bubbleUpAlternatingLevels(int var1, E var2) {
         while (var1 > 2) {
            int var3 = this.getGrandparentIndex(var1);
            Object var4 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var3);
            if (this.CIROOCRIIIRHIICOOHICCOHIHIRHCC.compare((E)var4, (E)var2) > 0) {
               HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var1] = var4;
               var1 = var3;
               continue;
            }
            break;
         }

         HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var1] = var2;
         return var1;
      }

      int findMin(int var1, int var2) {
         if (var1 >= HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size) {
            return -1;
         } else {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
               var1 > 0
            );
            int var3 = Math.min(var1, HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size - var2) + var2;
            int var4 = var1;

            for (int var5 = var1 + 1; var5 < var3; var5++) {
               if (this.compareElements(var5, var4) < 0) {
                  var4 = var5;
               }
            }

            return var4;
         }
      }

      int findMinChild(int var1) {
         return this.findMin(this.getLeftChildIndex(var1), 2);
      }

      int findMinGrandChild(int var1) {
         int var2 = this.getLeftChildIndex(var1);
         return var2 < 0 ? -1 : this.findMin(this.getLeftChildIndex(var2), 4);
      }

      int crossOverUp(int var1, E var2) {
         if (var1 == 0) {
            HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[0] = var2;
            return 0;
         } else {
            int var3 = this.getParentIndex(var1);
            Object var4 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var3);
            if (var3 != 0) {
               int var5 = this.getParentIndex(var3);
               int var6 = this.getRightChildIndex(var5);
               if (var6 != var3 && this.getLeftChildIndex(var6) >= HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size) {
                  Object var7 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var6);
                  if (this.CIROOCRIIIRHIICOOHICCOHIHIRHCC.compare((E)var7, (E)var4) < 0) {
                     var3 = var6;
                     var4 = var7;
                  }
               }
            }

            if (this.CIROOCRIIIRHIICOOHICCOHIHIRHCC.compare((E)var4, (E)var2) < 0) {
               HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var1] = var4;
               HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var3] = var2;
               return var3;
            } else {
               HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var1] = var2;
               return var1;
            }
         }
      }

      int swapWithConceptuallyLastElement(E var1) {
         int var2 = this.getParentIndex(HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size);
         if (var2 != 0) {
            int var3 = this.getParentIndex(var2);
            int var4 = this.getRightChildIndex(var3);
            if (var4 != var2 && this.getLeftChildIndex(var4) >= HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size) {
               Object var5 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var4);
               if (this.CIROOCRIIIRHIICOOHICCOHIHIRHCC.compare((E)var5, (E)var1) < 0) {
                  HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var4] = var1;
                  HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size] = var5;
                  return var4;
               }
            }
         }

         return HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size;
      }

      int crossOver(int var1, E var2) {
         int var3 = this.findMinChild(var1);
         if (var3 > 0 && this.CIROOCRIIIRHIICOOHICCOHIHIRHCC.compare(HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var3), (E)var2) < 0) {
            HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var1] = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var3);
            HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var3] = var2;
            return var3;
         } else {
            return this.crossOverUp(var1, (E)var2);
         }
      }

      int fillHoleAt(int var1) {
         int var2;
         while ((var2 = this.findMinGrandChild(var1)) > 0) {
            HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.queue[var1] = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.elementData(var2);
            var1 = var2;
         }

         return var1;
      }

      private boolean verifyIndex(int var1) {
         if (this.getLeftChildIndex(var1) < HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size && this.compareElements(var1, this.getLeftChildIndex(var1)) > 0) {
            return false;
         } else if (this.getRightChildIndex(var1) < HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.this.size && this.compareElements(var1, this.getRightChildIndex(var1)) > 0) {
            return false;
         } else {
            return var1 > 0 && this.compareElements(var1, this.getParentIndex(var1)) > 0
               ? false
               : var1 <= 2 || this.compareElements(this.getGrandparentIndex(var1), var1) <= 0;
         }
      }

      private int getLeftChildIndex(int var1) {
         return var1 * 2 + 1;
      }

      private int getRightChildIndex(int var1) {
         return var1 * 2 + 2;
      }

      private int getParentIndex(int var1) {
         return (var1 - 1) / 2;
      }

      private int getGrandparentIndex(int var1) {
         return this.getParentIndex(this.getParentIndex(var1));
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<B> {
      private static final int HOOIIIICHHOOOIIROIICICHOIOHOHR = -1;
      private final Comparator<B> IIRCHHOIRIHIRRRHRCHHCHCOROIRHI;
      private int expectedSize = -1;
      private int maximumSize = Integer.MAX_VALUE;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Comparator<B> var1) {
         this.IIRCHHOIRIHIRRRHRCHHCHCOROIRHI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @CanIgnoreReturnValue
      public HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<B> HCIRCHOOOORCOHIIOCIICOHHHHHORO(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var1 >= 0
         );
         this.expectedSize = var1;
         return this;
      }

      @CanIgnoreReturnValue
      public HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<B> ROICIRIRIRHIICHHRHCOIHHOOCRCOH(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var1 > 0
         );
         this.maximumSize = var1;
         return this;
      }

      public <T extends B> HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<T> CCRHCCOOHOCROHIHIHROOHORCIIOOH() {
         return this.RRIICOOICHCROIHHHOHROHOIOROORH(Collections.emptySet());
      }

      public <T extends B> HHRHHOICHCCIIHOOHOHCRRHHOIHCCO<T> RRIICOOICHCROIHHHOHROHOIOROORH(Iterable<? extends T> var1) {
         HHRHHOICHCCIIHOOHOHCRRHHOIHCCO var2 = new HHRHHOICHCCIIHOOHOHCRRHHOIHCCO(
            this, HHRHHOICHCCIIHOOHOHCRRHHOIHCCO.initialQueueSize(this.expectedSize, this.maximumSize, var1)
         );

         for (Object var4 : var1) {
            var2.offer(var4);
         }

         return var2;
      }

      private <T extends B> RIIRCHROICOICIIOHCRRRIRRROCORI<T> ROCCHCIRRHOCHORRICICCOOHHCIROR() {
         return RIIRCHROICOICIIOHCRRRIRRROCORI.COCRRIIORICRHHIIIIORHRCHRIOCHR(this.IIRCHHOIRIHIRRRHRCHHCHCOROIRHI);
      }
   }
}
