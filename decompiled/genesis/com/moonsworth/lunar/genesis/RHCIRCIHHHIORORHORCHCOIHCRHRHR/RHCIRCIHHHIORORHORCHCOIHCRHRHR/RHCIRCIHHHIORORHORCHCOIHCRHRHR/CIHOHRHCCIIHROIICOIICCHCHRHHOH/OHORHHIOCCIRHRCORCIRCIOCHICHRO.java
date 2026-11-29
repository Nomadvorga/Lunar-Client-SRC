package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.ObjIntConsumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class OHORHHIOCCIRHRCORCIRCIOCHICHRO<E extends Enum<E>> extends OCHHHRRCORHOOIICIROCOCIORICCOH<E> implements Serializable {
   private transient Class<E> type;
   private transient E[] enumConstants;
   private transient int[] counts;
   private transient int distinctElements;
   private transient long size;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final long HHROHOOCCIROCOICIRRHHRCRCCCCRI = 0L;

   public static <E extends Enum<E>> OHORHHIOCCIRHRCORCIRCIOCHICHRO<E> RIRRCOCOICORRICCOHICCIORRCHOCO(Class<E> var0) {
      return new OHORHHIOCCIRHRCORCIRCIOCHICHRO<>(var0);
   }

   public static <E extends Enum<E>> OHORHHIOCCIRHRCORCIRCIOCHICHRO<E> RORCHCRHRCIRHCHROIRCOCCICRHOIR(Iterable<E> var0) {
      Iterator var1 = var0.iterator();
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1.hasNext(), "EnumMultiset constructor passed empty Iterable"
      );
      OHORHHIOCCIRHRCORCIRCIOCHICHRO var2 = new OHORHHIOCCIRHRCORCIRCIOCHICHRO(((Enum)var1.next()).getDeclaringClass());
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var2, var0);
      return var2;
   }

   public static <E extends Enum<E>> OHORHHIOCCIRHRCORCIRCIOCHICHRO<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Iterable<E> var0, Class<E> var1) {
      OHORHHIOCCIRHRCORCIRCIOCHICHRO var2 = RIRRCOCOICORRICCOHICCIORRCHOCO(var1);
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var2, var0);
      return var2;
   }

   private OHORHHIOCCIRHRCORCIRCIOCHICHRO(Class<E> var1) {
      this.type = var1;
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1.isEnum()
      );
      this.enumConstants = (E[])var1.getEnumConstants();
      this.counts = new int[this.enumConstants.length];
   }

   private boolean isActuallyE(@Nullable Object var1) {
      if (!(var1 instanceof Enum)) {
         return false;
      } else {
         Enum var2 = (Enum)var1;
         int var3 = var2.ordinal();
         return var3 < this.enumConstants.length && this.enumConstants[var3] == var2;
      }
   }

   void checkIsE(@Nullable Object var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      if (!this.isActuallyE(var1)) {
         throw new ClassCastException("Expected an " + this.type + " but got " + var1);
      }
   }

   @Override
   int distinctElements() {
      return this.distinctElements;
   }

   @Override
   public int size() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(
         this.size
      );
   }

   @Override
   public int count(@Nullable Object var1) {
      if (!this.isActuallyE(var1)) {
         return 0;
      } else {
         Enum var2 = (Enum)var1;
         return this.counts[var2.ordinal()];
      }
   }

   @CanIgnoreReturnValue
   public int add(E var1, int var2) {
      this.checkIsE(var1);
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "occurrences");
      if (var2 == 0) {
         return this.count(var1);
      } else {
         int var3 = var1.ordinal();
         int var4 = this.counts[var3];
         long var5 = (long)var4 + (long)var2;
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var5 <= 2147483647L, "too many occurrences: %s", var5
         );
         this.counts[var3] = (int)var5;
         if (var4 == 0) {
            this.distinctElements++;
         }

         this.size += (long)var2;
         return var4;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int remove(@Nullable Object var1, int var2) {
      if (!this.isActuallyE(var1)) {
         return 0;
      } else {
         Enum var3 = (Enum)var1;
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "occurrences");
         if (var2 == 0) {
            return this.count(var1);
         } else {
            int var4 = var3.ordinal();
            int var5 = this.counts[var4];
            if (var5 == 0) {
               return 0;
            } else {
               if (var5 <= var2) {
                  this.counts[var4] = 0;
                  this.distinctElements--;
                  this.size -= (long)var5;
               } else {
                  this.counts[var4] = var5 - var2;
                  this.size -= (long)var2;
               }

               return var5;
            }
         }
      }
   }

   @CanIgnoreReturnValue
   public int setCount(E var1, int var2) {
      this.checkIsE(var1);
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "count");
      int var3 = var1.ordinal();
      int var4 = this.counts[var3];
      this.counts[var3] = var2;
      this.size += (long)(var2 - var4);
      if (var4 == 0 && var2 > 0) {
         this.distinctElements++;
      } else if (var4 > 0 && var2 == 0) {
         this.distinctElements--;
      }

      return var4;
   }

   @Override
   public void clear() {
      Arrays.fill(this.counts, 0);
      this.size = 0L;
      this.distinctElements = 0;
   }

   @Override
   Iterator<E> elementIterator() {
      return new OHORHHIOCCIRHRCORCIRCIOCHICHRO<E>.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>() {
         E output(int var1) {
            return OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.enumConstants[var1];
         }
      };
   }

   @Override
   Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
      return new OHORHHIOCCIRHRCORCIRCIOCHICHRO<E>.RHCIRCIHHHIORORHORCHCOIHCRHRHR<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>() {
         CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RCOHIOOICIIHOHRRIRIOIHIORHOOHC(final int var1) {
            return new ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>() {
               public E getElement() {
                  return OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.enumConstants[var1];
               }

               @Override
               public int getCount() {
                  return OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.counts[var1];
               }
            };
         }
      };
   }

   @Override
   public void forEachEntry(ObjIntConsumer<? super E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );

      for (int var2 = 0; var2 < this.enumConstants.length; var2++) {
         if (this.counts[var2] > 0) {
            var1.accept(this.enumConstants[var2], this.counts[var2]);
         }
      }
   }

   @Override
   public Iterator<E> iterator() {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI(this);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeObject(this.type);
      HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      Class var2 = (Class)var1.readObject();
      this.type = var2;
      this.enumConstants = this.type.getEnumConstants();
      this.counts = new int[this.enumConstants.length];
      HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T> implements Iterator<T> {
      int index = 0;
      int toRemove = -1;

      abstract T output(int var1);

      @Override
      public boolean hasNext() {
         while (this.index < OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.enumConstants.length) {
            if (OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.counts[this.index] > 0) {
               return true;
            }

            this.index++;
         }

         return false;
      }

      @Override
      public T next() {
         if (!this.hasNext()) {
            throw new NoSuchElementException();
         } else {
            Object var1 = this.output(this.index);
            this.toRemove = this.index++;
            return (T)var1;
         }
      }

      @Override
      public void remove() {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.toRemove >= 0);
         if (OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.counts[this.toRemove] > 0) {
            OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.distinctElements--;
            OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.size = OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.size
               - (long)OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.counts[this.toRemove];
            OHORHHIOCCIRHRCORCIRCIOCHICHRO.this.counts[this.toRemove] = 0;
         }

         this.toRemove = -1;
      }
   }
}
