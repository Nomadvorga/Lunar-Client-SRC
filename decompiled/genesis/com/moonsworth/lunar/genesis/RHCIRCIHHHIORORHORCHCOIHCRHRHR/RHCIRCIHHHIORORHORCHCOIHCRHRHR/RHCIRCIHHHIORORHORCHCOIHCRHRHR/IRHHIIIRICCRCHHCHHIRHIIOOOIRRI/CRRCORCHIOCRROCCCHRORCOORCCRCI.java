package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.Immutable;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.Spliterator.OfDouble;
import java.util.function.DoubleConsumer;
import java.util.stream.DoubleStream;
import org.checkerframework.checker.nullness.qual.Nullable;

@Immutable
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class CRRCORCHIOCRROCCCHRORCOORCCRCI implements Serializable {
   private static final CRRCORCHIOCRROCCCHRORCOORCCRCI ORRHCCIORRHOIOCORRIOIRHHCRHIRI = new CRRCORCHIOCRROCCCHRORCOORCCRCI(new double[0]);
   private final double[] CROROHRIRIRORCRCIOOCHHICHICCHR;
   private final transient int RRORORRCICORCORROOHCCRIIHHROOR;
   private final int RIHOOIIOCCRCRIRIIRRCOCIHOOROHC;

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI RIROCHRIOIOIOIIIOCCOOHCCIORIOI() {
      return ORRHCCIORRHOIOCORRIOIRHHCRHIRI;
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI ICIOORHRIRIRORIRCCHCRRRRHCRRRI(double var0) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new double[]{var0});
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI HCCOHCHROCCHIOOHCORCHCOORICRIO(double var0, double var2) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new double[]{var0, var2});
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI CHCRRRHICORRHCHROCHIOHRROIRCRR(double var0, double var2, double var4) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new double[]{var0, var2, var4});
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI CCCRIROROCORHRRIIOCIOHRCROIOHH(double var0, double var2, double var4, double var6) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new double[]{var0, var2, var4, var6});
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI ORHIICHHOORORCHROCCICIIICCRHHI(double var0, double var2, double var4, double var6, double var8) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new double[]{var0, var2, var4, var6, var8});
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI OCHHHRRCORHOOIICIROCOCIORICCOH(double var0, double var2, double var4, double var6, double var8, double var10) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new double[]{var0, var2, var4, var6, var8, var10});
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var0, double... var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2.length <= 2147483646, "the total number of elements must fit in an int");
      double[] var3 = new double[var2.length + 1];
      var3[0] = var0;
      System.arraycopy(var2, 0, var3, 1, var2.length);
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(var3);
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI ORHIICHHOORORCHROCCICIIICCRHHI(double[] var0) {
      return var0.length == 0 ? ORRHCCIORRHOIOCORRIOIRHHCRHIRI : new CRRCORCHIOCRROCCCHRORCOORCCRCI(Arrays.copyOf(var0, var0.length));
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI OOCOCHORHCRCROHCICCHIIRCHCOIIR(Collection<Double> var0) {
      return var0.isEmpty() ? ORRHCCIORRHOIOCORRIOIRHHCRHIRI : new CRRCORCHIOCRROCCCHRORCOORCCRCI(CIHOHRHCCIIHROIICOIICCHCHRHHOH.toArray(var0));
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI OHRHORRHHRICOCIHCHORICOCRHRCCO(Iterable<Double> var0) {
      return var0 instanceof Collection
         ? OOCOCHORHCRCROHCICCHIIRCHCOIIR((Collection<Double>)var0)
         : IROICOHOIOHHCRHCRICORRIHIIICCC().IIORCRCOIOOCCOHHOOIHOOOROOCHRH(var0).OCHCCHRCHHHHCICCIRCCOCCOCRCOIC();
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI OROIHROHIRIOOOCCICOOOICHRCOCHI(DoubleStream var0) {
      double[] var1 = var0.toArray();
      return var1.length == 0 ? ORRHCCIORRHOIOCORRIOIRHHCRHIRI : new CRRCORCHIOCRROCCCHRORCOORCCRCI(var1);
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI RCICRRORICIOHCHHRIRIICIRHIICOO(int var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0 >= 0, "Invalid initialCapacity: %s", var0);
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0);
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI IROICOHOIOHHCRHCRICORRIHIIICCC() {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(10);
   }

   private CRRCORCHIOCRROCCCHRORCOORCCRCI(double[] var1) {
      this(var1, 0, var1.length);
   }

   private CRRCORCHIOCRROCCCHRORCOORCCRCI(double[] var1, int var2, int var3) {
      this.CROROHRIRIRORCRCIOOCHHICHICCHR = var1;
      this.RRORORRCICORCORROOHCCRIIHHROOR = var2;
      this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC = var3;
   }

   public int length() {
      return this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC - this.RRORORRCICORCORROOHCCRIIHHROOR;
   }

   public boolean isEmpty() {
      return this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC == this.RRORORRCICORCORROOHCCRIIHHROOR;
   }

   public double get(int var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.length());
      return this.CROROHRIRIRORCRCIOOCHHICHICCHR[this.RRORORRCICORCORROOHCCRIIHHROOR + var1];
   }

   public int indexOf(double var1) {
      for (int var3 = this.RRORORRCICORCORROOHCCRIIHHROOR; var3 < this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC; var3++) {
         if (areEqual(this.CROROHRIRIRORCRCIOOCHHICHICCHR[var3], var1)) {
            return var3 - this.RRORORRCICORCORROOHCCRIIHHROOR;
         }
      }

      return -1;
   }

   public int lastIndexOf(double var1) {
      for (int var3 = this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC - 1; var3 >= this.RRORORRCICORCORROOHCCRIIHHROOR; var3--) {
         if (areEqual(this.CROROHRIRIRORCRCIOOCHHICHICCHR[var3], var1)) {
            return var3 - this.RRORORRCICORCORROOHCCRIIHHROOR;
         }
      }

      return -1;
   }

   public boolean contains(double var1) {
      return this.indexOf(var1) >= 0;
   }

   public void forEach(DoubleConsumer var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);

      for (int var2 = this.RRORORRCICORCORROOHCCRIIHHROOR; var2 < this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC; var2++) {
         var1.accept(this.CROROHRIRIRORCRCIOOCHHICHICCHR[var2]);
      }
   }

   public DoubleStream stream() {
      return Arrays.stream(this.CROROHRIRIRORCRCIOOCHHICHICCHR, this.RRORORRCICORCORROOHCCRIIHHROOR, this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC);
   }

   public double[] toArray() {
      return Arrays.copyOfRange(this.CROROHRIRIRORCRCIOOCHHICHICCHR, this.RRORORRCICORCORROOHCCRIIHHROOR, this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC);
   }

   public CRRCORCHIOCRROCCCHRORCOORCCRCI RRRROCIICIHHCCOHRCHCCOIHOHCHOH(int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, this.length());
      return var1 == var2
         ? ORRHCCIORRHOIOCORRIOIRHHCRHIRI
         : new CRRCORCHIOCRROCCCHRORCOORCCRCI(
            this.CROROHRIRIRORCRCIOOCHHICHICCHR, this.RRORORRCICORCORROOHCCRIIHHROOR + var1, this.RRORORRCICORCORROOHCCRIIHHROOR + var2
         );
   }

   private OfDouble spliterator() {
      return Spliterators.spliterator(this.CROROHRIRIRORCRCIOOCHHICHICCHR, this.RRORORRCICORCORROOHCCRIIHHROOR, this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC, 1040);
   }

   public List<Double> asList() {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof CRRCORCHIOCRROCCCHRORCOORCCRCI)) {
         return false;
      } else {
         CRRCORCHIOCRROCCCHRORCOORCCRCI var2 = (CRRCORCHIOCRROCCCHRORCOORCCRCI)var1;
         if (this.length() != var2.length()) {
            return false;
         } else {
            for (int var3 = 0; var3 < this.length(); var3++) {
               if (!areEqual(this.get(var3), var2.get(var3))) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private static boolean areEqual(double var0, double var2) {
      return Double.doubleToLongBits(var0) == Double.doubleToLongBits(var2);
   }

   @Override
   public int hashCode() {
      int var1 = 1;

      for (int var2 = this.RRORORRCICORCORROOHCCRIIHHROOR; var2 < this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC; var2++) {
         var1 *= 31;
         var1 += CIHOHRHCCIIHROIICOIICCHCHRHHOH.hashCode(this.CROROHRIRIRORCRCIOOCHHICHICCHR[var2]);
      }

      return var1;
   }

   @Override
   public String toString() {
      if (this.isEmpty()) {
         return "[]";
      } else {
         StringBuilder var1 = new StringBuilder(this.length() * 5);
         var1.append('[').append(this.CROROHRIRIRORCRCIOOCHHICHICCHR[this.RRORORRCICORCORROOHCCRIIHHROOR]);

         for (int var2 = this.RRORORRCICORCORROOHCCRIIHHROOR + 1; var2 < this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC; var2++) {
            var1.append(", ").append(this.CROROHRIRIRORCRCIOOCHHICHICCHR[var2]);
         }

         var1.append(']');
         return var1.toString();
      }
   }

   public CRRCORCHIOCRROCCCHRORCOORCCRCI CCCIROIRCOIOIOHRRHCORICCIOHIRI() {
      return this.isPartialView() ? new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.toArray()) : this;
   }

   private boolean isPartialView() {
      return this.RRORORRCICORCORROOHCCRIIHHROOR > 0 || this.RIHOOIIOCCRCRIRIIRRCOCIHOOROHC < this.CROROHRIRIRORCRCIOOCHHICHICCHR.length;
   }

   Object writeReplace() {
      return this.CCCIROIRCOIOIOHRRHCORICCIOHIRI();
   }

   Object readResolve() {
      return this.isEmpty() ? ORRHCCIORRHOIOCORRIOIRHHCRHIRI : this;
   }

   @CanIgnoreReturnValue
   public static final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private double[] array;
      private int count = 0;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1) {
         this.array = new double[var1];
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI CRCHHCCCORHIHCICIIORCOORRRICCO(double var1) {
         this.ensureRoomFor(1);
         this.array[this.count] = var1;
         this.count++;
         return this;
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI CIHOHRHCCIIHROIICOIICCHCHRHHOH(double[] var1) {
         this.ensureRoomFor(var1.length);
         System.arraycopy(var1, 0, this.array, this.count, var1.length);
         this.count += var1.length;
         return this;
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI IIORCRCOIOOCCOHHOOIHOOOROOCHRH(Iterable<Double> var1) {
         if (var1 instanceof Collection) {
            return this.HIRRCRHRCICRRCHRRIHROICHCCIRRH((Collection<Double>)var1);
         } else {
            for (Double var3 : var1) {
               this.CRCHHCCCORHIHCICIIORCOORRRICCO(var3);
            }

            return this;
         }
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI HIRRCRHRCICRRCHRRIHROICHCCIRRH(Collection<Double> var1) {
         this.ensureRoomFor(var1.size());

         for (Double var3 : var1) {
            this.array[this.count++] = var3;
         }

         return this;
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI ORHIICHHOORORCHROCCICIIICCRHHI(DoubleStream var1) {
         OfDouble var2 = var1.spliterator();
         long var3 = var2.getExactSizeIfKnown();
         if (var3 > 0L) {
            this.ensureRoomFor(RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(var3));
         }

         var2.forEachRemaining(this::CRCHHCCCORHIHCICIIORCOORRRICCO);
         return this;
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI CIHOHRHCCIIHROIICOIICCHCHRHHOH(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         this.ensureRoomFor(var1.length());
         System.arraycopy(var1.CROROHRIRIRORCRCIOOCHHICHICCHR, var1.RRORORRCICORCORROOHCCRIIHHROOR, this.array, this.count, var1.length());
         this.count = this.count + var1.length();
         return this;
      }

      private void ensureRoomFor(int var1) {
         int var2 = this.count + var1;
         if (var2 > this.array.length) {
            double[] var3 = new double[expandedCapacity(this.array.length, var2)];
            System.arraycopy(this.array, 0, var3, 0, this.count);
            this.array = var3;
         }
      }

      private static int expandedCapacity(int var0, int var1) {
         if (var1 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
         } else {
            int var2 = var0 + (var0 >> 1) + 1;
            if (var2 < var1) {
               var2 = Integer.highestOneBit(var1 - 1) << 1;
            }

            if (var2 < 0) {
               var2 = Integer.MAX_VALUE;
            }

            return var2;
         }
      }

      @CheckReturnValue
      public CRRCORCHIOCRROCCCHRORCOORCCRCI OCHCCHRCHHHHCICCIRCCOCCOCRCOIC() {
         return this.count == 0 ? CRRCORCHIOCRROCCCHRORCOORCCRCI.ORRHCCIORRHOIOCORRIOIRHHCRHIRI : new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.array, 0, this.count);
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractList<Double> implements Serializable, RandomAccess {
      private final CRRCORCHIOCRROCCCHRORCOORCCRCI CCIOCHRRCOHHHRHCHOOROOOOHHRCHH;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH = var1;
      }

      @Override
      public int size() {
         return this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.length();
      }

      public Double get(int var1) {
         return this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.get(var1);
      }

      @Override
      public boolean contains(Object var1) {
         return this.indexOf(var1) >= 0;
      }

      @Override
      public int indexOf(Object var1) {
         return var1 instanceof Double ? this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.indexOf((Double)var1) : -1;
      }

      @Override
      public int lastIndexOf(Object var1) {
         return var1 instanceof Double ? this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.lastIndexOf((Double)var1) : -1;
      }

      @Override
      public List<Double> subList(int var1, int var2) {
         return this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.RRRROCIICIHHCCOHRCHCCOIHOHCHOH(var1, var2).asList();
      }

      @Override
      public Spliterator<Double> spliterator() {
         return this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.spliterator();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.equals(var6.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH);
         } else if (!(var1 instanceof List)) {
            return false;
         } else {
            List var2 = (List)var1;
            if (this.size() != var2.size()) {
               return false;
            } else {
               int var3 = this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.RRORORRCICORCORROOHCCRIIHHROOR;

               for (Object var5 : var2) {
                  if (!(var5 instanceof Double)
                     || !CRRCORCHIOCRROCCCHRORCOORCCRCI.areEqual(this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.CROROHRIRIRORCRCIOOCHHICHICCHR[var3++], (Double)var5)) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

      @Override
      public int hashCode() {
         return this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.hashCode();
      }

      @Override
      public String toString() {
         return this.CCIOCHRRCOHHHRHCHOOROOOOHHRCHH.toString();
      }
   }
}
