package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.concurrent.LazyInit;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
final class ORCCRCHOOIOCCORIRHICIIOCHIHHHO<E> extends RIHOIOIHIIHHORRORRIICOCHRCIIII<E> {
   final transient E OHOOOIICIIROOHIRRIORCIOOIIIROI;
   @LazyInit
   private transient int cachedHashCode;

   ORCCRCHOOIOCCORIRHICIIOCHIHHHO(E var1) {
      this.OHOOOIICIIROOHIRRIORCIOOIIIROI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         (E)var1
      );
   }

   ORCCRCHOOIOCCORIRHICIIOCHIHHHO(E var1, int var2) {
      this.OHOOOIICIIROOHIRRIORCIOOIIIROI = (E)var1;
      this.cachedHashCode = var2;
   }

   @Override
   public int size() {
      return 1;
   }

   @Override
   public boolean contains(Object var1) {
      return this.OHOOOIICIIROOHIRRIORCIOOIIIROI.equals(var1);
   }

   @Override
   public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.ORIHRCRHRRIOHOCICRICOCCRIROCCI(this.OHOOOIICIIROOHIRRIORCIOOIIIROI);
   }

   @Override
   CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
      return CIIRCOCIRRROCRCICORRRIOCRRIRRC.CIOHCRRCROROHOCHHRCHOHRCROIICO(this.OHOOOIICIIROOHIRRIORCIOOIIIROI);
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      var1[var2] = this.OHOOOIICIIROOHIRRIORCIOOIIIROI;
      return var2 + 1;
   }

   @Override
   public final int hashCode() {
      int var1 = this.cachedHashCode;
      if (var1 == 0) {
         this.cachedHashCode = var1 = this.OHOOOIICIIROOHIRRIORCIOOIIIROI.hashCode();
      }

      return var1;
   }

   @Override
   boolean isHashCodeFast() {
      return this.cachedHashCode != 0;
   }

   @Override
   public String toString() {
      return '[' + this.OHOOOIICIIROOHIRRIORCIOOIIIROI.toString() + ']';
   }
}
