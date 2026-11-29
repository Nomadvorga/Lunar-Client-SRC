package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class OHOIRHHIIHOICOHCOCICHIOHICCCOH<E> extends ICOHOOOOCRIRIHCIICICIRRCCROIHO<E> implements SortedSet<E> {
   protected OHOIRHHIIHOICOHCOCICHIOHICCCOH() {
   }

   protected abstract SortedSet<E> delegate();

   @Override
   public Comparator<? super E> comparator() {
      return this.delegate().comparator();
   }

   @Override
   public E first() {
      return this.delegate().first();
   }

   @Override
   public SortedSet<E> headSet(E var1) {
      return this.delegate().headSet((E)var1);
   }

   @Override
   public E last() {
      return this.delegate().last();
   }

   @Override
   public SortedSet<E> subSet(E var1, E var2) {
      return this.delegate().subSet((E)var1, (E)var2);
   }

   @Override
   public SortedSet<E> tailSet(E var1) {
      return this.delegate().tailSet((E)var1);
   }

   private int unsafeCompare(@Nullable Object var1, @Nullable Object var2) {
      Comparator var3 = this.comparator();
      return var3 == null ? ((Comparable)var1).compareTo(var2) : var3.compare(var1, var2);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @Override
   protected boolean standardContains(@Nullable Object var1) {
      try {
         Object var3 = this.tailSet((E)var1).first();
         return this.unsafeCompare(var3, var1) == 0;
      } catch (NoSuchElementException | NullPointerException | ClassCastException var4) {
         return false;
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @Override
   protected boolean standardRemove(@Nullable Object var1) {
      try {
         Iterator var3 = this.tailSet((E)var1).iterator();
         if (var3.hasNext()) {
            Object var4 = var3.next();
            if (this.unsafeCompare(var4, var1) == 0) {
               var3.remove();
               return true;
            }
         }

         return false;
      } catch (NullPointerException | ClassCastException var5) {
         return false;
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected SortedSet<E> standardSubSet(E var1, E var2) {
      return this.tailSet((E)var1).headSet((E)var2);
   }
}
