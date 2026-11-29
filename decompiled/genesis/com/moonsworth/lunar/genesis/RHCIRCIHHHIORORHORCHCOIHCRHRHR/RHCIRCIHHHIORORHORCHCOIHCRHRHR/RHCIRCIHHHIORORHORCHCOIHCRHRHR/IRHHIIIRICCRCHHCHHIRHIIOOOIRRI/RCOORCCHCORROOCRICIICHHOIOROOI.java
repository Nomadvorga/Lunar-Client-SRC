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
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class RCOORCCHCORROOCRICIICHHOIOROOI extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   public static final int HOHCOROHROICRCOOCHHIRIORIOHHOO = 4;

   private RCOORCCHCORROOCRICIICHHOIOROOI() {
   }

   public static int hashCode(float var0) {
      return Float.valueOf(var0).hashCode();
   }

   public static int compare(float var0, float var1) {
      return Float.compare(var0, var1);
   }

   public static boolean isFinite(float var0) {
      return Float.NEGATIVE_INFINITY < var0 && var0 < Float.POSITIVE_INFINITY;
   }

   public static boolean contains(float[] var0, float var1) {
      for (float var5 : var0) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   public static int indexOf(float[] var0, float var1) {
      return indexOf(var0, var1, 0, var0.length);
   }

   private static int indexOf(float[] var0, float var1, int var2, int var3) {
      for (int var4 = var2; var4 < var3; var4++) {
         if (var0[var4] == var1) {
            return var4;
         }
      }

      return -1;
   }

   public static int indexOf(float[] var0, float[] var1) {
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

   public static int lastIndexOf(float[] var0, float var1) {
      return lastIndexOf(var0, var1, 0, var0.length);
   }

   private static int lastIndexOf(float[] var0, float var1, int var2, int var3) {
      for (int var4 = var3 - 1; var4 >= var2; var4--) {
         if (var0[var4] == var1) {
            return var4;
         }
      }

      return -1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
   public static float min(float... var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length > 0);
      float var1 = var0[0];

      for (int var2 = 1; var2 < var0.length; var2++) {
         var1 = Math.min(var1, var0[var2]);
      }

      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
   public static float max(float... var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length > 0);
      float var1 = var0[0];

      for (int var2 = 1; var2 < var0.length; var2++) {
         var1 = Math.max(var1, var0[var2]);
      }

      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static float constrainToRange(float var0, float var1, float var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 <= var2, "min (%s) must be less than or equal to max (%s)", var1, var2);
      return Math.min(Math.max(var0, var1), var2);
   }

   public static float[] concat(float[]... var0) {
      int var1 = 0;

      for (float[] var5 : var0) {
         var1 += var5.length;
      }

      float[] var8 = new float[var1];
      int var9 = 0;

      for (float[] var7 : var0) {
         System.arraycopy(var7, 0, var8, var9, var7.length);
         var9 += var7.length;
      }

      return var8;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<String, Float> HHHOCROIRCCHHRHCRRRRHRRHOHRICR() {
      return RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ROOOHCHICOHICHCCICCIIHCICORHRR;
   }

   public static float[] ensureCapacity(float[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 >= 0, "Invalid minLength: %s", var1);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2 >= 0, "Invalid padding: %s", var2);
      return var0.length < var1 ? Arrays.copyOf(var0, var1 + var2) : var0;
   }

   public static String join(String var0, float... var1) {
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

   public static Comparator<float[]> lexicographicalComparator() {
      return RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.INSTANCE;
   }

   public static void sortDescending(float[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      sortDescending(var0, 0, var0.length);
   }

   public static void sortDescending(float[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var0.length);
      Arrays.sort(var0, var1, var2);
      reverse(var0, var1, var2);
   }

   public static void reverse(float[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      reverse(var0, 0, var0.length);
   }

   public static void reverse(float[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var0.length);
      int var3 = var1;

      for (int var4 = var2 - 1; var3 < var4; var4--) {
         float var5 = var0[var3];
         var0[var3] = var0[var4];
         var0[var4] = var5;
         var3++;
      }
   }

   public static float[] toArray(Collection<? extends Number> var0) {
      if (var0 instanceof RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
         return ((RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0).toFloatArray();
      } else {
         Object[] var1 = var0.toArray();
         int var2 = var1.length;
         float[] var3 = new float[var2];

         for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = ((Number)COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1[var4])).floatValue();
         }

         return var3;
      }
   }

   public static List<Float> asList(float... var0) {
      return (List<Float>)(var0.length == 0 ? Collections.emptyList() : new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @Nullable
   public static Float tryParse(String var0) {
      if (CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIIIHRORRCCRICIICIOOICOHOHHHCC.matcher(var0).matches()) {
         try {
            return Float.parseFloat(var0);
         } catch (NumberFormatException var2) {
         }
      }

      return null;
   }

   private static enum ORHIICHHOORORCHROCCICIIICCRHHI implements Comparator<float[]> {
      INSTANCE;

      public int compare(float[] var1, float[] var2) {
         int var3 = Math.min(var1.length, var2.length);

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = Float.compare(var1[var4], var2[var4]);
            if (var5 != 0) {
               return var5;
            }
         }

         return var1.length - var2.length;
      }

      @Override
      public String toString() {
         return "Floats.lexicographicalComparator()";
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<String, Float>
      implements Serializable {
      static final RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI ROOOHCHICOHICHCCICCIIHCICORHRR = new RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      private static final long RIROCRIHHOCORIRCRCCIHHOIHROICO = 1L;

      protected Float doForward(String var1) {
         return Float.valueOf(var1);
      }

      protected String doBackward(Float var1) {
         return var1.toString();
      }

      @Override
      public String toString() {
         return "Floats.stringConverter()";
      }

      private Object readResolve() {
         return ROOOHCHICOHICHCCICCIIHCICORHRR;
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractList<Float> implements Serializable, RandomAccess {
      final float[] CCHHHOHICIIHORRRHHCCOIICRCICHI;
      final int IHHCOIOCIOCHHICHCCOHIRCHCHHHHR;
      final int RROCHHIOORROCCCHRHCHHRRIIROHOI;
      private static final long OOHOIRRRRICOOCOCIHIIOIHCHIIHOC = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(float[] var1) {
         this(var1, 0, var1.length);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(float[] var1, int var2, int var3) {
         this.CCHHHOHICIIHORRRHHCCOIICRCICHI = var1;
         this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR = var2;
         this.RROCHHIOORROCCCHRHCHHRRIIROHOI = var3;
      }

      @Override
      public int size() {
         return this.RROCHHIOORROCCCHRHCHHRRIIROHOI - this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR;
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      public Float get(int var1) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         return this.CCHHHOHICIIHORRRHHCCOIICRCICHI[this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + var1];
      }

      @Override
      public boolean contains(Object var1) {
         return var1 instanceof Float
            && RCOORCCHCORROOCRICIICHHOIOROOI.indexOf(
                  this.CCHHHOHICIIHORRRHHCCOIICRCICHI, (Float)var1, this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR, this.RROCHHIOORROCCCHRHCHHRRIIROHOI
               )
               != -1;
      }

      @Override
      public int indexOf(Object var1) {
         if (var1 instanceof Float) {
            int var2 = RCOORCCHCORROOCRICIICHHOIOROOI.indexOf(
               this.CCHHHOHICIIHORRRHHCCOIICRCICHI, (Float)var1, this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR, this.RROCHHIOORROCCCHRHCHHRRIIROHOI
            );
            if (var2 >= 0) {
               return var2 - this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR;
            }
         }

         return -1;
      }

      @Override
      public int lastIndexOf(Object var1) {
         if (var1 instanceof Float) {
            int var2 = RCOORCCHCORROOCRICIICHHOIOROOI.lastIndexOf(
               this.CCHHHOHICIIHORRRHHCCOIICRCICHI, (Float)var1, this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR, this.RROCHHIOORROCCCHRHCHHRRIIROHOI
            );
            if (var2 >= 0) {
               return var2 - this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR;
            }
         }

         return -1;
      }

      public Float set(int var1, Float var2) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         float var3 = this.CCHHHOHICIIHORRRHHCCOIICRCICHI[this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + var1];
         this.CCHHHOHICIIHORRRHHCCOIICRCICHI[this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + var1] = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         return var3;
      }

      @Override
      public List<Float> subList(int var1, int var2) {
         int var3 = this.size();
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var3);
         return (List<Float>)(var1 == var2
            ? Collections.emptyList()
            : new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.CCHHHOHICIIHORRRHHCCOIICRCICHI, this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + var1, this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + var2
            ));
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 instanceof RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            int var3 = this.size();
            if (var2.size() != var3) {
               return false;
            } else {
               for (int var4 = 0; var4 < var3; var4++) {
                  if (this.CCHHHOHICIIHORRRHHCCOIICRCICHI[this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + var4]
                     != var2.CCHHHOHICIIHORRRHHCCOIICRCICHI[var2.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + var4]) {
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

         for (int var2 = this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR; var2 < this.RROCHHIOORROCCCHRHCHHRRIIROHOI; var2++) {
            var1 = 31 * var1 + RCOORCCHCORROOCRICIICHHOIOROOI.hashCode(this.CCHHHOHICIIHORRRHHCCOIICRCICHI[var2]);
         }

         return var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.size() * 12);
         var1.append('[').append(this.CCHHHOHICIIHORRRHHCCOIICRCICHI[this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR]);

         for (int var2 = this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR + 1; var2 < this.RROCHHIOORROCCCHRHCHHRRIIROHOI; var2++) {
            var1.append(", ").append(this.CCHHHOHICIIHORRRHHCCOIICRCICHI[var2]);
         }

         return var1.append(']').toString();
      }

      float[] toFloatArray() {
         return Arrays.copyOfRange(this.CCHHHOHICIIHORRRHHCCOIICRCICHI, this.IHHCOIOCIOCHHICHCCOHIRCHCHHHHR, this.RROCHHIOORROCCCHRHCHHRRIIROHOI);
      }
   }
}
