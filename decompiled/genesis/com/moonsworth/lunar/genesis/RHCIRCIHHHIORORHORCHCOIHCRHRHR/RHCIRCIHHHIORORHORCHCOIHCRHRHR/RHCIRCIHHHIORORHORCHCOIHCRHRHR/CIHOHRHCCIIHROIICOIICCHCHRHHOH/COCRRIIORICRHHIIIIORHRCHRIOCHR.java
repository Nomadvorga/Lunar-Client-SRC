package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.j2objc.annotations.Weak;
import java.util.Comparator;
import java.util.Spliterator;
import java.util.Spliterator.OfDouble;
import java.util.Spliterator.OfInt;
import java.util.Spliterator.OfLong;
import java.util.Spliterator.OfPrimitive;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class COCRRIIORICRHHIIIIORHRCHRIOCHR {
   private COCRRIIORICRHHIIIIORHRCHRIOCHR() {
   }

   static <T> Spliterator<T> indexed(int var0, int var1, IntFunction<T> var2) {
      return indexed(var0, var1, var2, null);
   }

   static <T> Spliterator<T> indexed(int var0, final int var1, final IntFunction<T> var2, final Comparator<? super T> var3) {
      if (var3 != null) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            (var1 & 4) != 0
         );
      }

      class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Spliterator<T> {
         private final OfInt HOHCCHRIHIHRHOOOHHIIOHOOCOHROR;

         OROIHROHIRIOOOCCICOOOICHRCOCHI(OfInt var1x) {
            this.HOHCCHRIHIHRHOOOHHIIOHOOCOHROR = var1x;
         }

         @Override
         public boolean tryAdvance(Consumer<? super T> var1x) {
            return this.HOHCCHRIHIHRHOOOHHIIOHOOCOHROR.tryAdvance(var2xx -> var1x.accept(var2.apply(var2xx)));
         }

         @Override
         public void forEachRemaining(Consumer<? super T> var1x) {
            this.HOHCCHRIHIHRHOOOHHIIOHOOCOHROR.forEachRemaining(var2xx -> var1x.accept(var2.apply(var2xx)));
         }

         @Nullable
         @Override
         public Spliterator<T> trySplit() {
            OfInt var1x = this.HOHCCHRIHIHRHOOOHHIIOHOOCOHROR.trySplit();
            return var1x == null ? null : new OROIHROHIRIOOOCCICOOOICHRCOCHI(var1x);
         }

         @Override
         public long estimateSize() {
            return this.HOHCCHRIHIHRHOOOHHIIOHOOCOHROR.estimateSize();
         }

         @Override
         public int characteristics() {
            return 16464 | var1;
         }

         @Override
         public Comparator<? super T> getComparator() {
            if (this.hasCharacteristics(4)) {
               return var3;
            } else {
               throw new IllegalStateException();
            }
         }
      }

      return new OROIHROHIRIOOOCCICOOOICHRCOCHI(IntStream.range(0, var0).spliterator());
   }

   static <InElementT, OutElementT> Spliterator<OutElementT> map(
      final Spliterator<InElementT> var0, final Function<? super InElementT, ? extends OutElementT> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new Spliterator<OutElementT>() {
         @Override
         public boolean tryAdvance(Consumer<? super OutElementT> var1x) {
            return var0.tryAdvance(var2 -> var1x.accept(var1.apply(var2)));
         }

         @Override
         public void forEachRemaining(Consumer<? super OutElementT> var1x) {
            var0.forEachRemaining(var2 -> var1x.accept(var1.apply(var2)));
         }

         @Override
         public Spliterator<OutElementT> trySplit() {
            Spliterator var1x = var0.trySplit();
            return var1x != null ? COCRRIIORICRHHIIIIORHRCHRIOCHR.map(var1x, var1) : null;
         }

         @Override
         public long estimateSize() {
            return var0.estimateSize();
         }

         @Override
         public int characteristics() {
            return var0.characteristics() & -262;
         }
      };
   }

   static <T> Spliterator<T> filter(final Spliterator<T> var0, final Predicate<? super T> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );

      class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Spliterator<T>, Consumer<T> {
         T holder = (T)null;

         @Override
         public void accept(T var1x) {
            this.holder = (T)var1x;
         }

         @Override
         public boolean tryAdvance(Consumer<? super T> var1x) {
            while (var0.tryAdvance(this)) {
               boolean var2;
               try {
                  if (!var1.test(this.holder)) {
                     continue;
                  }

                  var1x.accept(this.holder);
                  var2 = true;
               } finally {
                  this.holder = null;
               }

               return var2;
            }

            return false;
         }

         @Override
         public Spliterator<T> trySplit() {
            Spliterator var1x = var0.trySplit();
            return var1x == null ? null : COCRRIIORICRHHIIIIORHRCHRIOCHR.filter(var1x, var1);
         }

         @Override
         public long estimateSize() {
            return var0.estimateSize() / 2L;
         }

         @Override
         public Comparator<? super T> getComparator() {
            return var0.getComparator();
         }

         @Override
         public int characteristics() {
            return var0.characteristics() & 277;
         }
      }

      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   static <InElementT, OutElementT> Spliterator<OutElementT> flatMap(
      Spliterator<InElementT> var0, Function<? super InElementT, Spliterator<OutElementT>> var1, int var2, long var3
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 16384) == 0, "flatMap does not support SUBSIZED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 4) == 0, "flatMap does not support SORTED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new COCRRIIORICRHHIIIIORHRCHRIOCHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<>(null, var0, var1, var2, var3);
   }

   static <InElementT> OfInt flatMapToInt(Spliterator<InElementT> var0, Function<? super InElementT, OfInt> var1, int var2, long var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 16384) == 0, "flatMap does not support SUBSIZED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 4) == 0, "flatMap does not support SORTED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(null, var0, var1, var2, var3);
   }

   static <InElementT> OfLong flatMapToLong(Spliterator<InElementT> var0, Function<? super InElementT, OfLong> var1, int var2, long var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 16384) == 0, "flatMap does not support SUBSIZED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 4) == 0, "flatMap does not support SORTED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new COCRRIIORICRHHIIIIORHRCHRIOCHR.RCOORCCHCORROOCRICIICHHOIOROOI(null, var0, var1, var2, var3);
   }

   static <InElementT> OfDouble flatMapToDouble(Spliterator<InElementT> var0, Function<? super InElementT, OfDouble> var1, int var2, long var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 16384) == 0, "flatMap does not support SUBSIZED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         (var2 & 4) == 0, "flatMap does not support SORTED characteristic"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new COCRRIIORICRHHIIIIORHRCHRIOCHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(null, var0, var1, var2, var3);
   }

   static final class CCCRIROROCORHRRIIOCIOHRCROIOHH<InElementT>
      extends COCRRIIORICRHHIIIIORHRCHRIOCHR.CRRCORCHIOCRROCCCHRORCOORCCRCI<InElementT, Integer, IntConsumer, OfInt>
      implements OfInt {
      CCCRIROROCORHRRIIOCIOHRCROIOHH(OfInt var1, Spliterator<InElementT> var2, Function<? super InElementT, OfInt> var3, int var4, long var5) {
         super(var1, var2, var3, COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH::new, var4, var5);
      }
   }

   static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<InElementT>
      extends COCRRIIORICRHHIIIIORHRCHRIOCHR.CRRCORCHIOCRROCCCHRORCOORCCRCI<InElementT, Double, DoubleConsumer, OfDouble>
      implements OfDouble {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH(OfDouble var1, Spliterator<InElementT> var2, Function<? super InElementT, OfDouble> var3, int var4, long var5) {
         super(var1, var2, var3, COCRRIIORICRHHIIIIORHRCHRIOCHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH::new, var4, var5);
      }
   }

   abstract static class CRRCORCHIOCRROCCCHRORCOORCCRCI<InElementT, OutElementT, OutConsumerT, OutSpliteratorT extends OfPrimitive<OutElementT, OutConsumerT, OutSpliteratorT>>
      extends COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI<InElementT, OutElementT, OutSpliteratorT>
      implements OfPrimitive<OutElementT, OutConsumerT, OutSpliteratorT> {
      CRRCORCHIOCRROCCCHRORCOORCCRCI(
         OutSpliteratorT var1,
         Spliterator<InElementT> var2,
         Function<? super InElementT, OutSpliteratorT> var3,
         COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<InElementT, OutSpliteratorT> var4,
         int var5,
         long var6
      ) {
         super((OutSpliteratorT)var1, var2, var3, var4, var5, var6);
      }

      @Override
      public final boolean tryAdvance(OutConsumerT var1) {
         while (this.prefix == null || !this.prefix.tryAdvance((OutConsumerT)var1)) {
            this.prefix = null;
            if (!this.OCIIRIRICHIHCROCICIHCIRHRRIRIH.tryAdvance(var1x -> {
               Spliterator var10002 = this.OIIRCCHOCRHCCRIHCOCRRCROCOHRCO.apply(var1x);
            })) {
               return false;
            }
         }

         if (this.estimatedSize != Long.MAX_VALUE) {
            this.estimatedSize--;
         }

         return true;
      }

      @Override
      public final void forEachRemaining(OutConsumerT var1) {
         if (this.prefix != null) {
            this.prefix.forEachRemaining((OutConsumerT)var1);
            this.prefix = null;
         }

         this.OCIIRIRICHIHCROCICIHCIRHRRIRIH.forEachRemaining(var2 -> {
            OfPrimitive var3 = this.OIIRCCHOCRHCCRIHCOCRRCROCOHRCO.apply(var2);
            if (var3 != null) {
               var3.forEachRemaining(var1);
            }
         });
         this.estimatedSize = 0L;
      }
   }

   abstract static class ORHIICHHOORORCHROCCICIIICCRHHI<InElementT, OutElementT, OutSpliteratorT extends Spliterator<OutElementT>>
      implements Spliterator<OutElementT> {
      @Weak
      @Nullable
      OutSpliteratorT prefix;
      final Spliterator<InElementT> OCIIRIRICHIHCROCICIHCIRHRRIRIH;
      final Function<? super InElementT, OutSpliteratorT> OIIRCCHOCRHCCRIHCOCRRCROCOHRCO;
      final COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<InElementT, OutSpliteratorT> ROCOIIIHRIIRROIRIIIICOCICRCCRO;
      int characteristics;
      long estimatedSize;

      ORHIICHHOORORCHROCCICIIICCRHHI(
         OutSpliteratorT var1,
         Spliterator<InElementT> var2,
         Function<? super InElementT, OutSpliteratorT> var3,
         COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<InElementT, OutSpliteratorT> var4,
         int var5,
         long var6
      ) {
         this.prefix = (OutSpliteratorT)var1;
         this.OCIIRIRICHIHCROCICIHCIRHRRIRIH = var2;
         this.OIIRCCHOCRHCCRIHCOCRRCROCOHRCO = var3;
         this.ROCOIIIHRIIRROIRIIIICOCICRCCRO = var4;
         this.characteristics = var5;
         this.estimatedSize = var6;
      }

      @Override
      public final boolean tryAdvance(Consumer<? super OutElementT> var1) {
         while (this.prefix == null || !this.prefix.tryAdvance(var1)) {
            this.prefix = null;
            if (!this.OCIIRIRICHIHCROCICIHCIRHRRIRIH.tryAdvance(var1x -> this.prefix = this.OIIRCCHOCRHCCRIHCOCRRCROCOHRCO.apply(var1x))) {
               return false;
            }
         }

         if (this.estimatedSize != Long.MAX_VALUE) {
            this.estimatedSize--;
         }

         return true;
      }

      @Override
      public final void forEachRemaining(Consumer<? super OutElementT> var1) {
         if (this.prefix != null) {
            this.prefix.forEachRemaining(var1);
            this.prefix = null;
         }

         this.OCIIRIRICHIHCROCICIHCIRHRRIRIH.forEachRemaining(var2 -> {
            Spliterator var3 = this.OIIRCCHOCRHCCRIHCOCRRCROCOHRCO.apply(var2);
            if (var3 != null) {
               var3.forEachRemaining(var1);
            }
         });
         this.estimatedSize = 0L;
      }

      @Override
      public final OutSpliteratorT trySplit() {
         Spliterator var1 = this.OCIIRIRICHIHCROCICIHCIRHRRIRIH.trySplit();
         if (var1 != null) {
            int var6 = this.characteristics & -65;
            long var3 = this.estimateSize();
            if (var3 < Long.MAX_VALUE) {
               var3 /= 2L;
               this.estimatedSize -= var3;
               this.characteristics = var6;
            }

            Spliterator var5 = this.ROCOIIIHRIIRROIRIIIICOCICRCCRO.newFlatMapSpliterator(this.prefix, var1, this.OIIRCCHOCRHCCRIHCOCRRCROCOHRCO, var6, var3);
            this.prefix = null;
            return (OutSpliteratorT)var5;
         } else if (this.prefix != null) {
            Spliterator var2 = this.prefix;
            this.prefix = null;
            return (OutSpliteratorT)var2;
         } else {
            return null;
         }
      }

      @Override
      public final long estimateSize() {
         if (this.prefix != null) {
            this.estimatedSize = Math.max(this.estimatedSize, this.prefix.estimateSize());
         }

         return Math.max(this.estimatedSize, 0L);
      }

      @Override
      public final int characteristics() {
         return this.characteristics;
      }

      @FunctionalInterface
      interface RHCIRCIHHHIORORHORCHCOIHCRHRHR<InElementT, OutSpliteratorT extends Spliterator<?>> {
         OutSpliteratorT newFlatMapSpliterator(
            OutSpliteratorT var1, Spliterator<InElementT> var2, Function<? super InElementT, OutSpliteratorT> var3, int var4, long var5
         );
      }
   }

   static final class RCOORCCHCORROOCRICIICHHOIOROOI<InElementT>
      extends COCRRIIORICRHHIIIIORHRCHRIOCHR.CRRCORCHIOCRROCCCHRORCOORCCRCI<InElementT, Long, LongConsumer, OfLong>
      implements OfLong {
      RCOORCCHCORROOCRICIICHHOIOROOI(OfLong var1, Spliterator<InElementT> var2, Function<? super InElementT, OfLong> var3, int var4, long var5) {
         super(var1, var2, var3, COCRRIIORICRHHIIIIORHRCHRIOCHR.RCOORCCHCORROOCRICIICHHOIOROOI::new, var4, var5);
      }
   }

   static final class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<InElementT, OutElementT>
      extends COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI<InElementT, OutElementT, Spliterator<OutElementT>> {
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
         Spliterator<OutElementT> var1, Spliterator<InElementT> var2, Function<? super InElementT, Spliterator<OutElementT>> var3, int var4, long var5
      ) {
         super(var1, var2, var3, COCRRIIORICRHHIIIIORHRCHRIOCHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::new, var4, var5);
      }
   }
}
