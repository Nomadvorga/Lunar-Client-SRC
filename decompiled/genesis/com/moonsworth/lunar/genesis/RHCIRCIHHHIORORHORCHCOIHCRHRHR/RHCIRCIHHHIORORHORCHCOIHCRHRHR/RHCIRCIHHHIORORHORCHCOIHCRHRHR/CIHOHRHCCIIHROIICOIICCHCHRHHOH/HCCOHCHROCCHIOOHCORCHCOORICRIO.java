package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class HCCOHCHROCCHIOOHCORCHCOORICRIO {
   private HCCOHCHROCCHIOOHCORCHCOORICRIO() {
   }

   public static <E> Collection<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Collection<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var1
   ) {
      return var0 instanceof HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? ((HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0).CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1)
         : new HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            )
         );
   }

   static boolean safeContains(Collection<?> var0, @Nullable Object var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );

      try {
         return var0.contains(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return false;
      }
   }

   static boolean safeRemove(Collection<?> var0, @Nullable Object var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );

      try {
         return var0.remove(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return false;
      }
   }

   public static <F, T> Collection<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Collection<F> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, T> var1
   ) {
      return new HCCOHCHROCCHIOOHCORCHCOORICRIO.RCOORCCHCORROOCRICIICHHOIOROOI<>(var0, var1);
   }

   static boolean containsAllImpl(Collection<?> var0, Collection<?> var1) {
      for (Object var3 : var1) {
         if (!var0.contains(var3)) {
            return false;
         }
      }

      return true;
   }

   static String toStringImpl(Collection<?> var0) {
      StringBuilder var1 = newStringBuilderForCollection(var0.size()).append('[');
      boolean var2 = true;

      for (Object var4 : var0) {
         if (!var2) {
            var1.append(", ");
         }

         var2 = false;
         if (var4 == var0) {
            var1.append("(this Collection)");
         } else {
            var1.append(var4);
         }
      }

      return var1.append(']').toString();
   }

   static StringBuilder newStringBuilderForCollection(int var0) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var0, "size");
      return new StringBuilder((int)Math.min((long)var0 * 8L, 1073741824L));
   }

   static <T> Collection<T> cast(Iterable<T> var0) {
      return (Collection<T>)var0;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E extends Comparable<? super E>> Collection<List<E>> orderedPermutations(Iterable<E> var0) {
      return orderedPermutations(var0, RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> Collection<List<E>> orderedPermutations(Iterable<E> var0, Comparator<? super E> var1) {
      return new HCCOHCHROCCHIOOHCORCHCOORICRIO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var0, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> Collection<List<E>> permutations(Collection<E> var0) {
      return new HCCOHCHROCCHIOOHCORCHCOORICRIO.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(CIIRCOCIRRROCRCICORRRIOCRRIRRC.HORHHICRICRIRORRRICCCOOHOHHIHI(var0));
   }

   private static boolean isPermutation(List<?> var0, List<?> var1) {
      if (var0.size() != var1.size()) {
         return false;
      } else {
         RRCOCROORICHRHIIIORCIRCHHCCCHR var2 = RRCOCROORICHRHIIIORCIRCHHCCCHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var0);
         RRCOCROORICHRHIIIORCIRCHHCCCHR var3 = RRCOCROORICHRHIIIORCIRCHHCCCHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var1);
         return var2.equals(var3);
      }
   }

   private static class CCCRIROROCORHRRIIOCIOHRCROIOHH<E>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<List<E>> {
      final List<E> ORCHCCCHHIRRHOORCICOCCIHOOIIRH;
      final int[] IRIORICIRHRHICROICRHOCHCCROHHC;
      final int[] HRHCICRIIHRICHIOICOCROROHHCHOI;
      int j;

      CCCRIROROCORHRRIIOCIOHRCROIOHH(List<E> var1) {
         this.ORCHCCCHHIRRHOORCICOCCIHOOIIRH = new ArrayList<>(var1);
         int var2 = var1.size();
         this.IRIORICIRHRHICROICRHOCHCCROHHC = new int[var2];
         this.HRHCICRIIHRICHIOICOCROROHHCHOI = new int[var2];
         Arrays.fill(this.IRIORICIRHRHICROICRHOCHCCROHHC, 0);
         Arrays.fill(this.HRHCICRIIHRICHIOICOCROROHHCHOI, 1);
         this.j = Integer.MAX_VALUE;
      }

      protected List<E> computeNext() {
         if (this.j <= 0) {
            return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
         } else {
            CIIRCOCIRRROCRCICORRRIOCRRIRRC var1 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.HORHHICRICRIRORRRICCCOOHOHHIHI(this.ORCHCCCHHIRRHOORCICOCCIHOOIIRH);
            this.calculateNextPermutation();
            return var1;
         }
      }

      void calculateNextPermutation() {
         this.j = this.ORCHCCCHHIRRHOORCICOCCIHOOIIRH.size() - 1;
         int var1 = 0;
         if (this.j != -1) {
            while (true) {
               int var2 = this.IRIORICIRHRHICROICRHOCHCCROHHC[this.j] + this.HRHCICRIIHRICHIOICOCROROHHCHOI[this.j];
               if (var2 >= 0) {
                  if (var2 != this.j + 1) {
                     Collections.swap(this.ORCHCCCHHIRRHOORCICOCCIHOOIIRH, this.j - this.IRIORICIRHRHICROICRHOCHCCROHHC[this.j] + var1, this.j - var2 + var1);
                     this.IRIORICIRHRHICROICRHOCHCCROHHC[this.j] = var2;
                     break;
                  }

                  if (this.j == 0) {
                     break;
                  }

                  var1++;
                  this.switchDirection();
               } else {
                  this.switchDirection();
               }
            }
         }
      }

      void switchDirection() {
         this.HRHCICRIIHRICHIOICOCROROHHCHOI[this.j] = -this.HRHCICRIIHRICHIOICOCROROHHCHOI[this.j];
         this.j--;
      }
   }

   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<E> extends AbstractCollection<List<E>> {
      final CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> ICOIRHCHIHHRCROOIRCIRIOOORRRCC;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> var1) {
         this.ICOIRHCHIHHRCROOIRCIRIOOORRRCC = var1;
      }

      @Override
      public int size() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.factorial(
            this.ICOIRHCHIHHRCROOIRCIRIOOORRRCC.size()
         );
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public Iterator<List<E>> iterator() {
         return new HCCOHCHROCCHIOOHCORCHCOORICRIO.CCCRIROROCORHRRIIOCIOHRCROIOHH<>(this.ICOIRHCHIHHRCROOIRCIRIOOORRRCC);
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         if (var1 instanceof List) {
            List var2 = (List)var1;
            return HCCOHCHROCCHIOOHCORCHCOORICRIO.isPermutation(this.ICOIRHCHIHHRCROOIRCIRIOOORRRCC, var2);
         } else {
            return false;
         }
      }

      @Override
      public String toString() {
         return "permutations(" + this.ICOIRHCHIHHRCROOIRCIRIOOORRRCC + ")";
      }
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI<E>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<List<E>> {
      @Nullable
      List<E> nextPermutation;
      final Comparator<? super E> HHHRHROHRHOHCOCROOOHOHIHCRCRIH;

      ORHIICHHOORORCHROCCICIIICCRHHI(List<E> var1, Comparator<? super E> var2) {
         this.nextPermutation = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(var1);
         this.HHHRHROHRHOHCOCROOOHOHIHCRCRIH = var2;
      }

      protected List<E> computeNext() {
         if (this.nextPermutation == null) {
            return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
         } else {
            CIIRCOCIRRROCRCICORRRIOCRRIRRC var1 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.HORHHICRICRIRORRRICCCOOHOHHIHI(this.nextPermutation);
            this.calculateNextPermutation();
            return var1;
         }
      }

      void calculateNextPermutation() {
         int var1 = this.findNextJ();
         if (var1 == -1) {
            this.nextPermutation = null;
         } else {
            int var2 = this.findNextL(var1);
            Collections.swap(this.nextPermutation, var1, var2);
            int var3 = this.nextPermutation.size();
            Collections.reverse(this.nextPermutation.subList(var1 + 1, var3));
         }
      }

      int findNextJ() {
         for (int var1 = this.nextPermutation.size() - 2; var1 >= 0; var1--) {
            if (this.HHHRHROHRHOHCOCROOOHOHIHCRCRIH.compare(this.nextPermutation.get(var1), this.nextPermutation.get(var1 + 1)) < 0) {
               return var1;
            }
         }

         return -1;
      }

      int findNextL(int var1) {
         Object var2 = this.nextPermutation.get(var1);

         for (int var3 = this.nextPermutation.size() - 1; var3 > var1; var3--) {
            if (this.HHHRHROHRHOHCOCROOOHOHIHCRCRIH.compare((E)var2, this.nextPermutation.get(var3)) < 0) {
               return var3;
            }
         }

         throw new AssertionError("this statement should be unreachable");
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<E> extends AbstractCollection<List<E>> {
      final CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IRIHRIIIRIOHICORIOOHIIOOCCIOOI;
      final Comparator<? super E> IRRHIHOCCHIHICOCRICHHHORHOOIOR;
      final int RRHRCIIORCCHHORHCOIORRRIHHRCRH;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(Iterable<E> var1, Comparator<? super E> var2) {
         this.IRIHRIIIRIOHICORIOOHIIOOCCIOOI = CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1);
         this.IRRHIHOCCHIHICOCRICHHHORHOOIOR = var2;
         this.RRHRCIIORCCHHORHCOIORRRIHHRCRH = calculateSize(this.IRIHRIIIRIOHICORIOOHIIOOCCIOOI, var2);
      }

      private static <E> int calculateSize(List<E> var0, Comparator<? super E> var1) {
         int var2 = 1;
         int var3 = 1;

         int var4;
         for (var4 = 1; var3 < var0.size(); var4++) {
            int var5 = var1.compare(var0.get(var3 - 1), var0.get(var3));
            if (var5 < 0) {
               var2 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.saturatedMultiply(
                  var2,
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.binomial(
                     var3, var4
                  )
               );
               var4 = 0;
               if (var2 == Integer.MAX_VALUE) {
                  return Integer.MAX_VALUE;
               }
            }

            var3++;
         }

         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.saturatedMultiply(
            var2,
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.binomial(
               var3, var4
            )
         );
      }

      @Override
      public int size() {
         return this.RRHRCIIORCCHHORHCOIORRRIHHRCRH;
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public Iterator<List<E>> iterator() {
         return new HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI<>(this.IRIHRIIIRIOHICORIOOHIIOOCCIOOI, this.IRRHIHOCCHIHICOCRICHHHORHOOIOR);
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         if (var1 instanceof List) {
            List var2 = (List)var1;
            return HCCOHCHROCCHIOOHCORCHCOORICRIO.isPermutation(this.IRIHRIIIRIOHICORIOOHIIOOCCIOOI, var2);
         } else {
            return false;
         }
      }

      @Override
      public String toString() {
         return "orderedPermutationCollection(" + this.IRIHRIIIRIOHICORIOOHIIOOCCIOOI + ")";
      }
   }

   static class RCOORCCHCORROOCRICIICHHOIOROOI<F, T> extends AbstractCollection<T> {
      final Collection<F> IHRIIHOHIOHRIHICHCIIOCCRHCROHO;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> OORRRORHRICCRHRCIHOIIRIRCHCCIO;

      RCOORCCHCORROOCRICIICHHOIOROOI(
         Collection<F> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> var2
      ) {
         this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.OORRRORHRICCRHRCIHOIIRIRCHCCIO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public void clear() {
         this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO.clear();
      }

      @Override
      public boolean isEmpty() {
         return this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO.isEmpty();
      }

      @Override
      public Iterator<T> iterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO.iterator(), this.OORRRORHRICCRHRCIHOIIRIRCHCCIO
         );
      }

      @Override
      public Spliterator<T> spliterator() {
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO.spliterator(), this.OORRRORHRICCRHRCIHOIIRIRCHCCIO);
      }

      @Override
      public void forEach(Consumer<? super T> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO.forEach(var2 -> var1.accept((T)this.OORRRORHRICCRHRCIHOIIRIRCHCCIO.apply(var2)));
      }

      @Override
      public boolean removeIf(Predicate<? super T> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO.removeIf(var2 -> var1.test((T)this.OORRRORHRICCRHRCIHOIIRIRCHCCIO.apply(var2)));
      }

      @Override
      public int size() {
         return this.IHRIIHOHIOHRIHICHCIIOCCRHCROHO.size();
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> extends AbstractCollection<E> {
      final Collection<E> RROOCHHORHIHRHRICCIIIIRHRHHOOI;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> IRHOOOCORCIHOCCCOCOOHOHRROIHRR;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Collection<E> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var2
      ) {
         this.RROOCHHORHIHRHRICCIIIIRHRHHOOI = var1;
         this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR = var2;
      }

      HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var1
      ) {
         return new HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(
            this.RROOCHHORHIHRHRICCIIIIRHRHHOOI,
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, var1
            )
         );
      }

      @Override
      public boolean add(E var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR.apply((E)var1)
         );
         return this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.add((E)var1);
      }

      @Override
      public boolean addAll(Collection<? extends E> var1) {
         for (Object var3 : var1) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR.apply((E)var3)
            );
         }

         return this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.addAll(var1);
      }

      @Override
      public void clear() {
         OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RROOCHHORHIHRHRICCIIIIRHRHHOOI, this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         return HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(this.RROOCHHORHIHRHRICCIIIIRHRHHOOI, var1)
            ? this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR.apply((E)var1)
            : false;
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return HCCOHCHROCCHIOOHCORCHCOORICRIO.containsAllImpl(this, var1);
      }

      @Override
      public boolean isEmpty() {
         return !OICRCCIHHCROIIIRRIOIIOOOHOHOIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.RROOCHHORHIHRHRICCIIIIRHRHHOOI, this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public Iterator<E> iterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.iterator(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR
         );
      }

      @Override
      public Spliterator<E> spliterator() {
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.filter(this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.spliterator(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public void forEach(Consumer<? super E> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.forEach(var2 -> {
            if (this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR.test(var2)) {
               var1.accept(var2);
            }
         });
      }

      @Override
      public boolean remove(Object var1) {
         return this.contains(var1) && this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.remove(var1);
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         return this.removeIf(var1::contains);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return this.removeIf(var1x -> !var1.contains(var1x));
      }

      @Override
      public boolean removeIf(Predicate<? super E> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.removeIf(var2 -> this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR.apply(var2) && var1.test(var2));
      }

      @Override
      public int size() {
         int var1 = 0;

         for (Object var3 : this.RROOCHHORHIHRHRICCIIIIRHRHHOOI) {
            if (this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR.apply((E)var3)) {
               var1++;
            }
         }

         return var1;
      }

      @Override
      public Object[] toArray() {
         return RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(this.iterator()).toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(this.iterator()).toArray(var1);
      }
   }
}
