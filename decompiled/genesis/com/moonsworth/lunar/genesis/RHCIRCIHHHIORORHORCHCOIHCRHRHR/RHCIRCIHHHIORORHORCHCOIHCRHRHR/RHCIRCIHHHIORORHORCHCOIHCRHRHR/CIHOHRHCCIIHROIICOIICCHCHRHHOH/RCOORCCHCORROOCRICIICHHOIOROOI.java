package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.InvalidObjectException;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.ObjIntConsumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
abstract class RCOORCCHCORROOCRICIICHHOIOROOI<E> extends OCHHHRRCORHOOIICIROCOCIORICCOH<E> implements Serializable {
   private transient Map<E, CHCRRRHICORRHCHROCHIOHRROIRCRR> backingMap;
   private transient long size;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final long HCIOHOHHOOCCRHRIOCCRRCOIRROICI = -2250766705698539974L;

   protected RCOORCCHCORROOCRICIICHHOIOROOI(Map<E, CHCRRRHICORRHCHROCHIOHRROIRCRR> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1.isEmpty()
      );
      this.backingMap = var1;
   }

   void setBackingMap(Map<E, CHCRRRHICORRHCHROCHIOHRROIRCRR> var1) {
      this.backingMap = var1;
   }

   @Override
   public Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entrySet() {
      return super.entrySet();
   }

   @Override
   Iterator<E> elementIterator() {
      final Iterator var1 = this.backingMap.entrySet().iterator();
      return new Iterator<E>() {
         @Nullable
         Entry<E, CHCRRRHICORRHCHROCHIOHRROIRCRR> toRemove;

         @Override
         public boolean hasNext() {
            return var1.hasNext();
         }

         @Override
         public E next() {
            Entry var1x = (Entry)var1.next();
            this.toRemove = var1x;
            return (E)var1x.getKey();
         }

         @Override
         public void remove() {
            IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.toRemove != null);
            RCOORCCHCORROOCRICIICHHOIOROOI.this.size = RCOORCCHCORROOCRICIICHHOIOROOI.this.size - (long)this.toRemove.getValue().getAndSet(0);
            var1.remove();
            this.toRemove = null;
         }
      };
   }

   @Override
   Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
      final Iterator var1 = this.backingMap.entrySet().iterator();
      return new Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>() {
         @Nullable
         Entry<E, CHCRRRHICORRHCHROCHIOHRROIRCRR> toRemove;

         @Override
         public boolean hasNext() {
            return var1.hasNext();
         }

         public CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CIOCHHHOCHCCRHOIICOOOHOHORCRHI() {
            final Entry var1x = (Entry)var1.next();
            this.toRemove = var1x;
            return new ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>() {
               @Override
               public E getElement() {
                  return (E)var1x.getKey();
               }

               @Override
               public int getCount() {
                  CHCRRRHICORRHCHROCHIOHRROIRCRR var1xx = (CHCRRRHICORRHCHROCHIOHRROIRCRR)var1x.getValue();
                  if (var1xx == null || var1xx.get() == 0) {
                     CHCRRRHICORRHCHROCHIOHRROIRCRR var2 = RCOORCCHCORROOCRICIICHHOIOROOI.this.backingMap.get(this.getElement());
                     if (var2 != null) {
                        return var2.get();
                     }
                  }

                  return var1xx == null ? 0 : var1xx.get();
               }
            };
         }

         @Override
         public void remove() {
            IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.toRemove != null);
            RCOORCCHCORROOCRICIICHHOIOROOI.this.size = RCOORCCHCORROOCRICIICHHOIOROOI.this.size - (long)this.toRemove.getValue().getAndSet(0);
            var1.remove();
            this.toRemove = null;
         }
      };
   }

   @Override
   public void forEachEntry(ObjIntConsumer<? super E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.backingMap.forEach((var1x, var2) -> var1.accept(var1x, var2.get()));
   }

   @Override
   public void clear() {
      for (CHCRRRHICORRHCHROCHIOHRROIRCRR var2 : this.backingMap.values()) {
         var2.set(0);
      }

      this.backingMap.clear();
      this.size = 0L;
   }

   @Override
   int distinctElements() {
      return this.backingMap.size();
   }

   @Override
   public int size() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(
         this.size
      );
   }

   @Override
   public Iterator<E> iterator() {
      return new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   @Override
   public int count(@Nullable Object var1) {
      CHCRRRHICORRHCHROCHIOHRROIRCRR var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.backingMap, var1);
      return var2 == null ? 0 : var2.get();
   }

   @CanIgnoreReturnValue
   @Override
   public int add(@Nullable E var1, int var2) {
      if (var2 == 0) {
         return this.count(var1);
      } else {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 > 0, "occurrences cannot be negative: %s", var2
         );
         CHCRRRHICORRHCHROCHIOHRROIRCRR var3 = this.backingMap.get(var1);
         int var4;
         if (var3 == null) {
            var4 = 0;
            this.backingMap.put((E)var1, new CHCRRRHICORRHCHROCHIOHRROIRCRR(var2));
         } else {
            var4 = var3.get();
            long var5 = (long)var4 + (long)var2;
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               var5 <= 2147483647L, "too many occurrences: %s", var5
            );
            var3.add(var2);
         }

         this.size += (long)var2;
         return var4;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int remove(@Nullable Object var1, int var2) {
      if (var2 == 0) {
         return this.count(var1);
      } else {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 > 0, "occurrences cannot be negative: %s", var2
         );
         CHCRRRHICORRHCHROCHIOHRROIRCRR var3 = this.backingMap.get(var1);
         if (var3 == null) {
            return 0;
         } else {
            int var4 = var3.get();
            int var5;
            if (var4 > var2) {
               var5 = var2;
            } else {
               var5 = var4;
               this.backingMap.remove(var1);
            }

            var3.add(-var5);
            this.size -= (long)var5;
            return var4;
         }
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int setCount(@Nullable E var1, int var2) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "count");
      int var4;
      if (var2 == 0) {
         CHCRRRHICORRHCHROCHIOHRROIRCRR var3 = this.backingMap.remove(var1);
         var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var2);
      } else {
         CHCRRRHICORRHCHROCHIOHRROIRCRR var5 = this.backingMap.get(var1);
         var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var2);
         if (var5 == null) {
            this.backingMap.put((E)var1, new CHCRRRHICORRHCHROCHIOHRROIRCRR(var2));
         }
      }

      this.size += (long)(var2 - var4);
      return var4;
   }

   private static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable CHCRRRHICORRHCHROCHIOHRROIRCRR var0, int var1) {
      return var0 == null ? 0 : var0.getAndSet(var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void readObjectNoData() {
      throw new InvalidObjectException("Stream data required");
   }

   private class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Iterator<E> {
      final Iterator<Entry<E, CHCRRRHICORRHCHROCHIOHRROIRCRR>> HRIRRHIHCCORHCRCCCHOCHROHIRHCI = RCOORCCHCORROOCRICIICHHOIOROOI.this.backingMap
         .entrySet()
         .iterator();
      @Nullable
      Entry<E, CHCRRRHICORRHCHROCHIOHRROIRCRR> currentEntry;
      int occurrencesLeft;
      boolean canRemove;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      public boolean hasNext() {
         return this.occurrencesLeft > 0 || this.HRIRRHIHCCORHCRCCCHOCHROHIRHCI.hasNext();
      }

      @Override
      public E next() {
         if (this.occurrencesLeft == 0) {
            this.currentEntry = this.HRIRRHIHCCORHCRCCCHOCHROHIRHCI.next();
            this.occurrencesLeft = this.currentEntry.getValue().get();
         }

         this.occurrencesLeft--;
         this.canRemove = true;
         return this.currentEntry.getKey();
      }

      @Override
      public void remove() {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.canRemove);
         int var1 = this.currentEntry.getValue().get();
         if (var1 <= 0) {
            throw new ConcurrentModificationException();
         } else {
            if (this.currentEntry.getValue().addAndGet(-1) == 0) {
               this.HRIRRHIHCCORHCRCCCHOCHROHIRHCI.remove();
            }

            RCOORCCHCORROOCRICIICHHOIOROOI.this.size--;
            this.canRemove = false;
         }
      }
   }
}
