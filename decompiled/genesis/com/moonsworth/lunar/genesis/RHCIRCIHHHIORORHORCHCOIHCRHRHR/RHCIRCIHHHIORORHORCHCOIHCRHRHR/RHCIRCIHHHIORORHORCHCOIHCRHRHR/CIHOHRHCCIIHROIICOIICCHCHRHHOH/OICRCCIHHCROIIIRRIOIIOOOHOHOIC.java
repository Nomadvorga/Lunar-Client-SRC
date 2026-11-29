package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class OICRCCIHHCROIIIRRIOIIOOOHOHOIC {
   private OICRCCIHHCROIIIRRIOIIOOOHOHOIC() {
   }

   public static <T> Iterable<T> unmodifiableIterable(Iterable<? extends T> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return (Iterable<T>)(!(var0 instanceof OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)
            && !(var0 instanceof OCIOOCROCHIRCORROHHROCCIIOHOOI)
         ? new OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0)
         : var0);
   }

   @Deprecated
   public static <E> Iterable<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCIOOCROCHIRCORROHHROCCIIOHOOI<E> var0) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
   }

   public static int size(Iterable<?> var0) {
      return var0 instanceof Collection ? ((Collection)var0).size() : CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.size(var0.iterator());
   }

   public static boolean contains(Iterable<?> var0, @Nullable Object var1) {
      if (var0 instanceof Collection) {
         Collection var2 = (Collection)var0;
         return HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(var2, var1);
      } else {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.contains(var0.iterator(), var1);
      }
   }

   @CanIgnoreReturnValue
   public static boolean removeAll(Iterable<?> var0, Collection<?> var1) {
      return var0 instanceof Collection
         ? ((Collection)var0)
            .removeAll(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            )
         : CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.removeAll(var0.iterator(), var1);
   }

   @CanIgnoreReturnValue
   public static boolean retainAll(Iterable<?> var0, Collection<?> var1) {
      return var0 instanceof Collection
         ? ((Collection)var0)
            .retainAll(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            )
         : CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.retainAll(var0.iterator(), var1);
   }

   @CanIgnoreReturnValue
   public static <T> boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Iterable<T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      return var0 instanceof Collection
         ? ((Collection)var0).removeIf(var1)
         : CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.iterator(), var1);
   }

   @Nullable
   static <T> T OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Iterable<T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         Object var3 = var2.next();
         if (var1.apply(var3)) {
            var2.remove();
            return (T)var3;
         }
      }

      return null;
   }

   public static boolean elementsEqual(Iterable<?> var0, Iterable<?> var1) {
      if (var0 instanceof Collection && var1 instanceof Collection) {
         Collection var2 = (Collection)var0;
         Collection var3 = (Collection)var1;
         if (var2.size() != var3.size()) {
            return false;
         }
      }

      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.elementsEqual(var0.iterator(), var1.iterator());
   }

   public static String toString(Iterable<?> var0) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.toString(var0.iterator());
   }

   public static <T> T getOnlyElement(Iterable<T> var0) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getOnlyElement(var0.iterator());
   }

   @Nullable
   public static <T> T getOnlyElement(Iterable<? extends T> var0, @Nullable T var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getOnlyElement(var0.iterator(), (T)var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <T> T[] toArray(Iterable<? extends T> var0, Class<T> var1) {
      return (T[])toArray(var0, CHORRCOHCRROIOCRHRCCHRIIIHCHIR.newArray(var1, 0));
   }

   static <T> T[] toArray(Iterable<? extends T> var0, T[] var1) {
      Collection var2 = castOrCopyToCollection(var0);
      return (T[])var2.toArray(var1);
   }

   static Object[] toArray(Iterable<?> var0) {
      return castOrCopyToCollection(var0).toArray();
   }

   private static <E> Collection<E> castOrCopyToCollection(Iterable<E> var0) {
      return (Collection<E>)(var0 instanceof Collection ? (Collection)var0 : RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(var0.iterator()));
   }

   @CanIgnoreReturnValue
   public static <T> boolean addAll(Collection<T> var0, Iterable<? extends T> var1) {
      if (var1 instanceof Collection) {
         Collection var2 = HCCOHCHROCCHIOOHCORCHCOORICRIO.cast(var1);
         return var0.addAll(var2);
      } else {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.addAll(
            var0,
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
               .iterator()
         );
      }
   }

   public static int frequency(Iterable<?> var0, @Nullable Object var1) {
      if (var0 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC) {
         return ((CICCCORRCIIORIRHIRRCORRRCOIHCC)var0).count(var1);
      } else if (var0 instanceof Set) {
         return ((Set)var0).contains(var1) ? 1 : 0;
      } else {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.frequency(var0.iterator(), var1);
      }
   }

   public static <T> Iterable<T> cycle(final Iterable<T> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<T>() {
         @Override
         public Iterator<T> iterator() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.cycle(var0);
         }

         @Override
         public Spliterator<T> spliterator() {
            return Stream.<Iterable>generate(() -> var0).flatMap(RIORCICRCICRRIORHICHHHROHOCOCO::stream).spliterator();
         }

         @Override
         public String toString() {
            return var0.toString() + " (cycled)";
         }
      };
   }

   @SafeVarargs
   public static <T> Iterable<T> cycle(T... var0) {
      return cycle(RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList((T[])var0));
   }

   public static <T> Iterable<T> concat(Iterable<? extends T> var0, Iterable<? extends T> var1) {
      return HCIIOIIIRHRICOHCRICCRRHICHORRI.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var1);
   }

   public static <T> Iterable<T> concat(Iterable<? extends T> var0, Iterable<? extends T> var1, Iterable<? extends T> var2) {
      return HCIIOIIIRHRICOHCRICCRRHICHORRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2);
   }

   public static <T> Iterable<T> concat(Iterable<? extends T> var0, Iterable<? extends T> var1, Iterable<? extends T> var2, Iterable<? extends T> var3) {
      return HCIIOIIIRHRICOHCRICCRRHICHORRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var3);
   }

   @SafeVarargs
   public static <T> Iterable<T> concat(Iterable<? extends T>... var0) {
      return HCIIOIIIRHRICOHCRICCRRHICHORRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
   }

   public static <T> Iterable<T> concat(Iterable<? extends Iterable<? extends T>> var0) {
      return HCIIOIIIRHRICOHCRICCRRHICHORRI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0);
   }

   public static <T> Iterable<List<T>> partition(final Iterable<T> var0, final int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 > 0
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<List<T>>() {
         @Override
         public Iterator<List<T>> iterator() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.iterator(), var1);
         }
      };
   }

   public static <T> Iterable<List<T>> paddedPartition(final Iterable<T> var0, final int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 > 0
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<List<T>>() {
         @Override
         public Iterator<List<T>> iterator() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0.iterator(), var1);
         }
      };
   }

   public static <T> Iterable<T> ORHIICHHOORORCHROCCICIIICCRHHI(
      final Iterable<T> var0,
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<T>() {
         @Override
         public Iterator<T> iterator() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0.iterator(), var1);
         }

         @Override
         public void forEach(Consumer<? super T> var1x) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1x
            );
            var0.forEach(var2 -> {
               if (var1.test(var2)) {
                  var1x.accept(var2);
               }
            });
         }

         @Override
         public Spliterator<T> spliterator() {
            return COCRRIIORICRHHIIIIORHRCHRIOCHR.filter(var0.spliterator(), var1);
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <T> Iterable<T> filter(Iterable<?> var0, Class<T> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return ORHIICHHOORORCHROCCICIIICCRHHI(
         var0,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OOIORHOIHRHICOHHCCCRHHICRORRII(
            var1
         )
      );
   }

   public static <T> boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      Iterable<T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.ORHIICHHOORORCHROCCICIIICCRHHI(var0.iterator(), var1);
   }

   public static <T> boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(
      Iterable<T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0.iterator(), var1);
   }

   public static <T> T RCOORCCHCORROOCRICIICHHOIOROOI(
      Iterable<T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0.iterator(), var1);
   }

   @Nullable
   public static <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Iterable<? extends T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1,
      @Nullable T var2
   ) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.iterator(), var1, (T)var2);
   }

   public static <T> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR<T> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      Iterable<T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RCOORCCHCORROOCRICIICHHOIOROOI(var0.iterator(), var1);
   }

   public static <T> int CRRCORCHIOCRROCCCHRORCOORCCRCI(
      Iterable<T> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super T> var1
   ) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0.iterator(), var1);
   }

   public static <F, T> Iterable<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final Iterable<F> var0,
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, ? extends T> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<T>() {
         @Override
         public Iterator<T> iterator() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.iterator(), var1);
         }

         @Override
         public void forEach(Consumer<? super T> var1x) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1x
            );
            var0.forEach(var2 -> var1x.accept(var1.apply(var2)));
         }

         @Override
         public Spliterator<T> spliterator() {
            return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(var0.spliterator(), var1);
         }
      };
   }

   public static <T> T get(Iterable<T> var0, int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return (T)(var0 instanceof List ? ((List)var0).get(var1) : CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.get(var0.iterator(), var1));
   }

   @Nullable
   public static <T> T get(Iterable<? extends T> var0, int var1, @Nullable T var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.checkNonnegative(var1);
      if (var0 instanceof List) {
         List var4 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.cast(var0);
         return (T)(var1 < var4.size() ? var4.get(var1) : var2);
      } else {
         Iterator var3 = var0.iterator();
         CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.advance(var3, var1);
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(var3, (T)var2);
      }
   }

   @Nullable
   public static <T> T getFirst(Iterable<? extends T> var0, @Nullable T var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(var0.iterator(), (T)var1);
   }

   public static <T> T getLast(Iterable<T> var0) {
      if (var0 instanceof List) {
         List var1 = (List)var0;
         if (var1.isEmpty()) {
            throw new NoSuchElementException();
         } else {
            return getLastInNonemptyList(var1);
         }
      } else {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getLast(var0.iterator());
      }
   }

   @Nullable
   public static <T> T getLast(Iterable<? extends T> var0, @Nullable T var1) {
      if (var0 instanceof Collection) {
         Collection var2 = HCCOHCHROCCHIOOHCORCHCOORICRIO.cast(var0);
         if (var2.isEmpty()) {
            return (T)var1;
         }

         if (var0 instanceof List) {
            return getLastInNonemptyList(RRRROCIICIHHCCOHRCHCCOIHOHCHOH.cast(var0));
         }
      }

      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getLast(var0.iterator(), (T)var1);
   }

   private static <T> T getLastInNonemptyList(List<T> var0) {
      return (T)var0.get(var0.size() - 1);
   }

   public static <T> Iterable<T> skip(final Iterable<T> var0, final int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 >= 0, "number to skip cannot be negative"
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<T>() {
         @Override
         public Iterator<T> iterator() {
            if (var0 instanceof List) {
               List var3 = (List)var0;
               int var2 = Math.min(var3.size(), var1);
               return var3.subList(var2, var3.size()).iterator();
            } else {
               final Iterator var1x = var0.iterator();
               CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.advance(var1x, var1);
               return new Iterator<T>() {
                  boolean atStart = true;

                  @Override
                  public boolean hasNext() {
                     return var1x.hasNext();
                  }

                  @Override
                  public T next() {
                     Object var1xx = var1x.next();
                     this.atStart = false;
                     return (T)var1xx;
                  }

                  @Override
                  public void remove() {
                     IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(!this.atStart);
                     var1x.remove();
                  }
               };
            }
         }

         @Override
         public Spliterator<T> spliterator() {
            if (var0 instanceof List) {
               List var1x = (List)var0;
               int var2 = Math.min(var1x.size(), var1);
               return var1x.subList(var2, var1x.size()).spliterator();
            } else {
               return RIORCICRCICRRIORHICHHHROHOCOCO.<T>stream(var0).skip((long)var1).spliterator();
            }
         }
      };
   }

   public static <T> Iterable<T> limit(final Iterable<T> var0, final int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 >= 0, "limit is negative"
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<T>() {
         @Override
         public Iterator<T> iterator() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.limit(var0.iterator(), var1);
         }

         @Override
         public Spliterator<T> spliterator() {
            return RIORCICRCICRRIORHICHHHROHOCOCO.<T>stream(var0).limit((long)var1).spliterator();
         }
      };
   }

   public static <T> Iterable<T> consumingIterable(final Iterable<T> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new HCIIOIIIRHRICOHCRICCRRHICHORRI<T>() {
         @Override
         public Iterator<T> iterator() {
            return (Iterator<T>)(var0 instanceof Queue
               ? new IOHOIRHOROHCIHROHHIIOROHCOHCCO<>((Queue<T>)var0)
               : CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.consumingIterator(var0.iterator()));
         }

         @Override
         public String toString() {
            return "Iterables.consumingIterable(...)";
         }
      };
   }

   public static boolean isEmpty(Iterable<?> var0) {
      return var0 instanceof Collection ? ((Collection)var0).isEmpty() : !var0.iterator().hasNext();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <T> Iterable<T> mergeSorted(final Iterable<? extends Iterable<? extends T>> var0, final Comparator<? super T> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0, "iterables"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "comparator"
      );
      HCIIOIIIRHRICOHCRICCRRHICHORRI var2 = new HCIIOIIIRHRICOHCRICCRRHICHORRI<T>() {
         @Override
         public Iterator<T> iterator() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, OICRCCIHHCROIIIRRIOIIOOOHOHOIC.CCHRCOICRCHOCHHHHOHIIRHCRCHHHR()), var1
            );
         }
      };
      return new OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var2);
   }

   static <T> com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Iterable<? extends T>, Iterator<? extends T>> CCHRCOICRCHOCHHHHOHIIRHCRCHHHR() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Iterable<? extends T>, Iterator<? extends T>>() {
         public Iterator<? extends T> apply(Iterable<? extends T> var1) {
            return var1.iterator();
         }
      };
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T> extends HCIIOIIIRHRICOHCRICCRRHICHORRI<T> {
      private final Iterable<? extends T> ICCIIOCCRCOORCIIIOROCROCORIOOI;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Iterable<? extends T> var1) {
         this.ICCIIOCCRCOORCIIIOROCROCORIOOI = var1;
      }

      @Override
      public Iterator<T> iterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(this.ICCIIOCCRCOORCIIIOROCROCORIOOI.iterator());
      }

      @Override
      public void forEach(Consumer<? super T> var1) {
         this.ICCIIOCCRCOORCIIIOROCROCORIOOI.forEach(var1);
      }

      @Override
      public Spliterator<T> spliterator() {
         return (Spliterator<T>)this.ICCIIOCCRCOORCIIIOROCROCORIOOI.spliterator();
      }

      @Override
      public String toString() {
         return this.ICCIIOCCRCOORCIIIOROCROCORIOOI.toString();
      }
   }
}
