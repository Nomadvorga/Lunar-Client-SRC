package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class CCOCOHOCHICRCRIIHROCRCHROICICH<E> extends OHOIRHHIIHOICOHCOCICHIOHICCCOH<E> implements NavigableSet<E> {
   protected CCOCOHOCHICRCRIIHROCRCHROICICH() {
   }

   protected abstract NavigableSet<E> delegate();

   @Override
   public E lower(E var1) {
      return this.delegate().lower((E)var1);
   }

   protected E standardLower(E var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(this.headSet((E)var1, false).descendingIterator(), null);
   }

   @Override
   public E floor(E var1) {
      return this.delegate().floor((E)var1);
   }

   protected E standardFloor(E var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(this.headSet((E)var1, true).descendingIterator(), null);
   }

   @Override
   public E ceiling(E var1) {
      return this.delegate().ceiling((E)var1);
   }

   protected E standardCeiling(E var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(this.tailSet((E)var1, true).iterator(), null);
   }

   @Override
   public E higher(E var1) {
      return this.delegate().higher((E)var1);
   }

   protected E standardHigher(E var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.getNext(this.tailSet((E)var1, false).iterator(), null);
   }

   @Override
   public E pollFirst() {
      return this.delegate().pollFirst();
   }

   protected E standardPollFirst() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.iterator());
   }

   @Override
   public E pollLast() {
      return this.delegate().pollLast();
   }

   protected E standardPollLast() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.pollNext(this.descendingIterator());
   }

   protected E standardFirst() {
      return this.iterator().next();
   }

   protected E standardLast() {
      return this.descendingIterator().next();
   }

   @Override
   public NavigableSet<E> descendingSet() {
      return this.delegate().descendingSet();
   }

   @Override
   public Iterator<E> descendingIterator() {
      return this.delegate().descendingIterator();
   }

   @Override
   public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
      return this.delegate().subSet((E)var1, var2, (E)var3, var4);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected NavigableSet<E> standardSubSet(E var1, boolean var2, E var3, boolean var4) {
      return this.tailSet((E)var1, var2).headSet((E)var3, var4);
   }

   @Override
   protected SortedSet<E> standardSubSet(E var1, E var2) {
      return this.subSet((E)var1, true, (E)var2, false);
   }

   @Override
   public NavigableSet<E> headSet(E var1, boolean var2) {
      return this.delegate().headSet((E)var1, var2);
   }

   protected SortedSet<E> standardHeadSet(E var1) {
      return this.headSet((E)var1, false);
   }

   @Override
   public NavigableSet<E> tailSet(E var1, boolean var2) {
      return this.delegate().tailSet((E)var1, var2);
   }

   protected SortedSet<E> standardTailSet(E var1) {
      return this.tailSet((E)var1, true);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.ORHIICHHOORORCHROCCICIIICCRHHI<E> {
      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         super(CCOCOHOCHICRCRIIHROCRCHROICICH.this);
      }
   }
}
