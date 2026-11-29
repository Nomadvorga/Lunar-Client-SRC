package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class RRRROCIICIHHCCOHRCHCCOIHOHCHOH {
   private RRRROCIICIHHCCOHRCHCCOIHOHCHOH() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> ArrayList<E> newArrayList() {
      return new ArrayList<>();
   }

   @SafeVarargs
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> ArrayList<E> newArrayList(E... var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      int var1 = computeArrayListCapacity(var0.length);
      ArrayList var2 = new ArrayList(var1);
      Collections.addAll(var2, (E[])var0);
      return var2;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> ArrayList<E> newArrayList(Iterable<? extends E> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return var0 instanceof Collection ? new ArrayList<>(HCCOHCHROCCHIOOHCORCHCOORICRIO.cast(var0)) : newArrayList(var0.iterator());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> ArrayList<E> newArrayList(Iterator<? extends E> var0) {
      ArrayList var1 = newArrayList();
      CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.addAll(var1, var0);
      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static int computeArrayListCapacity(int var0) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var0, "arraySize");
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(
         5L + (long)var0 + (long)(var0 / 10)
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> ArrayList<E> newArrayListWithCapacity(int var0) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var0, "initialArraySize");
      return new ArrayList<>(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> ArrayList<E> newArrayListWithExpectedSize(int var0) {
      return new ArrayList<>(computeArrayListCapacity(var0));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> LinkedList<E> newLinkedList() {
      return new LinkedList<>();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E> LinkedList<E> newLinkedList(Iterable<? extends E> var0) {
      LinkedList var1 = newLinkedList();
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var1, var0);
      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList() {
      return new CopyOnWriteArrayList<>();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList(Iterable<? extends E> var0) {
      Object var1 = var0 instanceof Collection ? HCCOHCHROCCHIOOHCORCHCOORICRIO.cast(var0) : newArrayList(var0);
      return new CopyOnWriteArrayList<>((Collection<? extends E>)var1);
   }

   public static <E> List<E> asList(@Nullable E var0, E[] var1) {
      return new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.ORHIICHHOORORCHROCCICIIICCRHHI<>((E)var0, (E[])var1);
   }

   public static <E> List<E> asList(@Nullable E var0, @Nullable E var1, E[] var2) {
      return new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.IHCOHCICCORIIRCIRIORIICICHOIRC<>((E)var0, (E)var1, (E[])var2);
   }

   public static <B> List<List<B>> cartesianProduct(List<? extends List<? extends B>> var0) {
      return CRORHCOICCROICICCIOHROHOCIROOR.create(var0);
   }

   @SafeVarargs
   public static <B> List<List<B>> cartesianProduct(List<? extends B>... var0) {
      return cartesianProduct(Arrays.asList(var0));
   }

   public static <F, T> List<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      List<F> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> var1
   ) {
      return (List<T>)(var0 instanceof RandomAccess
         ? new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CRROROCORRCIRRHIIORHICIRIHICIH<>(var0, var1)
         : new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RORCHCRHRCIRHCHROIRCOCCICRHOIR<>(var0, var1));
   }

   public static <T> List<List<T>> partition(List<T> var0, int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 > 0
      );
      return (List<List<T>>)(var0 instanceof RandomAccess
         ? new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RCOORCCHCORROOCRICIICHHOIOROOI<>(var0, var1)
         : new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var0, var1));
   }

   public static CIIRCOCIRRROCRCICORRRIOCRRIRRC<Character> RIORHRHHOOOCICCCCOCIHHCROHOHRR(String var0) {
      return new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.OCHHHRRCORHOOIICIROCOCIORICCOH(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         )
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static List<Character> charactersOf(CharSequence var0) {
      return new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         )
      );
   }

   public static <T> List<T> reverse(List<T> var0) {
      if (var0 instanceof CIIRCOCIRRROCRCICORRRIOCRRIRRC) {
         return ((CIIRCOCIRRROCRCICORRRIOCRRIRRC)var0).COOHCRCICHCHCIORHCOOCHCCIOHOCC();
      } else if (var0 instanceof RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI) {
         return ((RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI)var0).getForwardList();
      } else {
         return (List<T>)(var0 instanceof RandomAccess
            ? new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<>(var0)
            : new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI<>(var0));
      }
   }

   static int hashCodeImpl(List<?> var0) {
      int var1 = 1;

      for (Object var3 : var0) {
         var1 = 31 * var1 + (var3 == null ? 0 : var3.hashCode());
         var1 = ~(~var1);
      }

      return var1;
   }

   static boolean equalsImpl(List<?> var0, @Nullable Object var1) {
      if (var1
         == com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         )) {
         return true;
      } else if (!(var1 instanceof List)) {
         return false;
      } else {
         List var2 = (List)var1;
         int var3 = var0.size();
         if (var3 != var2.size()) {
            return false;
         } else if (var0 instanceof RandomAccess && var2 instanceof RandomAccess) {
            for (int var4 = 0; var4 < var3; var4++) {
               if (!com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  var0.get(var4), var2.get(var4)
               )) {
                  return false;
               }
            }

            return true;
         } else {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.elementsEqual(var0.iterator(), var2.iterator());
         }
      }
   }

   static <E> boolean addAllImpl(List<E> var0, int var1, Iterable<? extends E> var2) {
      boolean var3 = false;
      ListIterator var4 = var0.listIterator(var1);

      for (Object var6 : var2) {
         var4.add(var6);
         var3 = true;
      }

      return var3;
   }

   static int indexOfImpl(List<?> var0, @Nullable Object var1) {
      if (var0 instanceof RandomAccess) {
         return indexOfRandomAccess(var0, var1);
      } else {
         ListIterator var2 = var0.listIterator();

         while (var2.hasNext()) {
            if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
               var1, var2.next()
            )) {
               return var2.previousIndex();
            }
         }

         return -1;
      }
   }

   private static int indexOfRandomAccess(List<?> var0, @Nullable Object var1) {
      int var2 = var0.size();
      if (var1 == null) {
         for (int var3 = 0; var3 < var2; var3++) {
            if (var0.get(var3) == null) {
               return var3;
            }
         }
      } else {
         for (int var4 = 0; var4 < var2; var4++) {
            if (var1.equals(var0.get(var4))) {
               return var4;
            }
         }
      }

      return -1;
   }

   static int lastIndexOfImpl(List<?> var0, @Nullable Object var1) {
      if (var0 instanceof RandomAccess) {
         return lastIndexOfRandomAccess(var0, var1);
      } else {
         ListIterator var2 = var0.listIterator(var0.size());

         while (var2.hasPrevious()) {
            if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
               var1, var2.previous()
            )) {
               return var2.nextIndex();
            }
         }

         return -1;
      }
   }

   private static int lastIndexOfRandomAccess(List<?> var0, @Nullable Object var1) {
      if (var1 == null) {
         for (int var2 = var0.size() - 1; var2 >= 0; var2--) {
            if (var0.get(var2) == null) {
               return var2;
            }
         }
      } else {
         for (int var3 = var0.size() - 1; var3 >= 0; var3--) {
            if (var1.equals(var0.get(var3))) {
               return var3;
            }
         }
      }

      return -1;
   }

   static <E> ListIterator<E> listIteratorImpl(List<E> var0, int var1) {
      return new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>(var0).listIterator(var1);
   }

   static <E> List<E> subListImpl(List<E> var0, int var1, int var2) {
      Object var3;
      if (var0 instanceof RandomAccess) {
         var3 = new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH<E>(var0) {
            private static final long ORORIHHRCCCIOIHOOCCRRRCIIHHIHH = 0L;

            @Override
            public ListIterator<E> listIterator(int var1) {
               return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.listIterator(var1);
            }
         };
      } else {
         var3 = new RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>(var0) {
            private static final long COICIHRCIOOHCCHHCCRICCHIHOOCIC = 0L;

            @Override
            public ListIterator<E> listIterator(int var1) {
               return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.listIterator(var1);
            }
         };
      }

      return var3.subList(var1, var2);
   }

   static <T> List<T> cast(Iterable<T> var0) {
      return (List<T>)var0;
   }

   private static class CCCRIROROCORHRRIIOCIOHRCROIOHH<E> extends RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> implements RandomAccess {
      CCCRIROROCORHRRIIOCIOHRCROIOHH(List<E> var1) {
         super(var1);
      }
   }

   private static class CIHOHRHCCIIHROIICOIICCHCHRHHOH<T> extends AbstractList<List<T>> {
      final List<T> HOCCCCHHHOCCRRIOORRHORORRIORCC;
      final int IRROHHIIIIROHRORORCORIHIHCCOOR;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(List<T> var1, int var2) {
         this.HOCCCCHHHOCCRRIOORRHORORRIORCC = var1;
         this.IRROHHIIIIROHRORORCORIHIHCCOOR = var2;
      }

      public List<T> get(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, this.size()
         );
         int var2 = var1 * this.IRROHHIIIIROHRORORCORIHIHCCOOR;
         int var3 = Math.min(var2 + this.IRROHHIIIIROHRORORCORIHIHCCOOR, this.HOCCCCHHHOCCRRIOORRHORORRIORCC.size());
         return this.HOCCCCHHHOCCRRIOORRHORORRIORCC.subList(var2, var3);
      }

      @Override
      public int size() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.divide(
            this.HOCCCCHHHOCCRRIOORRHORORRIORCC.size(), this.IRROHHIIIIROHRORORCORIHIHCCOOR, RoundingMode.CEILING
         );
      }

      @Override
      public boolean isEmpty() {
         return this.HOCCCCHHHOCCRRIOORRHORORRIORCC.isEmpty();
      }
   }

   private static class CRRCORCHIOCRROCCCHRORCOORCCRCI<T> extends AbstractList<T> {
      private final List<T> IIORIORROCRCHRRRRCCIIICCIHIOOO;

      CRRCORCHIOCRROCCCHRORCOORCCRCI(List<T> var1) {
         this.IIORIORROCRCHRRRRCCIIICCIHIOOO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      List<T> getForwardList() {
         return this.IIORIORROCRCHRRRRCCIIICCIHIOOO;
      }

      private int reverseIndex(int var1) {
         int var2 = this.size();
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, var2
         );
         return var2 - 1 - var1;
      }

      private int reversePosition(int var1) {
         int var2 = this.size();
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
            var1, var2
         );
         return var2 - var1;
      }

      @Override
      public void add(int var1, @Nullable T var2) {
         this.IIORIORROCRCHRRRRCCIIICCIHIOOO.add(this.reversePosition(var1), (T)var2);
      }

      @Override
      public void clear() {
         this.IIORIORROCRCHRRRRCCIIICCIHIOOO.clear();
      }

      @Override
      public T remove(int var1) {
         return this.IIORIORROCRCHRRRRCCIIICCIHIOOO.remove(this.reverseIndex(var1));
      }

      @Override
      protected void removeRange(int var1, int var2) {
         this.subList(var1, var2).clear();
      }

      @Override
      public T set(int var1, @Nullable T var2) {
         return this.IIORIORROCRCHRRRRCCIIICCIHIOOO.set(this.reverseIndex(var1), (T)var2);
      }

      @Override
      public T get(int var1) {
         return this.IIORIORROCRCHRRRRCCIIICCIHIOOO.get(this.reverseIndex(var1));
      }

      @Override
      public int size() {
         return this.IIORIORROCRCHRRRRCCIIICCIHIOOO.size();
      }

      @Override
      public List<T> subList(int var1, int var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
            var1, var2, this.size()
         );
         return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.reverse(this.IIORIORROCRCHRRRRCCIIICCIHIOOO.subList(this.reversePosition(var2), this.reversePosition(var1)));
      }

      @Override
      public Iterator<T> iterator() {
         return this.listIterator();
      }

      @Override
      public ListIterator<T> listIterator(int var1) {
         int var2 = this.reversePosition(var1);
         final ListIterator var3 = this.IIORIORROCRCHRRRRCCIIICCIHIOOO.listIterator(var2);
         return new ListIterator<T>() {
            boolean canRemoveOrSet;

            @Override
            public void add(T var1) {
               var3.add(var1);
               var3.previous();
               this.canRemoveOrSet = false;
            }

            @Override
            public boolean hasNext() {
               return var3.hasPrevious();
            }

            @Override
            public boolean hasPrevious() {
               return var3.hasNext();
            }

            @Override
            public T next() {
               if (!this.hasNext()) {
                  throw new NoSuchElementException();
               } else {
                  this.canRemoveOrSet = true;
                  return (T)var3.previous();
               }
            }

            @Override
            public int nextIndex() {
               return CRRCORCHIOCRROCCCHRORCOORCCRCI.this.reversePosition(var3.nextIndex());
            }

            @Override
            public T previous() {
               if (!this.hasPrevious()) {
                  throw new NoSuchElementException();
               } else {
                  this.canRemoveOrSet = true;
                  return (T)var3.next();
               }
            }

            @Override
            public int previousIndex() {
               return this.nextIndex() - 1;
            }

            @Override
            public void remove() {
               IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.canRemoveOrSet);
               var3.remove();
               this.canRemoveOrSet = false;
            }

            @Override
            public void set(T var1) {
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
                  this.canRemoveOrSet
               );
               var3.set(var1);
            }
         };
      }
   }

   private static class CRROROCORRCIRRHIIORHICIRIHICIH<F, T> extends AbstractList<T> implements Serializable, RandomAccess {
      final List<F> IHRCCCHRHORRCCIRIRHIOOHIHOCRIH;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> IRHROIOIHIIIRIHIRHRICOOCRCCOII;
      private static final long CIORRHHORHOIIHCCIORHIOHICCCORO = 0L;

      CRROROCORRCIRRHIIORHICIRIHICIH(
         List<F> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> var2
      ) {
         this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.IRHROIOIHIIIRIHIRHRICOOCRCCOII = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public void clear() {
         this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH.clear();
      }

      @Override
      public T get(int var1) {
         return (T)this.IRHROIOIHIIIRIHIRHRICOOCRCCOII.apply(this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH.get(var1));
      }

      @Override
      public Iterator<T> iterator() {
         return this.listIterator();
      }

      @Override
      public ListIterator<T> listIterator(int var1) {
         return new RRCRRRIIORCCHCOHHCOCCORCCOIIIH<F, T>(this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH.listIterator(var1)) {
            @Override
            T transform(F var1) {
               return (T)CRROROCORRCIRRHIIORHICIRIHICIH.this.IRHROIOIHIIIRIHIRHRICOOCRCCOII.apply((F)var1);
            }
         };
      }

      @Override
      public boolean isEmpty() {
         return this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH.isEmpty();
      }

      @Override
      public boolean removeIf(Predicate<? super T> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH.removeIf(var2 -> var1.test((T)this.IRHROIOIHIIIRIHIRHRICOOCRCCOII.apply(var2)));
      }

      @Override
      public T remove(int var1) {
         return (T)this.IRHROIOIHIIIRIHIRHRICOOCRCCOII.apply(this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH.remove(var1));
      }

      @Override
      public int size() {
         return this.IHRCCCHRHORRCCIRIRHIOOHIHOCRIH.size();
      }
   }

   private static class IHCOHCICCORIIRCIRIORIICICHOIRC<E> extends AbstractList<E> implements Serializable, RandomAccess {
      @Nullable
      final E ICRHICIOHRHOIHHCCOIIIHCIRIRCOC;
      @Nullable
      final E OCCRHOHHRCOOICIORRHIRICHCHOCOO;
      final E[] CHCORCOIIOIIHRIRHROCHCIRHIRCRI;
      private static final long IOOROCRCIIIORIHOHHCOCOORHHOOHC = 0L;

      IHCOHCICCORIIRCIRIORIICICHOIRC(@Nullable E var1, @Nullable E var2, E[] var3) {
         this.ICRHICIOHRHOIHHCCOIIIHCIRIRCOC = (E)var1;
         this.OCCRHOHHRCOOICIORRHIRICHCHOCOO = (E)var2;
         this.CHCORCOIIOIIHRIRHROCHCIRHIRCRI = (E[])com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var3
         );
      }

      @Override
      public int size() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.saturatedAdd(
            this.CHCORCOIIOIIHRIRHROCHCIRHIRCRI.length, 2
         );
      }

      @Override
      public E get(int var1) {
         switch (var1) {
            case 0:
               return this.ICRHICIOHRHOIHHCCOIIIHCIRIRCOC;
            case 1:
               return this.OCCRHOHHRCOOICIORRHIRICHCHOCOO;
            default:
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
                  var1, this.size()
               );
               return this.CHCORCOIIOIIHRIRHROCHCIRHIRCRI[var1 - 2];
         }
      }
   }

   private static final class OCHHHRRCORHOOIICIROCOCIORICCOH extends CIIRCOCIRRROCRCICORRRIOCRRIRRC<Character> {
      private final String HIORCCHIHIOIRHHRIOROIOIHIROHCI;

      OCHHHRRCORHOOIICIROCOCIORICCOH(String var1) {
         this.HIORCCHIHIOIRHHRIOROIOIHIROHCI = var1;
      }

      @Override
      public int indexOf(@Nullable Object var1) {
         return var1 instanceof Character ? this.HIORCCHIHIOIRHHRIOROIOIHIROHCI.indexOf((Character)var1) : -1;
      }

      @Override
      public int lastIndexOf(@Nullable Object var1) {
         return var1 instanceof Character ? this.HIORCCHIHIOIRHHRIOROIOIHIROHCI.lastIndexOf((Character)var1) : -1;
      }

      @Override
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC<Character> HHRCRRIRHRIHRCIICHHIOIRCRHORHI(int var1, int var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
            var1, var2, this.size()
         );
         return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RIORHRHHOOOCICCCCOCIHHCROHOHRR(this.HIORCCHIHIOIRHHRIOROIOIHIROHCI.substring(var1, var2));
      }

      @Override
      boolean isPartialView() {
         return false;
      }

      public Character get(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, this.size()
         );
         return this.HIORCCHIHIOIRHHRIOROIOIHIROHCI.charAt(var1);
      }

      @Override
      public int size() {
         return this.HIORCCHIHIOIRHHRIOROIOIHIROHCI.length();
      }
   }

   private static class ORHIICHHOORORCHROCCICIIICCRHHI<E> extends AbstractList<E> implements Serializable, RandomAccess {
      @Nullable
      final E ICHROHCOOOOCHROIROCRRIIICHOCHH;
      final E[] OORCCIRRRCCIROIIHRHOOCCOHORICI;
      private static final long ORHRCHRHCICIIHRCOIHOHCCCHHIIIR = 0L;

      ORHIICHHOORORCHROCCICIIICCRHHI(@Nullable E var1, E[] var2) {
         this.ICHROHCOOOOCHROIROCRRIIICHOCHH = (E)var1;
         this.OORCCIRRRCCIROIIHRHOOCCOHORICI = (E[])com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public int size() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.saturatedAdd(
            this.OORCCIRRRCCIROIIHRHOOCCOHORICI.length, 1
         );
      }

      @Override
      public E get(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, this.size()
         );
         return var1 == 0 ? this.ICHROHCOOOOCHROIROCRRIIICHOCHH : this.OORCCIRRRCCIROIIHRHOOCCOHORICI[var1 - 1];
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends AbstractList<Character> {
      private final CharSequence CHORICRCIRIROHORORHIIHCICRCCHO;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(CharSequence var1) {
         this.CHORICRCIRIROHORORHIIHCICRCCHO = var1;
      }

      public Character get(int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, this.size()
         );
         return this.CHORICRCIRIROHORORHIIHCICRCCHO.charAt(var1);
      }

      @Override
      public int size() {
         return this.CHORICRCIRIROHORORHIIHCICRCCHO.length();
      }
   }

   private static class RCOORCCHCORROOCRICIICHHOIOROOI<T> extends RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH<T> implements RandomAccess {
      RCOORCCHCORROOCRICIICHHOIOROOI(List<T> var1, int var2) {
         super(var1, var2);
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> extends AbstractList<E> {
      final List<E> CROOOHRRHHIICOOIHHCOHHRIRROORC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(List<E> var1) {
         this.CROOOHRRHHIICOOIHHCOHHRIRROORC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public void add(int var1, E var2) {
         this.CROOOHRRHHIICOOIHHCOHHRIRROORC.add(var1, (E)var2);
      }

      @Override
      public boolean addAll(int var1, Collection<? extends E> var2) {
         return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.addAll(var1, var2);
      }

      @Override
      public E get(int var1) {
         return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.get(var1);
      }

      @Override
      public E remove(int var1) {
         return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.remove(var1);
      }

      @Override
      public E set(int var1, E var2) {
         return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.set(var1, (E)var2);
      }

      @Override
      public boolean contains(Object var1) {
         return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.contains(var1);
      }

      @Override
      public int size() {
         return this.CROOOHRRHHIICOOIHHCOHHRIRROORC.size();
      }
   }

   private static class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<T> extends RRRROCIICIHHCCOHRCHCCOIHOHCHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI<T> implements RandomAccess {
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(List<T> var1) {
         super(var1);
      }
   }

   private static class RORCHCRHRCIRHCHROIRCOCCICRHOIR<F, T> extends AbstractSequentialList<T> implements Serializable {
      final List<F> HHRICCOROOCOHCHOIOIHRCRHORRCCC;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> CCCICRCCRICIIIIICCOCHOHROIHRHO;
      private static final long IHRCRCIRRIOICIIOORHIIIRIRHIHOR = 0L;

      RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         List<F> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> var2
      ) {
         this.HHRICCOROOCOHCHOIOIHRCRHORRCCC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.CCCICRCCRICIIIIICCOCHOHROIHRHO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public void clear() {
         this.HHRICCOROOCOHCHOIOIHRCRHORRCCC.clear();
      }

      @Override
      public int size() {
         return this.HHRICCOROOCOHCHOIOIHRCRHORRCCC.size();
      }

      @Override
      public ListIterator<T> listIterator(int var1) {
         return new RRCRRRIIORCCHCOHHCOCCORCCOIIIH<F, T>(this.HHRICCOROOCOHCHOIOIHRCRHORRCCC.listIterator(var1)) {
            @Override
            T transform(F var1) {
               return (T)RORCHCRHRCIRHCHROIRCOCCICRHOIR.this.CCCICRCCRICIIIIICCOCHOHROIHRHO.apply((F)var1);
            }
         };
      }

      @Override
      public boolean removeIf(Predicate<? super T> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.HHRICCOROOCOHCHOIOIHRCRHORRCCC.removeIf(var2 -> var1.test((T)this.CCCICRCCRICIIIIICCOCHOHROIHRHO.apply(var2)));
      }
   }
}
