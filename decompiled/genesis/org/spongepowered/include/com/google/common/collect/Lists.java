package org.spongepowered.include.com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import org.spongepowered.include.com.google.common.base.Function;
import org.spongepowered.include.com.google.common.base.Objects;
import org.spongepowered.include.com.google.common.base.Preconditions;

public final class Lists {
   public static <E> ArrayList<E> newArrayList() {
      return new ArrayList<>();
   }

   public static <F, T> List<T> transform(List<F> var0, Function<? super F, ? extends T> var1) {
      return (List<T>)(var0 instanceof RandomAccess ? new Lists.TransformingRandomAccessList<>(var0, var1) : new Lists.TransformingSequentialList<>(var0, var1));
   }

   public static <T> List<T> reverse(List<T> var0) {
      if (var0 instanceof ImmutableList) {
         return ((ImmutableList)var0).reverse();
      } else if (var0 instanceof Lists.ReverseList) {
         return ((Lists.ReverseList)var0).getForwardList();
      } else {
         return (List<T>)(var0 instanceof RandomAccess ? new Lists.RandomAccessReverseList<>(var0) : new Lists.ReverseList<>(var0));
      }
   }

   static boolean equalsImpl(List<?> var0, @Nullable Object var1) {
      if (var1 == Preconditions.checkNotNull(var0)) {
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
               if (!Objects.equal(var0.get(var4), var2.get(var4))) {
                  return false;
               }
            }

            return true;
         } else {
            return Iterators.elementsEqual(var0.iterator(), var2.iterator());
         }
      }
   }

   static int indexOfImpl(List<?> var0, @Nullable Object var1) {
      if (var0 instanceof RandomAccess) {
         return indexOfRandomAccess(var0, var1);
      } else {
         ListIterator var2 = var0.listIterator();

         while (var2.hasNext()) {
            if (Objects.equal(var1, var2.next())) {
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
            if (Objects.equal(var1, var2.previous())) {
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

   private static class RandomAccessReverseList<T> extends Lists.ReverseList<T> implements RandomAccess {
      RandomAccessReverseList(List<T> var1) {
         super(var1);
      }
   }

   private static class ReverseList<T> extends AbstractList<T> {
      private final List<T> forwardList;

      ReverseList(List<T> var1) {
         this.forwardList = Preconditions.checkNotNull(var1);
      }

      List<T> getForwardList() {
         return this.forwardList;
      }

      private int reverseIndex(int var1) {
         int var2 = this.size();
         Preconditions.checkElementIndex(var1, var2);
         return var2 - 1 - var1;
      }

      private int reversePosition(int var1) {
         int var2 = this.size();
         Preconditions.checkPositionIndex(var1, var2);
         return var2 - var1;
      }

      @Override
      public void add(int var1, @Nullable T var2) {
         this.forwardList.add(this.reversePosition(var1), (T)var2);
      }

      @Override
      public void clear() {
         this.forwardList.clear();
      }

      @Override
      public T remove(int var1) {
         return this.forwardList.remove(this.reverseIndex(var1));
      }

      @Override
      protected void removeRange(int var1, int var2) {
         this.subList(var1, var2).clear();
      }

      @Override
      public T set(int var1, @Nullable T var2) {
         return this.forwardList.set(this.reverseIndex(var1), (T)var2);
      }

      @Override
      public T get(int var1) {
         return this.forwardList.get(this.reverseIndex(var1));
      }

      @Override
      public int size() {
         return this.forwardList.size();
      }

      @Override
      public List<T> subList(int var1, int var2) {
         Preconditions.checkPositionIndexes(var1, var2, this.size());
         return Lists.reverse(this.forwardList.subList(this.reversePosition(var2), this.reversePosition(var1)));
      }

      @Override
      public Iterator<T> iterator() {
         return this.listIterator();
      }

      @Override
      public ListIterator<T> listIterator(int var1) {
         int var2 = this.reversePosition(var1);
         final ListIterator var3 = this.forwardList.listIterator(var2);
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
               return ReverseList.this.reversePosition(var3.nextIndex());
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
               CollectPreconditions.checkRemove(this.canRemoveOrSet);
               var3.remove();
               this.canRemoveOrSet = false;
            }

            @Override
            public void set(T var1) {
               Preconditions.checkState(this.canRemoveOrSet);
               var3.set(var1);
            }
         };
      }
   }

   private static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements Serializable, RandomAccess {
      final List<F> fromList;
      final Function<? super F, ? extends T> function;

      TransformingRandomAccessList(List<F> var1, Function<? super F, ? extends T> var2) {
         this.fromList = Preconditions.checkNotNull(var1);
         this.function = Preconditions.checkNotNull(var2);
      }

      @Override
      public void clear() {
         this.fromList.clear();
      }

      @Override
      public T get(int var1) {
         return (T)this.function.apply(this.fromList.get(var1));
      }

      @Override
      public Iterator<T> iterator() {
         return this.listIterator();
      }

      @Override
      public ListIterator<T> listIterator(int var1) {
         return new TransformedListIterator<F, T>(this.fromList.listIterator(var1)) {
            @Override
            T transform(F var1) {
               return (T)TransformingRandomAccessList.this.function.apply((F)var1);
            }
         };
      }

      @Override
      public boolean isEmpty() {
         return this.fromList.isEmpty();
      }

      @Override
      public boolean removeIf(Predicate<? super T> var1) {
         Preconditions.checkNotNull(var1);
         return this.fromList.removeIf(var2 -> var1.test((T)this.function.apply(var2)));
      }

      @Override
      public T remove(int var1) {
         return (T)this.function.apply(this.fromList.remove(var1));
      }

      @Override
      public int size() {
         return this.fromList.size();
      }
   }

   private static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
      final List<F> fromList;
      final Function<? super F, ? extends T> function;

      TransformingSequentialList(List<F> var1, Function<? super F, ? extends T> var2) {
         this.fromList = Preconditions.checkNotNull(var1);
         this.function = Preconditions.checkNotNull(var2);
      }

      @Override
      public void clear() {
         this.fromList.clear();
      }

      @Override
      public int size() {
         return this.fromList.size();
      }

      @Override
      public ListIterator<T> listIterator(int var1) {
         return new TransformedListIterator<F, T>(this.fromList.listIterator(var1)) {
            @Override
            T transform(F var1) {
               return (T)TransformingSequentialList.this.function.apply((F)var1);
            }
         };
      }

      @Override
      public boolean removeIf(Predicate<? super T> var1) {
         Preconditions.checkNotNull(var1);
         return this.fromList.removeIf(var2 -> var1.test((T)this.function.apply(var2)));
      }
   }
}
