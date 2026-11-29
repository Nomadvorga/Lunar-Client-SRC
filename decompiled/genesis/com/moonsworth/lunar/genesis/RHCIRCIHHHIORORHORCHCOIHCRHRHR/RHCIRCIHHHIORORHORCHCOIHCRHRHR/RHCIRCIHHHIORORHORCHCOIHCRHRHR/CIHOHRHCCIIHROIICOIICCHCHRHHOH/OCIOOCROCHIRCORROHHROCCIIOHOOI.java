package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Predicate;
import org.checkerframework.checker.nullness.qual.Nullable;

@DoNotMock("Use ImmutableList.of or another implementation")
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public abstract class OCIOOCROCHIRCORROHHROCCIIOHOOI<E> extends AbstractCollection<E> implements Serializable {
   static final int ICRHICHICHORHHHICIRICIICCIHHCO = 1296;
   private static final Object[] RHRRIIIRIOCRCHOIRROIRIICROICCH = new Object[0];

   OCIOOCROCHIRCORROHHROCCIIOHOOI() {
   }

   public abstract HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH();

   @Override
   public Spliterator<E> spliterator() {
      return Spliterators.spliterator(this, 1296);
   }

   @Override
   public final Object[] toArray() {
      return this.toArray(RHRRIIIRIOCRCHOIRROIRIICROICCH);
   }

   @CanIgnoreReturnValue
   @Override
   public final <T> T[] toArray(T[] var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      int var2 = this.size();
      if (var1.length < var2) {
         Object[] var3 = this.internalArray();
         if (var3 != null) {
            return (T[])OCHCHIHOCCCCOHOCCCOHOIHICOCOCO.copy(var3, this.internalArrayStart(), this.internalArrayEnd(), var1);
         }

         var1 = CHORRCOHCRROIOCRHRCCHRIIIHCHIR.newArray(var1, var2);
      } else if (var1.length > var2) {
         var1[var2] = null;
      }

      this.copyIntoArray(var1, 0);
      return (T[])var1;
   }

   @Nullable
   Object[] internalArray() {
      return null;
   }

   int internalArrayStart() {
      throw new UnsupportedOperationException();
   }

   int internalArrayEnd() {
      throw new UnsupportedOperationException();
   }

   @Override
   public abstract boolean contains(@Nullable Object var1);

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final boolean add(E var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final boolean remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final boolean addAll(Collection<? extends E> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final boolean removeAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final boolean removeIf(Predicate<? super E> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean retainAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void clear() {
      throw new UnsupportedOperationException();
   }

   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OIHHHCRIOOIRRCHCOCOORRIROIIRIC() {
      switch (this.size()) {
         case 0:
            return CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRIOHCOHCIOHCIHIOCCRCCHIROCOOR();
         case 1:
            return CIIRCOCIRRROCRCICORRRIOCRRIRRC.CIOHCRRCROROHOCHHRCHOHRCROIICO(this.COCHRCIRHHRCROOORIHRCIRHRHHCIH().next());
         default:
            return new IIHRIRRICRCIHHCRCIIROIROROCHOI<>(this, this.toArray());
      }
   }

   abstract boolean isPartialView();

   @CanIgnoreReturnValue
   int copyIntoArray(Object[] var1, int var2) {
      HIIRRCRRCIICRRIRICCOHRROHIOICO var3 = this.COCHRCIRHHRCROOORIHRCIRHRHHCIH();

      while (var3.hasNext()) {
         Object var4 = var3.next();
         var1[var2++] = var4;
      }

      return var2;
   }

   Object writeReplace() {
      return new CIIRCOCIRRROCRCICORRRIOCRRIRRC.ORHIICHHOORORCHROCCICIIICCRHHI(this.toArray());
   }

   @DoNotMock
   public abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> {
      static final int RCCHHRIOCIRCOOICCCOORHOHOOHICO = 4;

      static int expandedCapacity(int var0, int var1) {
         if (var1 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
         } else {
            int var2 = var0 + (var0 >> 1) + 1;
            if (var2 < var1) {
               var2 = Integer.highestOneBit(var1 - 1) << 1;
            }

            if (var2 < 0) {
               var2 = Integer.MAX_VALUE;
            }

            return var2;
         }
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @CanIgnoreReturnValue
      public abstract OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> HORHHCHCCIHRCRHOICIHRHHRHORHOI(E var1);

      @CanIgnoreReturnValue
      public OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(E... var1) {
         for (Object var5 : var1) {
            this.HORHHCHCCIHRCRHOICIHRHHRHORHOI((E)var5);
         }

         return this;
      }

      @CanIgnoreReturnValue
      public OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(Iterable<? extends E> var1) {
         for (Object var3 : var1) {
            this.HORHHCHCCIHRCRHOICIHRHHRHORHOI((E)var3);
         }

         return this;
      }

      @CanIgnoreReturnValue
      public OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(Iterator<? extends E> var1) {
         while (var1.hasNext()) {
            this.HORHHCHCCIHRCRHOICIHRHHRHORHOI((E)var1.next());
         }

         return this;
      }

      public abstract OCIOOCROCHIRCORROHHROCCIIOHOOI<E> IRCOCHROCHHRHHOHRORHORCIOICOCR();
   }
}
