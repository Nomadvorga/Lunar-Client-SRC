package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Spliterator;
import java.util.function.Consumer;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
abstract class HORHHCHCCIHRCRHOICIHRHHRHORHOI<E> extends RIHOIOIHIIHHORRORRIICOCHRCIIII<E> {
   abstract E get(int var1);

   @Override
   public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
      return this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().COCHRCIRHHRCROOORIHRCIRHRHHCIH();
   }

   @Override
   public Spliterator<E> spliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.indexed(this.size(), 1297, this::get);
   }

   @Override
   public void forEach(Consumer<? super E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      int var2 = this.size();

      for (int var3 = 0; var3 < var2; var3++) {
         var1.accept(this.get(var3));
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @Override
   int copyIntoArray(Object[] var1, int var2) {
      return this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().copyIntoArray(var1, var2);
   }

   @Override
   CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
      return new CIICORCRRHCIRHHCCRRHHHCOCIOOHC<E>() {
         @Override
         public E get(int var1) {
            return (E)HORHHCHCCIHRCRHOICIHRHHRHORHOI.this.get(var1);
         }

         @Override
         boolean isPartialView() {
            return HORHHCHCCIHRCRHOICIHRHHRHORHOI.this.isPartialView();
         }

         @Override
         public int size() {
            return HORHHCHCCIHRCRHOICIHRHHRHORHOI.this.size();
         }

         @Override
         OCIOOCROCHIRCORROHHROCCIIOHOOI<E> IRIICOHCIOHHIIRICHCOCIIIOOHOOC() {
            return HORHHCHCCIHRCRHOICIHRHHRHORHOI.this;
         }
      };
   }
}
