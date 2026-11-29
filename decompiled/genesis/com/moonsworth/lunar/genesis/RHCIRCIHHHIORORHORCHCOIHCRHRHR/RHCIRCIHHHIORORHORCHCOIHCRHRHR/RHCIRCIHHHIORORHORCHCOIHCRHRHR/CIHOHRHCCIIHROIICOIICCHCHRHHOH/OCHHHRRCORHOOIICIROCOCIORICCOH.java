package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class OCHHHRRCORHOOIICIROCOCIORICCOH<E> extends AbstractCollection<E> implements CICCCORRCIIORIRHIRRCORRRCOIHCC<E> {
   @LazyInit
   @Nullable
   private transient Set<E> elementSet;
   @LazyInit
   @Nullable
   private transient Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entrySet;

   @Override
   public boolean isEmpty() {
      return this.entrySet().isEmpty();
   }

   @Override
   public boolean contains(@Nullable Object var1) {
      return this.count(var1) > 0;
   }

   @CanIgnoreReturnValue
   @Override
   public final boolean add(@Nullable E var1) {
      this.add((E)var1, 1);
      return true;
   }

   @CanIgnoreReturnValue
   @Override
   public int add(@Nullable E var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @CanIgnoreReturnValue
   @Override
   public final boolean remove(@Nullable Object var1) {
      return this.remove(var1, 1) > 0;
   }

   @CanIgnoreReturnValue
   @Override
   public int remove(@Nullable Object var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @CanIgnoreReturnValue
   @Override
   public int setCount(@Nullable E var1, int var2) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, (E)var1, var2);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean setCount(@Nullable E var1, int var2, int var3) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, (E)var1, var2, var3);
   }

   @CanIgnoreReturnValue
   @Override
   public final boolean addAll(Collection<? extends E> var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   @CanIgnoreReturnValue
   @Override
   public final boolean removeAll(Collection<?> var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this, var1);
   }

   @CanIgnoreReturnValue
   @Override
   public final boolean retainAll(Collection<?> var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI(this, var1);
   }

   @Override
   public abstract void clear();

   @Override
   public Set<E> elementSet() {
      Set var1 = this.elementSet;
      if (var1 == null) {
         this.elementSet = var1 = this.createElementSet();
      }

      return var1;
   }

   Set<E> createElementSet() {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   abstract Iterator<E> elementIterator();

   @Override
   public Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entrySet() {
      Set var1 = this.entrySet;
      if (var1 == null) {
         this.entrySet = var1 = this.createEntrySet();
      }

      return var1;
   }

   Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> createEntrySet() {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI();
   }

   abstract Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator();

   abstract int distinctElements();

   @Override
   public final boolean equals(@Nullable Object var1) {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   @Override
   public final int hashCode() {
      return this.entrySet().hashCode();
   }

   @Override
   public final String toString() {
      return this.entrySet().toString();
   }

   class OROIHROHIRIOOOCCICOOOICHRCOCHI extends ROCCCRCCICIHCICHCIROHOCCICCHCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<E> {
      @Override
      CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RHHCHIORCRICHHROOCHCRIHOCIRCHH() {
         return OCHHHRRCORHOOIICIROCOCIORICCOH.this;
      }

      @Override
      public Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> iterator() {
         return OCHHHRRCORHOOIICIROCOCIORICCOH.this.entryIterator();
      }

      @Override
      public int size() {
         return OCHHHRRCORHOOIICIROCOCIORICCOH.this.distinctElements();
      }
   }

   class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI<E> {
      @Override
      CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RHHCHIORCRICHHROOCHCRIHOCIRCHH() {
         return OCHHHRRCORHOOIICIROCOCIORICCOH.this;
      }

      @Override
      public Iterator<E> iterator() {
         return OCHHHRRCORHOOIICIROCOCIORICCOH.this.elementIterator();
      }
   }
}
