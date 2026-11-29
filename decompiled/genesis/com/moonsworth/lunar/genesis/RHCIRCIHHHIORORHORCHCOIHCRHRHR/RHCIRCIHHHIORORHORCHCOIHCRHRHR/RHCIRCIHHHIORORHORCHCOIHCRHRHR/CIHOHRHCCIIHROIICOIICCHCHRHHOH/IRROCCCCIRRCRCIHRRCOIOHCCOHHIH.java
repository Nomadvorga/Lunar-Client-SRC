package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.Iterator;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class IRROCCCCIRRCRCIHRRCOIOHCCOHHIH<T> extends RIIRCHROICOICIIOHCRRRIRRROCORI<T> implements Serializable {
   final RIIRCHROICOICIIOHCRRRIRRROCORI<? super T> RCHORHOHOCICHCRRCHOHICCCHRHCIO;
   private static final long OICIOCIHROIICIOHIHCHOIOCRHICIC = 0L;

   IRROCCCCIRRCRCIHRRCOIOHCCOHHIH(RIIRCHROICOICIIOHCRRRIRRROCORI<? super T> var1) {
      this.RCHORHOHOCICHCRRCHOHICCCHRHCIO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   @Override
   public int compare(T var1, T var2) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.compare((T)var2, (T)var1);
   }

   @Override
   public <S extends T> RIIRCHROICOICIIOHCRRRIRRROCORI<S> ROORHHOHIRRIOCOIRCORRRICIOROCH() {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO;
   }

   @Override
   public <E extends T> E min(E var1, E var2) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.max((E)var1, (E)var2);
   }

   @Override
   public <E extends T> E min(E var1, E var2, E var3, E... var4) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.max((E)var1, (E)var2, (E)var3, (E[])var4);
   }

   @Override
   public <E extends T> E min(Iterator<E> var1) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.max(var1);
   }

   @Override
   public <E extends T> E min(Iterable<E> var1) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.max(var1);
   }

   @Override
   public <E extends T> E max(E var1, E var2) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.min((E)var1, (E)var2);
   }

   @Override
   public <E extends T> E max(E var1, E var2, E var3, E... var4) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.min((E)var1, (E)var2, (E)var3, (E[])var4);
   }

   @Override
   public <E extends T> E max(Iterator<E> var1) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.min(var1);
   }

   @Override
   public <E extends T> E max(Iterable<E> var1) {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.min(var1);
   }

   @Override
   public int hashCode() {
      return -this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof IRROCCCCIRRCRCIHRRCOIOHCCOHHIH) {
         IRROCCCCIRRCRCIHRRCOIOHCCOHHIH var2 = (IRROCCCCIRRCRCIHRRCOIOHCCOHHIH)var1;
         return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO.equals(var2.RCHORHOHOCICHCRRCHOHICCCHRHCIO);
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      return this.RCHORHOHOCICHCRRCHOHICCCHRHCIO + ".reverse()";
   }
}
