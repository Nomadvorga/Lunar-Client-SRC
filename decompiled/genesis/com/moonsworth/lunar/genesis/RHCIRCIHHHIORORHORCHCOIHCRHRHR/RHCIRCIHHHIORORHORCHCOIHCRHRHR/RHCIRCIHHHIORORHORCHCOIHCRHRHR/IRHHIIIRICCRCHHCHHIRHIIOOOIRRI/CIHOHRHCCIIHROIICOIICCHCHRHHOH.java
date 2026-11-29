package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterators;
import java.util.Spliterator.OfDouble;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends CCCRIROROCORHRRIIOCIOHRCROIOHH {
   public static final int HHIRICCRHRRRICRRHRHIOCCIHORCOR = 8;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static final Pattern RIIIHRORRCCRICIICIOOICOHOHHHCC = fpPattern();

   private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
   }

   public static int hashCode(double var0) {
      return Double.valueOf(var0).hashCode();
   }

   public static int compare(double var0, double var2) {
      return Double.compare(var0, var2);
   }

   public static boolean isFinite(double var0) {
      return Double.NEGATIVE_INFINITY < var0 && var0 < Double.POSITIVE_INFINITY;
   }

   public static boolean contains(double[] var0, double var1) {
      for (double var6 : var0) {
         if (var6 == var1) {
            return true;
         }
      }

      return false;
   }

   public static int indexOf(double[] var0, double var1) {
      return indexOf(var0, var1, 0, var0.length);
   }

   private static int indexOf(double[] var0, double var1, int var3, int var4) {
      for (int var5 = var3; var5 < var4; var5++) {
         if (var0[var5] == var1) {
            return var5;
         }
      }

      return -1;
   }

   public static int indexOf(double[] var0, double[] var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0, "array");
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1, "target");
      if (var1.length == 0) {
         return 0;
      } else {
         label28:
         for (int var2 = 0; var2 < var0.length - var1.length + 1; var2++) {
            for (int var3 = 0; var3 < var1.length; var3++) {
               if (var0[var2 + var3] != var1[var3]) {
                  continue label28;
               }
            }

            return var2;
         }

         return -1;
      }
   }

   public static int lastIndexOf(double[] var0, double var1) {
      return lastIndexOf(var0, var1, 0, var0.length);
   }

   private static int lastIndexOf(double[] var0, double var1, int var3, int var4) {
      for (int var5 = var4 - 1; var5 >= var3; var5--) {
         if (var0[var5] == var1) {
            return var5;
         }
      }

      return -1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
   public static double min(double... var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length > 0);
      double var1 = var0[0];

      for (int var3 = 1; var3 < var0.length; var3++) {
         var1 = Math.min(var1, var0[var3]);
      }

      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
   public static double max(double... var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length > 0);
      double var1 = var0[0];

      for (int var3 = 1; var3 < var0.length; var3++) {
         var1 = Math.max(var1, var0[var3]);
      }

      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static double constrainToRange(double var0, double var2, double var4) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2 <= var4, "min (%s) must be less than or equal to max (%s)", var2, var4);
      return Math.min(Math.max(var0, var2), var4);
   }

   public static double[] concat(double[]... var0) {
      int var1 = 0;

      for (double[] var5 : var0) {
         var1 += var5.length;
      }

      double[] var8 = new double[var1];
      int var9 = 0;

      for (double[] var7 : var0) {
         System.arraycopy(var7, 0, var8, var9, var7.length);
         var9 += var7.length;
      }

      return var8;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<String, Double> HHHOCROIRCCHHRHCRRRRHRRHOHRICR() {
      return CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHORRIRIOCRIOORCCCCIIIOHCIORH;
   }

   public static double[] ensureCapacity(double[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 >= 0, "Invalid minLength: %s", var1);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2 >= 0, "Invalid padding: %s", var2);
      return var0.length < var1 ? Arrays.copyOf(var0, var1 + var2) : var0;
   }

   public static String join(String var0, double... var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      if (var1.length == 0) {
         return "";
      } else {
         StringBuilder var2 = new StringBuilder(var1.length * 12);
         var2.append(var1[0]);

         for (int var3 = 1; var3 < var1.length; var3++) {
            var2.append(var0).append(var1[var3]);
         }

         return var2.toString();
      }
   }

   public static Comparator<double[]> lexicographicalComparator() {
      return CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.INSTANCE;
   }

   public static void sortDescending(double[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      sortDescending(var0, 0, var0.length);
   }

   public static void sortDescending(double[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var0.length);
      Arrays.sort(var0, var1, var2);
      reverse(var0, var1, var2);
   }

   public static void reverse(double[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      reverse(var0, 0, var0.length);
   }

   public static void reverse(double[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var0.length);
      int var3 = var1;

      for (int var4 = var2 - 1; var3 < var4; var4--) {
         double var5 = var0[var3];
         var0[var3] = var0[var4];
         var0[var4] = var5;
         var3++;
      }
   }

   public static double[] toArray(Collection<? extends Number> var0) {
      if (var0 instanceof CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
         return ((CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0).toDoubleArray();
      } else {
         Object[] var1 = var0.toArray();
         int var2 = var1.length;
         double[] var3 = new double[var2];

         for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = ((Number)COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1[var4])).doubleValue();
         }

         return var3;
      }
   }

   public static List<Double> asList(double... var0) {
      return (List<Double>)(var0.length == 0 ? Collections.emptyList() : new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static Pattern fpPattern() {
      String var0 = "(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)";
      String var1 = var0 + "(?:[eE][+-]?\\d+#)?[fFdD]?";
      String var2 = "(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)";
      String var3 = "0[xX]" + var2 + "[pP][+-]?\\d+#[fFdD]?";
      String var4 = "[+-]?(?:NaN|Infinity|" + var1 + "|" + var3 + ")";
      var4 = var4.replace("#", "+");
      return Pattern.compile(var4);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @Nullable
   public static Double tryParse(String var0) {
      if (RIIIHRORRCCRICIICIOOICOHOHHHCC.matcher(var0).matches()) {
         try {
            return Double.parseDouble(var0);
         } catch (NumberFormatException var2) {
         }
      }

      return null;
   }

   private static enum ORHIICHHOORORCHROCCICIIICCRHHI implements Comparator<double[]> {
      INSTANCE;

      public int compare(double[] var1, double[] var2) {
         int var3 = Math.min(var1.length, var2.length);

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = Double.compare(var1[var4], var2[var4]);
            if (var5 != 0) {
               return var5;
            }
         }

         return var1.length - var2.length;
      }

      @Override
      public String toString() {
         return "Doubles.lexicographicalComparator()";
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<String, Double>
      implements Serializable {
      static final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI HRHORRIRIOCRIOORCCCCIIIOHCIORH = new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      private static final long CCRRIHRRCOICRICRCHIRCICIHHCORR = 1L;

      protected Double doForward(String var1) {
         return Double.valueOf(var1);
      }

      protected String doBackward(Double var1) {
         return var1.toString();
      }

      @Override
      public String toString() {
         return "Doubles.stringConverter()";
      }

      private Object readResolve() {
         return HRHORRIRIOCRIOORCCCCIIIOHCIORH;
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractList<Double> implements Serializable, RandomAccess {
      final double[] ROCRRCOOCRHRICHOCCHRRIOOIIHCIH;
      final int HCHCRIOCOCORHCORCCOIOICCRICRRC;
      final int HIIHRRIICROHICOCIRROIIRICICRRO;
      private static final long OOIRCHCOICCHIIOROIHOCHHIHHCHOH = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(double[] var1) {
         this(var1, 0, var1.length);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(double[] var1, int var2, int var3) {
         this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH = var1;
         this.HCHCRIOCOCORHCORCCOIOICCRICRRC = var2;
         this.HIIHRRIICROHICOCIRROIIRICICRRO = var3;
      }

      @Override
      public int size() {
         return this.HIIHRRIICROHICOCIRROIIRICICRRO - this.HCHCRIOCOCORHCORCCOIOICCRICRRC;
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      public Double get(int var1) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         return this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[this.HCHCRIOCOCORHCORCCOIOICCRICRRC + var1];
      }

      public OfDouble spliterator() {
         return Spliterators.spliterator(this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH, this.HCHCRIOCOCORHCORCCOIOICCRICRRC, this.HIIHRRIICROHICOCIRROIIRICICRRO, 0);
      }

      @Override
      public boolean contains(Object var1) {
         return var1 instanceof Double
            && CIHOHRHCCIIHROIICOIICCHCHRHHOH.indexOf(
                  this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH, (Double)var1, this.HCHCRIOCOCORHCORCCOIOICCRICRRC, this.HIIHRRIICROHICOCIRROIIRICICRRO
               )
               != -1;
      }

      @Override
      public int indexOf(Object var1) {
         if (var1 instanceof Double) {
            int var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.indexOf(
               this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH, (Double)var1, this.HCHCRIOCOCORHCORCCOIOICCRICRRC, this.HIIHRRIICROHICOCIRROIIRICICRRO
            );
            if (var2 >= 0) {
               return var2 - this.HCHCRIOCOCORHCORCCOIOICCRICRRC;
            }
         }

         return -1;
      }

      @Override
      public int lastIndexOf(Object var1) {
         if (var1 instanceof Double) {
            int var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.lastIndexOf(
               this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH, (Double)var1, this.HCHCRIOCOCORHCORCCOIOICCRICRRC, this.HIIHRRIICROHICOCIRROIIRICICRRO
            );
            if (var2 >= 0) {
               return var2 - this.HCHCRIOCOCORHCORCCOIOICCRICRRC;
            }
         }

         return -1;
      }

      public Double set(int var1, Double var2) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         double var3 = this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[this.HCHCRIOCOCORHCORCCOIOICCRICRRC + var1];
         this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[this.HCHCRIOCOCORHCORCCOIOICCRICRRC + var1] = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         return var3;
      }

      @Override
      public List<Double> subList(int var1, int var2) {
         int var3 = this.size();
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var3);
         return (List<Double>)(var1 == var2
            ? Collections.emptyList()
            : new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH, this.HCHCRIOCOCORHCORCCOIOICCRICRRC + var1, this.HCHCRIOCOCORHCORCCOIOICCRICRRC + var2
            ));
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 instanceof CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            int var3 = this.size();
            if (var2.size() != var3) {
               return false;
            } else {
               for (int var4 = 0; var4 < var3; var4++) {
                  if (this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[this.HCHCRIOCOCORHCORCCOIOICCRICRRC + var4]
                     != var2.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[var2.HCHCRIOCOCORHCORCCOIOICCRICRRC + var4]) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return super.equals(var1);
         }
      }

      @Override
      public int hashCode() {
         int var1 = 1;

         for (int var2 = this.HCHCRIOCOCORHCORCCOIOICCRICRRC; var2 < this.HIIHRRIICROHICOCIRROIIRICICRRO; var2++) {
            var1 = 31 * var1 + CIHOHRHCCIIHROIICOIICCHCHRHHOH.hashCode(this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[var2]);
         }

         return var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.size() * 12);
         var1.append('[').append(this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[this.HCHCRIOCOCORHCORCCOIOICCRICRRC]);

         for (int var2 = this.HCHCRIOCOCORHCORCCOIOICCRICRRC + 1; var2 < this.HIIHRRIICROHICOCIRROIIRICICRRO; var2++) {
            var1.append(", ").append(this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH[var2]);
         }

         return var1.append(']').toString();
      }

      double[] toDoubleArray() {
         return Arrays.copyOfRange(this.ROCRRCOOCRHRICHOCCHRRIOOIIHCIH, this.HCHCRIOCOCORHCORCCOIOICCRICRRC, this.HIIHRRIICROHICOCIRROIIRICICRRO);
      }
   }
}
