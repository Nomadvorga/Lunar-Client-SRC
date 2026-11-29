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
public final class CIHCCCICCIHOORHHIIORCHICRIROCI extends OHOICORIHCIHIRCCHHCIRHIIICOOIH {
   public static final int HRIRRCCCCRICOHROIORHRCOCRHCCCO = 2;
   public static final short HRIIRHIRHOCOHOOHRORHOOCOIHCIRI = 16384;

   private CIHCCCICCIHOORHHIIORCHICRIROCI() {
   }

   public static int hashCode(short var0) {
      return var0;
   }

   public static short checkedCast(long var0) {
      short var2 = (short)((int)var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument((long)var2 == var0, "Out of range: %s", var0);
      return var2;
   }

   public static short saturatedCast(long var0) {
      if (var0 > 32767L) {
         return 32767;
      } else {
         return var0 < -32768L ? -32768 : (short)((int)var0);
      }
   }

   public static int compare(short var0, short var1) {
      return var0 - var1;
   }

   public static boolean contains(short[] var0, short var1) {
      for (short var5 : var0) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   public static int indexOf(short[] var0, short var1) {
      return indexOf(var0, var1, 0, var0.length);
   }

   private static int indexOf(short[] var0, short var1, int var2, int var3) {
      for (int var4 = var2; var4 < var3; var4++) {
         if (var0[var4] == var1) {
            return var4;
         }
      }

      return -1;
   }

   public static int indexOf(short[] var0, short[] var1) {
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

   public static int lastIndexOf(short[] var0, short var1) {
      return lastIndexOf(var0, var1, 0, var0.length);
   }

   private static int lastIndexOf(short[] var0, short var1, int var2, int var3) {
      for (int var4 = var3 - 1; var4 >= var2; var4--) {
         if (var0[var4] == var1) {
            return var4;
         }
      }

      return -1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
   public static short min(short... var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length > 0);
      short var1 = var0[0];

      for (int var2 = 1; var2 < var0.length; var2++) {
         if (var0[var2] < var1) {
            var1 = var0[var2];
         }
      }

      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
   public static short max(short... var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length > 0);
      short var1 = var0[0];

      for (int var2 = 1; var2 < var0.length; var2++) {
         if (var0[var2] > var1) {
            var1 = var0[var2];
         }
      }

      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static short constrainToRange(short var0, short var1, short var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 <= var2, "min (%s) must be less than or equal to max (%s)", (int)var1, (int)var2);
      return var0 < var1 ? var1 : (var0 < var2 ? var0 : var2);
   }

   public static short[] concat(short[]... var0) {
      int var1 = 0;

      for (short[] var5 : var0) {
         var1 += var5.length;
      }

      short[] var8 = new short[var1];
      int var9 = 0;

      for (short[] var7 : var0) {
         System.arraycopy(var7, 0, var8, var9, var7.length);
         var9 += var7.length;
      }

      return var8;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static byte[] toByteArray(short var0) {
      return new byte[]{(byte)(var0 >> 8), (byte)var0};
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static short fromByteArray(byte[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length >= 2, "array too small: %s < %s", var0.length, 2);
      return fromBytes(var0[0], var0[1]);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static short fromBytes(byte var0, byte var1) {
      return (short)(var0 << 8 | var1 & 255);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<String, Short> HHHOCROIRCCHHRHCRRRRHRRHOHRICR() {
      return CIHCCCICCIHOORHHIIORCHICRIROCI.ORHIICHHOORORCHROCCICIIICCRHHI.IOCCOCOCIOIIOHIOHOICIORCCOCIIR;
   }

   public static short[] ensureCapacity(short[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 >= 0, "Invalid minLength: %s", var1);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2 >= 0, "Invalid padding: %s", var2);
      return var0.length < var1 ? Arrays.copyOf(var0, var1 + var2) : var0;
   }

   public static String join(String var0, short... var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      if (var1.length == 0) {
         return "";
      } else {
         StringBuilder var2 = new StringBuilder(var1.length * 6);
         var2.append(var1[0]);

         for (int var3 = 1; var3 < var1.length; var3++) {
            var2.append(var0).append(var1[var3]);
         }

         return var2.toString();
      }
   }

   public static Comparator<short[]> lexicographicalComparator() {
      return CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.INSTANCE;
   }

   public static void sortDescending(short[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      sortDescending(var0, 0, var0.length);
   }

   public static void sortDescending(short[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var0.length);
      Arrays.sort(var0, var1, var2);
      reverse(var0, var1, var2);
   }

   public static void reverse(short[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      reverse(var0, 0, var0.length);
   }

   public static void reverse(short[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var0.length);
      int var3 = var1;

      for (int var4 = var2 - 1; var3 < var4; var4--) {
         short var5 = var0[var3];
         var0[var3] = var0[var4];
         var0[var4] = var5;
         var3++;
      }
   }

   public static short[] toArray(Collection<? extends Number> var0) {
      if (var0 instanceof CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI) {
         return ((CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var0).toShortArray();
      } else {
         Object[] var1 = var0.toArray();
         int var2 = var1.length;
         short[] var3 = new short[var2];

         for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = ((Number)COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1[var4])).shortValue();
         }

         return var3;
      }
   }

   public static List<Short> asList(short... var0) {
      return (List<Short>)(var0.length == 0 ? Collections.emptyList() : new CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0));
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH<String, Short>
      implements Serializable {
      static final CIHCCCICCIHOORHHIIORCHICRIROCI.ORHIICHHOORORCHROCCICIIICCRHHI IOCCOCOCIOIIOHIOHOICIORCCOCIIR = new CIHCCCICCIHOORHHIIORCHICRIROCI.ORHIICHHOORORCHROCCICIIICCRHHI();
      private static final long CRIIHIHIOOIRHIROHIIICCCIOCOIOH = 1L;

      protected Short doForward(String var1) {
         return Short.decode(var1);
      }

      protected String doBackward(Short var1) {
         return var1.toString();
      }

      @Override
      public String toString() {
         return "Shorts.stringConverter()";
      }

      private Object readResolve() {
         return IOCCOCOCIOIIOHIOHOICIORCCOCIIR;
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends AbstractList<Short> implements Serializable, RandomAccess {
      final short[] RRHHCOHIICICIOIICIRICICOIIHORR;
      final int HICOOOHICRRRCROCICIROCICCOORCI;
      final int OCIORHOIOOHRHCHHHHIHHCHHHHROHR;
      private static final long IORCRHRHRIRHHOHHHICIOOHCOCRRRI = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(short[] var1) {
         this(var1, 0, var1.length);
      }

      OROIHROHIRIOOOCCICOOOICHRCOCHI(short[] var1, int var2, int var3) {
         this.RRHHCOHIICICIOIICIRICICOIIHORR = var1;
         this.HICOOOHICRRRCROCICIROCICCOORCI = var2;
         this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR = var3;
      }

      @Override
      public int size() {
         return this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR - this.HICOOOHICRRRCROCICIROCICCOORCI;
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      public Short get(int var1) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         return this.RRHHCOHIICICIOIICIRICICOIIHORR[this.HICOOOHICRRRCROCICIROCICCOORCI + var1];
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         return var1 instanceof Short
            && CIHCCCICCIHOORHHIIORCHICRIROCI.indexOf(
                  this.RRHHCOHIICICIOIICIRICICOIIHORR, (Short)var1, this.HICOOOHICRRRCROCICIROCICCOORCI, this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR
               )
               != -1;
      }

      @Override
      public int indexOf(@Nullable Object var1) {
         if (var1 instanceof Short) {
            int var2 = CIHCCCICCIHOORHHIIORCHICRIROCI.indexOf(
               this.RRHHCOHIICICIOIICIRICICOIIHORR, (Short)var1, this.HICOOOHICRRRCROCICIROCICCOORCI, this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR
            );
            if (var2 >= 0) {
               return var2 - this.HICOOOHICRRRCROCICIROCICCOORCI;
            }
         }

         return -1;
      }

      @Override
      public int lastIndexOf(@Nullable Object var1) {
         if (var1 instanceof Short) {
            int var2 = CIHCCCICCIHOORHHIIORCHICRIROCI.lastIndexOf(
               this.RRHHCOHIICICIOIICIRICICOIIHORR, (Short)var1, this.HICOOOHICRRRCROCICIROCICCOORCI, this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR
            );
            if (var2 >= 0) {
               return var2 - this.HICOOOHICRRRCROCICIROCICCOORCI;
            }
         }

         return -1;
      }

      public Short set(int var1, Short var2) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         short var3 = this.RRHHCOHIICICIOIICIRICICOIIHORR[this.HICOOOHICRRRCROCICIROCICCOORCI + var1];
         this.RRHHCOHIICICIOIICIRICICOIIHORR[this.HICOOOHICRRRCROCICIROCICCOORCI + var1] = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         return var3;
      }

      @Override
      public List<Short> subList(int var1, int var2) {
         int var3 = this.size();
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var3);
         return (List<Short>)(var1 == var2
            ? Collections.emptyList()
            : new CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               this.RRHHCOHIICICIOIICIRICICOIIHORR, this.HICOOOHICRRRCROCICIROCICCOORCI + var1, this.HICOOOHICRRRCROCICIROCICCOORCI + var2
            ));
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 instanceof CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI) {
            CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
            int var3 = this.size();
            if (var2.size() != var3) {
               return false;
            } else {
               for (int var4 = 0; var4 < var3; var4++) {
                  if (this.RRHHCOHIICICIOIICIRICICOIIHORR[this.HICOOOHICRRRCROCICIROCICCOORCI + var4]
                     != var2.RRHHCOHIICICIOIICIRICICOIIHORR[var2.HICOOOHICRRRCROCICIROCICCOORCI + var4]) {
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

         for (int var2 = this.HICOOOHICRRRCROCICIROCICCOORCI; var2 < this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR; var2++) {
            var1 = 31 * var1 + CIHCCCICCIHOORHHIIORCHICRIROCI.hashCode(this.RRHHCOHIICICIOIICIRICICOIIHORR[var2]);
         }

         return var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.size() * 6);
         var1.append('[').append(this.RRHHCOHIICICIOIICIRICICOIIHORR[this.HICOOOHICRRRCROCICIROCICCOORCI]);

         for (int var2 = this.HICOOOHICRRRCROCICIROCICCOORCI + 1; var2 < this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR; var2++) {
            var1.append(", ").append(this.RRHHCOHIICICIOIICIRICICOIIHORR[var2]);
         }

         return var1.append(']').toString();
      }

      short[] toShortArray() {
         return Arrays.copyOfRange(this.RRHHCOHIICICIOIICIRICICOIIHORR, this.HICOOOHICRRRCROCICIROCICCOORCI, this.OCIORHOIOOHRHCHHHHIHHCHHHHROHR);
      }
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Comparator<short[]> {
      INSTANCE;

      public int compare(short[] var1, short[] var2) {
         int var3 = Math.min(var1.length, var2.length);

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = CIHCCCICCIHOORHHIIORCHICRIROCI.compare(var1[var4], var2[var4]);
            if (var5 != 0) {
               return var5;
            }
         }

         return var1.length - var2.length;
      }

      @Override
      public String toString() {
         return "Shorts.lexicographicalComparator()";
      }
   }
}
