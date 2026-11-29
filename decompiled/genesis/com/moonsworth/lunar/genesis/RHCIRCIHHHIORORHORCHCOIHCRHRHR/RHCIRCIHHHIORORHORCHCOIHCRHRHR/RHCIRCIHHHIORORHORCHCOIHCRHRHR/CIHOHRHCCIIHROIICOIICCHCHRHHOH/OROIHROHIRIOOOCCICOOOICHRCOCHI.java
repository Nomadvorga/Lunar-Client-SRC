package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.NoSuchElementException;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI<E> extends RCOICOIHROHHHRHRHHIHIHOHOCHIOH<E> {
   private final int RRHCHHRICICHROIHOOHIORRCHICHRO;
   private int position;

   protected abstract E get(int var1);

   protected OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1) {
      this(var1, 0);
   }

   protected OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
         var2, var1
      );
      this.RRHCHHRICICHROIHOOHIORRCHICHRO = var1;
      this.position = var2;
   }

   @Override
   public final boolean hasNext() {
      return this.position < this.RRHCHHRICICHROIHOOHIORRCHICHRO;
   }

   @Override
   public final E next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return this.get(this.position++);
      }
   }

   @Override
   public final int nextIndex() {
      return this.position;
   }

   @Override
   public final boolean hasPrevious() {
      return this.position > 0;
   }

   @Override
   public final E previous() {
      if (!this.hasPrevious()) {
         throw new NoSuchElementException();
      } else {
         return this.get(--this.position);
      }
   }

   @Override
   public final int previousIndex() {
      return this.position - 1;
   }
}
