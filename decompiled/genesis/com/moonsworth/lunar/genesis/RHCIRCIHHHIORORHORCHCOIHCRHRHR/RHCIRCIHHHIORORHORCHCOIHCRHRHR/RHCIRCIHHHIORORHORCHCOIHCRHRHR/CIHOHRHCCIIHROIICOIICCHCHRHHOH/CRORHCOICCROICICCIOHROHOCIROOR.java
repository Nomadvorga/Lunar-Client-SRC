package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.AbstractList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class CRORHCOICCROICICCIOHROHOCIROOR<E> extends AbstractList<List<E>> implements RandomAccess {
   private final transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<List<E>> RRCCIRHOOICRICIRICIRCHRRRRCHHC;
   private final transient int[] HORHCIIOICOHRHHIROCRIRROIIIOIR;

   static <E> List<List<E>> create(List<? extends List<? extends E>> var0) {
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = new CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.size());

      for (List var3 : var0) {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC var4 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.HORHHICRICRIRORRRICCCOOHOHHIHI(var3);
         if (var4.isEmpty()) {
            return CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRIOHCOHCIOHCIHIOCCRCCHIROCOOR();
         }

         var1.RHCRORHHHHHOOICIOORORRHCIHOCII(var4);
      }

      return new CRORHCOICCROICICCIOHROHOCIROOR<>(var1.IRICRCRCICCCCCROOCOOCOHRIORHRC());
   }

   CRORHCOICCROICICCIOHROHOCIROOR(CIIRCOCIRRROCRCICORRRIOCRRIRRC<List<E>> var1) {
      this.RRCCIRHOOICRICIRICIRCHRRRRCHHC = var1;
      int[] var2 = new int[var1.size() + 1];
      var2[var1.size()] = 1;

      try {
         for (int var3 = var1.size() - 1; var3 >= 0; var3--) {
            var2[var3] = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.checkedMultiply(
               var2[var3 + 1], ((List)var1.get(var3)).size()
            );
         }
      } catch (ArithmeticException var4) {
         throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
      }

      this.HORHCIIOICOHRHHIROCRIRROIIIOIR = var2;
   }

   private int getAxisIndexForProductIndex(int var1, int var2) {
      return var1 / this.HORHCIIOICOHRHHIROCRIRROIIIOIR[var2 + 1] % this.RRCCIRHOOICRICIRICIRCHRRRRCHHC.get(var2).size();
   }

   @Override
   public int indexOf(Object var1) {
      if (!(var1 instanceof List)) {
         return -1;
      } else {
         List var2 = (List)var1;
         if (var2.size() != this.RRCCIRHOOICRICIRICIRCHRRRRCHHC.size()) {
            return -1;
         } else {
            ListIterator var3 = var2.listIterator();
            int var4 = 0;

            while (var3.hasNext()) {
               int var5 = var3.nextIndex();
               int var6 = this.RRCCIRHOOICRICIRICIRCHRRRRCHHC.get(var5).indexOf(var3.next());
               if (var6 == -1) {
                  return -1;
               }

               var4 += var6 * this.HORHCIIOICOHRHHIROCRIRROIIIOIR[var5 + 1];
            }

            return var4;
         }
      }
   }

   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IORHOOROICOORIICOOIHHICOIHHCRI(final int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
         var1, this.size()
      );
      return new CIIRCOCIRRROCRCICORRRIOCRRIRRC<E>() {
         @Override
         public int size() {
            return CRORHCOICCROICICCIOHROHOCIROOR.this.RRCCIRHOOICRICIRICIRCHRRRRCHHC.size();
         }

         @Override
         public E get(int var1x) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
               var1x, this.size()
            );
            int var2 = CRORHCOICCROICICCIOHROHOCIROOR.this.getAxisIndexForProductIndex(var1, var1x);
            return CRORHCOICCROICICCIOHROHOCIROOR.this.RRCCIRHOOICRICIRICIRCHRRRRCHHC.get(var1x).get(var2);
         }

         @Override
         boolean isPartialView() {
            return true;
         }
      };
   }

   @Override
   public int size() {
      return this.HORHCIIOICOHRHHIROCRIRROIIIOIR[0];
   }

   @Override
   public boolean contains(@Nullable Object var1) {
      return this.indexOf(var1) != -1;
   }
}
