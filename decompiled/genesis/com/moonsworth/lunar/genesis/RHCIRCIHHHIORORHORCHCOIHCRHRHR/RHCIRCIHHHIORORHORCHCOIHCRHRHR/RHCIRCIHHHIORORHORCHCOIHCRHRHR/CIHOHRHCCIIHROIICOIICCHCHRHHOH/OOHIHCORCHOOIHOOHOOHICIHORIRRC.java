package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class OOHIHCORCHOOIHOOHOOHICIHORIRRC<T> {
   private final int CCHCOROORROHORRCRCCROOORRRRIOO;
   private final Comparator<? super T> RHHIHCHCCHCOCHHOICIOIIICRCRCOO;
   private final T[] CCCCCRICORIRHCOORIRIIIRIIHIIIH;
   private int bufferSize;
   @Nullable
   private T threshold;

   public static <T extends Comparable<? super T>> OOHIHCORCHOOIHOOHOOHICIHORIRRC<T> RHHICORHOHIHICRIRROHORHICHRROO(int var0) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI());
   }

   public static <T> OOHIHCORCHOOIHOOHOOHICIHORIRRC<T> OROIHROHIRIOOOCCICOOOICHRCOCHI(int var0, Comparator<? super T> var1) {
      return new OOHIHCORCHOOIHOOHOOHICIHORIRRC<>(var1, var0);
   }

   public static <T extends Comparable<? super T>> OOHIHCORCHOOIHOOHOOHICIHORIRRC<T> RHIRCIIHRORCCOHOHROCRRIRCIIICO(int var0) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI());
   }

   public static <T> OOHIHCORCHOOIHOOHOOHICIHORIRRC<T> ORHIICHHOORORCHROCCICIIICCRHHI(int var0, Comparator<? super T> var1) {
      return new OOHIHCORCHOOIHOOHOOHICIHORIRRC<>(RIIRCHROICOICIIOHCRRRIRRROCORI.COCRRIIORICRHHIIIIORHRCHRIOCHR(var1).ROORHHOHIRRIOCOIRCORRRICIOROCH(), var0);
   }

   private OOHIHCORCHOOIHOOHOOHICIHORIRRC(Comparator<? super T> var1, int var2) {
      this.RHHIHCHCCHCOCHHOICIOIIICRCRCOO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "comparator"
      );
      this.CCHCOROORROHORRCRCCROOORRRRIOO = var2;
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 >= 0, "k (%s) must be >= 0", var2
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", var2
      );
      this.CCCCCRICORIRHCOORIRIIIRIIHIIIH = (T[])(new Object[com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.checkedMultiply(
         var2, 2
      )]);
      this.bufferSize = 0;
      this.threshold = null;
   }

   public void offer(@Nullable T var1) {
      if (this.CCHCOROORROHORRCRCCROOORRRRIOO != 0) {
         if (this.bufferSize == 0) {
            this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[0] = (T)var1;
            this.threshold = (T)var1;
            this.bufferSize = 1;
         } else if (this.bufferSize < this.CCHCOROORROHORRCRCCROOORRRRIOO) {
            this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[this.bufferSize++] = (T)var1;
            if (this.RHHIHCHCCHCOCHHOICIOIIICRCRCOO.compare((T)var1, this.threshold) > 0) {
               this.threshold = (T)var1;
            }
         } else if (this.RHHIHCHCCHCOCHHOICIOIIICRCRCOO.compare((T)var1, this.threshold) < 0) {
            this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[this.bufferSize++] = (T)var1;
            if (this.bufferSize == 2 * this.CCHCOROORROHORRCRCCROOORRRRIOO) {
               this.trim();
            }
         }
      }
   }

   private void trim() {
      int var1 = 0;
      int var2 = 2 * this.CCHCOROORROHORRCRCCROOORRRRIOO - 1;
      int var3 = 0;
      int var4 = 0;
      int var5 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.log2(
            var2 - var1, RoundingMode.CEILING
         )
         * 3;

      while (var1 < var2) {
         int var6 = var1 + var2 + 1 >>> 1;
         int var7 = this.partition(var1, var2, var6);
         if (var7 > this.CCHCOROORROHORRCRCCROOORRRRIOO) {
            var2 = var7 - 1;
         } else {
            if (var7 >= this.CCHCOROORROHORRCRCCROOORRRRIOO) {
               break;
            }

            var1 = Math.max(var7, var1 + 1);
            var3 = var7;
         }

         if (++var4 >= var5) {
            Arrays.sort(this.CCCCCRICORIRHCOORIRIIIRIIHIIIH, var1, var2, this.RHHIHCHCCHCOCHHOICIOIIICRCRCOO);
            break;
         }
      }

      this.bufferSize = this.CCHCOROORROHORRCRCCROOORRRRIOO;
      this.threshold = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var3];

      for (int var8 = var3 + 1; var8 < this.CCHCOROORROHORRCRCCROOORRRRIOO; var8++) {
         if (this.RHHIHCHCCHCOCHHOICIOIIICRCRCOO.compare(this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var8], this.threshold) > 0) {
            this.threshold = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var8];
         }
      }
   }

   private int partition(int var1, int var2, int var3) {
      Object var4 = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var3];
      this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var3] = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var2];
      int var5 = var1;

      for (int var6 = var1; var6 < var2; var6++) {
         if (this.RHHIHCHCCHCOCHHOICIOIIICRCRCOO.compare(this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var6], (T)var4) < 0) {
            this.swap(var5, var6);
            var5++;
         }
      }

      this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var2] = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var5];
      this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var5] = (T)var4;
      return var5;
   }

   private void swap(int var1, int var2) {
      Object var3 = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var1];
      this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var1] = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var2];
      this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var2] = (T)var3;
   }

   OOHIHCORCHOOIHOOHOOHICIHORIRRC<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOHIHCORCHOOIHOOHOOHICIHORIRRC<T> var1) {
      for (int var2 = 0; var2 < var1.bufferSize; var2++) {
         this.offer(var1.CCCCCRICORIRHCOORIRIIIRIIHIIIH[var2]);
      }

      return this;
   }

   public void offerAll(Iterable<? extends T> var1) {
      this.offerAll(var1.iterator());
   }

   public void offerAll(Iterator<? extends T> var1) {
      while (var1.hasNext()) {
         this.offer((T)var1.next());
      }
   }

   public List<T> topK() {
      Arrays.sort(this.CCCCCRICORIRHCOORIRIIIRIIHIIIH, 0, this.bufferSize, this.RHHIHCHCCHCOCHHOICIOIIICRCRCOO);
      if (this.bufferSize > this.CCHCOROORROHORRCRCCROOORRRRIOO) {
         Arrays.fill(this.CCCCCRICORIRHCOORIRIIIRIIHIIIH, this.CCHCOROORROHORRCRCCROOORRRRIOO, this.CCCCCRICORIRHCOORIRIIIRIIHIIIH.length, null);
         this.bufferSize = this.CCHCOROORROHORRCRCCROOORRRRIOO;
         this.threshold = this.CCCCCRICORIRHCOORIRIIIRIIHIIIH[this.CCHCOROORROHORRCRCCROOORRRRIOO - 1];
      }

      return Collections.unmodifiableList(Arrays.asList((T[])Arrays.copyOf(this.CCCCCRICORIRHCOORIRIIIRIIHIIIH, this.bufferSize)));
   }
}
