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

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static Comparator<Boolean> trueFirst() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.TRUE_FIRST;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static Comparator<Boolean> falseFirst() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.FALSE_FIRST;
   }

   public static int hashCode(boolean var0) {
      return var0 ? 1231 : 1237;
   }

   public static int compare(boolean var0, boolean var1) {
      return var0 == var1 ? 0 : (var0 ? 1 : -1);
   }

   public static boolean contains(boolean[] var0, boolean var1) {
      for (boolean var5 : var0) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   public static int indexOf(boolean[] var0, boolean var1) {
      return indexOf(var0, var1, 0, var0.length);
   }

   private static int indexOf(boolean[] var0, boolean var1, int var2, int var3) {
      for (int var4 = var2; var4 < var3; var4++) {
         if (var0[var4] == var1) {
            return var4;
         }
      }

      return -1;
   }

   public static int indexOf(boolean[] var0, boolean[] var1) {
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

   public static int lastIndexOf(boolean[] var0, boolean var1) {
      return lastIndexOf(var0, var1, 0, var0.length);
   }

   private static int lastIndexOf(boolean[] var0, boolean var1, int var2, int var3) {
      for (int var4 = var3 - 1; var4 >= var2; var4--) {
         if (var0[var4] == var1) {
            return var4;
         }
      }

      return -1;
   }

   public static boolean[] concat(boolean[]... var0) {
      int var1 = 0;

      for (boolean[] var5 : var0) {
         var1 += var5.length;
      }

      boolean[] var8 = new boolean[var1];
      int var9 = 0;

      for (boolean[] var7 : var0) {
         System.arraycopy(var7, 0, var8, var9, var7.length);
         var9 += var7.length;
      }

      return var8;
   }

   public static boolean[] ensureCapacity(boolean[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 >= 0, "Invalid minLength: %s", var1);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2 >= 0, "Invalid padding: %s", var2);
      return var0.length < var1 ? Arrays.copyOf(var0, var1 + var2) : var0;
   }

   public static String join(String var0, boolean... var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      if (var1.length == 0) {
         return "";
      } else {
         StringBuilder var2 = new StringBuilder(var1.length * 7);
         var2.append(var1[0]);

         for (int var3 = 1; var3 < var1.length; var3++) {
            var2.append(var0).append(var1[var3]);
         }

         return var2.toString();
      }
   }

   public static Comparator<boolean[]> lexicographicalComparator() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.INSTANCE;
   }

   public static boolean[] toArray(Collection<Boolean> var0) {
      if (var0 instanceof com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
       {
         return ((com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0)
            .toBooleanArray();
      } else {
         Object[] var1 = var0.toArray();
         int var2 = var1.length;
         boolean[] var3 = new boolean[var2];

         for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = (Boolean)COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1[var4]);
         }

         return var3;
      }
   }

   public static List<Boolean> asList(boolean... var0) {
      return (List<Boolean>)(var0.length == 0
         ? Collections.emptyList()
         : new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0
         ));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static int countTrue(boolean... var0) {
      int var1 = 0;

      for (boolean var5 : var0) {
         if (var5) {
            var1++;
         }
      }

      return var1;
   }

   public static void reverse(boolean[] var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      reverse(var0, 0, var0.length);
   }

   public static void reverse(boolean[] var0, int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var0.length);
      int var3 = var1;

      for (int var4 = var2 - 1; var3 < var4; var4--) {
         boolean var5 = var0[var3];
         var0[var3] = var0[var4];
         var0[var4] = var5;
         var3++;
      }
   }

   private static enum ORHIICHHOORORCHROCCICIIICCRHHI implements Comparator<boolean[]> {
      INSTANCE;

      public int compare(boolean[] var1, boolean[] var2) {
         int var3 = Math.min(var1.length, var2.length);

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.compare(
               var1[var4], var2[var4]
            );
            if (var5 != 0) {
               return var5;
            }
         }

         return var1.length - var2.length;
      }

      @Override
      public String toString() {
         return "Booleans.lexicographicalComparator()";
      }
   }

   private static enum OROIHROHIRIOOOCCICOOOICHRCOCHI implements Comparator<Boolean> {
      TRUE_FIRST(1, "Booleans.trueFirst()"),
      FALSE_FIRST(-1, "Booleans.falseFirst()");

      private final int trueValue;
      private final String toString;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(int var3, String var4) {
         this.trueValue = var3;
         this.toString = var4;
      }

      public int compare(Boolean var1, Boolean var2) {
         int var3 = var1 ? this.trueValue : 0;
         int var4 = var2 ? this.trueValue : 0;
         return var4 - var3;
      }

      @Override
      public String toString() {
         return this.toString;
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractList<Boolean> implements Serializable, RandomAccess {
      final boolean[] HRCCIIOIHOHCHRCRHCICCRRCRCOCOR;
      final int RCICIIIOCHCORCCHORCRHHRROICCIC;
      final int HICHHOHHHCIHCCCOCRRHOIROCRROOI;
      private static final long IOIOHCRIOIHIHOORRRCOOHIOHIRRHI = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean[] var1) {
         this(var1, 0, var1.length);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean[] var1, int var2, int var3) {
         this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR = var1;
         this.RCICIIIOCHCORCCHORCRHHRROICCIC = var2;
         this.HICHHOHHHCIHCCCOCRRHOIROCRROOI = var3;
      }

      @Override
      public int size() {
         return this.HICHHOHHHCIHCCCOCRRHOIROCRROOI - this.RCICIIIOCHCORCCHORCRHHRROICCIC;
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      public Boolean get(int var1) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         return this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[this.RCICIIIOCHCORCCHORCRHHRROICCIC + var1];
      }

      @Override
      public boolean contains(Object var1) {
         return var1 instanceof Boolean
            && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.indexOf(
                  this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR, (Boolean)var1, this.RCICIIIOCHCORCCHORCRHHRROICCIC, this.HICHHOHHHCIHCCCOCRRHOIROCRROOI
               )
               != -1;
      }

      @Override
      public int indexOf(Object var1) {
         if (var1 instanceof Boolean) {
            int var2 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.indexOf(
               this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR, (Boolean)var1, this.RCICIIIOCHCORCCHORCRHHRROICCIC, this.HICHHOHHHCIHCCCOCRRHOIROCRROOI
            );
            if (var2 >= 0) {
               return var2 - this.RCICIIIOCHCORCCHORCRHHRROICCIC;
            }
         }

         return -1;
      }

      @Override
      public int lastIndexOf(Object var1) {
         if (var1 instanceof Boolean) {
            int var2 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.lastIndexOf(
               this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR, (Boolean)var1, this.RCICIIIOCHCORCCHORCRHHRROICCIC, this.HICHHOHHHCIHCCCOCRRHOIROCRROOI
            );
            if (var2 >= 0) {
               return var2 - this.RCICIIIOCHCORCCHORCRHHRROICCIC;
            }
         }

         return -1;
      }

      public Boolean set(int var1, Boolean var2) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.size());
         boolean var3 = this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[this.RCICIIIOCHCORCCHORCRHHRROICCIC + var1];
         this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[this.RCICIIIOCHCORCCHORCRHHRROICCIC + var1] = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         return var3;
      }

      @Override
      public List<Boolean> subList(int var1, int var2) {
         int var3 = this.size();
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, var3);
         return (List<Boolean>)(var1 == var2
            ? Collections.emptyList()
            : new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR, this.RCICIIIOCHCORCCHORCRHHRROICCIC + var1, this.RCICIIIOCHCORCCHORCRHHRROICCIC + var2
            ));
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 instanceof com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
            )
          {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            int var3 = this.size();
            if (var2.size() != var3) {
               return false;
            } else {
               for (int var4 = 0; var4 < var3; var4++) {
                  if (this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[this.RCICIIIOCHCORCCHORCRHHRROICCIC + var4]
                     != var2.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[var2.RCICIIIOCHCORCCHORCRHHRROICCIC + var4]) {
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

         for (int var2 = this.RCICIIIOCHCORCCHORCRHHRROICCIC; var2 < this.HICHHOHHHCIHCCCOCRRHOIROCRROOI; var2++) {
            var1 = 31 * var1
               + com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.hashCode(
                  this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[var2]
               );
         }

         return var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.size() * 7);
         var1.append(this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[this.RCICIIIOCHCORCCHORCRHHRROICCIC] ? "[true" : "[false");

         for (int var2 = this.RCICIIIOCHCORCCHORCRHHRROICCIC + 1; var2 < this.HICHHOHHHCIHCCCOCRRHOIROCRROOI; var2++) {
            var1.append(this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR[var2] ? ", true" : ", false");
         }

         return var1.append(']').toString();
      }

      boolean[] toBooleanArray() {
         return Arrays.copyOfRange(this.HRCCIIOIHOHCHRCRHCICCRRCRCOCOR, this.RCICIIIOCHCORCCHORCRHHRROICCIC, this.HICHHOHHHCIHCCCOCRRHOIROCRROOI);
      }
   }
}
