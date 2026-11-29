package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Spliterator;
import java.util.function.Consumer;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
final class OOROCIROCCRCIRIRCIRCOHRIORHOOI<E extends Enum<E>> extends RIHOIOIHIIHHORRORRIICOCHRCIIII<E> {
   private final transient EnumSet<E> IRHHCCICCROCRRRIOOOIHOCIHRIHII;
   @LazyInit
   private transient int hashCode;

   static RIHOIOIHIIHHORRORRIICOCHRCIIII RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumSet var0) {
      switch (var0.size()) {
         case 0:
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         case 1:
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC(OICRCCIHHCROIIIRRIOIIOOOHOHOIC.getOnlyElement(var0));
         default:
            return new OOROCIROCCRCIRIRCIRCOHRIORHOOI(var0);
      }
   }

   private OOROCIROCCRCIRIRCIRCOHRIORHOOI(EnumSet<E> var1) {
      this.IRHHCCICCROCRRRIOOOIHOCIHRIHII = var1;
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.iterator());
   }

   @Override
   public Spliterator<E> spliterator() {
      return this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.spliterator();
   }

   @Override
   public void forEach(Consumer<? super E> var1) {
      this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.forEach(var1);
   }

   @Override
   public int size() {
      return this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.size();
   }

   @Override
   public boolean contains(Object var1) {
      return this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.contains(var1);
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      if (var1 instanceof OOROCIROCCRCIRIRCIRCOHRIORHOOI) {
         var1 = ((OOROCIROCCRCIRIRCIRCOHRIORHOOI)var1).IRHHCCICCROCRRRIOOOIHOCIHRIHII;
      }

      return this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.containsAll((Collection<?>)var1);
   }

   @Override
   public boolean isEmpty() {
      return this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.isEmpty();
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else {
         if (var1 instanceof OOROCIROCCRCIRIRCIRCOHRIORHOOI) {
            var1 = ((OOROCIROCCRCIRIRCIRCOHRIORHOOI)var1).IRHHCCICCROCRRRIOOOIHOCIHRIHII;
         }

         return this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.equals(var1);
      }
   }

   @Override
   boolean isHashCodeFast() {
      return true;
   }

   @Override
   public int hashCode() {
      int var1 = this.hashCode;
      return var1 == 0 ? (this.hashCode = this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.hashCode()) : var1;
   }

   @Override
   public String toString() {
      return this.IRHHCCICCROCRRRIOOOIHOCIHRIHII.toString();
   }

   @Override
   Object writeReplace() {
      return new OOROCIROCCRCIRIRCIRCOHRIORHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(this.IRHHCCICCROCRRRIOOOIHOCIHRIHII);
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E extends Enum<E>> implements Serializable {
      final EnumSet<E> RCHIRICIIOHIHRROIHRORRIOCOCCHO;
      private static final long HOCCCRHRHRIRHHOHHOOCHRIROOORCC = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumSet<E> var1) {
         this.RCHIRICIIOHIHRROIHRORRIOCOCCHO = var1;
      }

      Object readResolve() {
         return new OOROCIROCCRCIRIRCIRCOHRIORHOOI(this.RCHIRICIIOHIHRROIHRORRIOCOCCHO.clone());
      }
   }
}
