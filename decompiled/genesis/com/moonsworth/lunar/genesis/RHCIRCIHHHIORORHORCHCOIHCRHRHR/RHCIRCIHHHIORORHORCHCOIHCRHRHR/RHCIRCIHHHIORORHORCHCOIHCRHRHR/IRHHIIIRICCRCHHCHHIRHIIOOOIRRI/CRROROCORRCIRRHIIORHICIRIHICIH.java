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
import java.util.Spliterator.OfLong;
import java.util.function.LongConsumer;
import java.util.stream.LongStream;
import org.checkerframework.checker.nullness.qual.Nullable;

@Immutable
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class CRROROCORRCIRRHIIORHICIRIHICIH implements Serializable {
   private static final CRROROCORRCIRRHIIORHICIRIHICIH ORHORRCCORHOHICICICRRHRHRCCRIC = new CRROROCORRCIRRHIIORHICIRIHICIH(new long[0]);
   private final long[] OHRICHCICRIIOICCOOIICRHIHRRCRI;
   private final transient int HHHRORICCRIIOCRHOOIIHRIRIHCCCH;
   private final int RHOHICRCRCCHOHROIHHRRIRORIICCH;

   public static CRROROCORRCIRRHIIORHICIRIHICIH CIIOCIRCIRCRICHOCRRRHHCRIIHHRR() {
      return ORHORRCCORHOHICICICRRHRHRCCRIC;
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH IHCOCCRRCHOOICIIHICHOICHOCIIHI(long var0) {
      return new CRROROCORRCIRRHIIORHICIRIHICIH(new long[]{var0});
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(long var0, long var2) {
      return new CRROROCORRCIRRHIIORHICIRIHICIH(new long[]{var0, var2});
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH CIHOHRHCCIIHROIICOIICCHCHRHHOH(long var0, long var2, long var4) {
      return new CRROROCORRCIRRHIIORHICIRIHICIH(new long[]{var0, var2, var4});
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var0, long var2, long var4, long var6) {
      return new CRROROCORRCIRRHIIORHICIRIHICIH(new long[]{var0, var2, var4, var6});
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var0, long var2, long var4, long var6, long var8) {
      return new CRROROCORRCIRRHIIORHICIRIHICIH(new long[]{var0, var2, var4, var6, var8});
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var0, long var2, long var4, long var6, long var8, long var10) {
      return new CRROROCORRCIRRHIIORHICIRIHICIH(new long[]{var0, var2, var4, var6, var8, var10});
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var0, long... var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2.length <= 2147483646, "the total number of elements must fit in an int");
      long[] var3 = new long[var2.length + 1];
      var3[0] = var0;
      System.arraycopy(var2, 0, var3, 1, var2.length);
      return new CRROROCORRCIRRHIIORHICIRIHICIH(var3);
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH CCCRIROROCORHRRIIOCIOHRCROIOHH(long[] var0) {
      return var0.length == 0 ? ORHORRCCORHOHICICICRRHRHRCCRIC : new CRROROCORRCIRRHIIORHICIRIHICIH(Arrays.copyOf(var0, var0.length));
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH HIRHRIOROIICIHRHHHOOHOIOICCCOI(Collection<Long> var0) {
      return var0.isEmpty() ? ORHORRCCORHOHICICICRRHRHRCCRIC : new CRROROCORRCIRRHIIORHICIRIHICIH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.toArray(var0));
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH IHORCHICRROCRHOIHCOIRHCIHIHCII(Iterable<Long> var0) {
      return var0 instanceof Collection
         ? HIRHRIOROIICIHRHHHOOHOIOICCCOI((Collection<Long>)var0)
         : ICOHCHHRIOHCCICHHCRRCHRHCCCHOR().OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(var0).ROCRROCCHICRIRCCIOHHICOCIIIIOO();
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH CIHOHRHCCIIHROIICOIICCHCHRHHOH(LongStream var0) {
      long[] var1 = var0.toArray();
      return var1.length == 0 ? ORHORRCCORHOHICICICRRHRHRCCRIC : new CRROROCORRCIRRHIIORHICIRIHICIH(var1);
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI OHROICOOHRIRRCCRRRIOIHIHHCOCRH(int var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0 >= 0, "Invalid initialCapacity: %s", var0);
      return new CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0);
   }

   public static CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI ICOHCHHRIOHCCICHHCRRCHRHCCCHOR() {
      return new CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(10);
   }

   private CRROROCORRCIRRHIIORHICIRIHICIH(long[] var1) {
      this(var1, 0, var1.length);
   }

   private CRROROCORRCIRRHIIORHICIRIHICIH(long[] var1, int var2, int var3) {
      this.OHRICHCICRIIOICCOOIICRHIHRRCRI = var1;
      this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH = var2;
      this.RHOHICRCRCCHOHROIHHRRIRORIICCH = var3;
   }

   public int length() {
      return this.RHOHICRCRCCHOHROIHHRRIRORIICCH - this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH;
   }

   public boolean isEmpty() {
      return this.RHOHICRCRCCHOHROIHHRRIRORIICCH == this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH;
   }

   public long get(int var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.length());
      return this.OHRICHCICRIIOICCOOIICRHIHRRCRI[this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH + var1];
   }

   public int indexOf(long var1) {
      for (int var3 = this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH; var3 < this.RHOHICRCRCCHOHROIHHRRIRORIICCH; var3++) {
         if (this.OHRICHCICRIIOICCOOIICRHIHRRCRI[var3] == var1) {
            return var3 - this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH;
         }
      }

      return -1;
   }

   public int lastIndexOf(long var1) {
      for (int var3 = this.RHOHICRCRCCHOHROIHHRRIRORIICCH - 1; var3 >= this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH; var3--) {
         if (this.OHRICHCICRIIOICCOOIICRHIHRRCRI[var3] == var1) {
            return var3 - this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH;
         }
      }

      return -1;
   }

   public boolean contains(long var1) {
      return this.indexOf(var1) >= 0;
   }

   public void forEach(LongConsumer var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);

      for (int var2 = this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH; var2 < this.RHOHICRCRCCHOHROIHHRRIRORIICCH; var2++) {
         var1.accept(this.OHRICHCICRIIOICCOOIICRHIHRRCRI[var2]);
      }
   }

   public LongStream stream() {
      return Arrays.stream(this.OHRICHCICRIIOICCOOIICRHIHRRCRI, this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH, this.RHOHICRCRCCHOHROIHHRRIRORIICCH);
   }

   public long[] toArray() {
      return Arrays.copyOfRange(this.OHRICHCICRIIOICCOOIICRHIHRRCRI, this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH, this.RHOHICRCRCCHOHROIHHRRIRORIICCH);
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH OCRHIORICCRCHRIRHRRHCRCIRRHOCI(int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, this.length());
      return var1 == var2
         ? ORHORRCCORHOHICICICRRHRHRCCRIC
         : new CRROROCORRCIRRHIIORHICIRIHICIH(
            this.OHRICHCICRIIOICCOOIICRHIHRRCRI, this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH + var1, this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH + var2
         );
   }

   private OfLong spliterator() {
      return Spliterators.spliterator(this.OHRICHCICRIIOICCOOIICRHIHRRCRI, this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH, this.RHOHICRCRCCHOHROIHHRRIRORIICCH, 1040);
   }

   public List<Long> asList() {
      return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof CRROROCORRCIRRHIIORHICIRIHICIH)) {
         return false;
      } else {
         CRROROCORRCIRRHIIORHICIRIHICIH var2 = (CRROROCORRCIRRHIIORHICIRIHICIH)var1;
         if (this.length() != var2.length()) {
            return false;
         } else {
            for (int var3 = 0; var3 < this.length(); var3++) {
               if (this.get(var3) != var2.get(var3)) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   @Override
   public int hashCode() {
      int var1 = 1;

      for (int var2 = this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH; var2 < this.RHOHICRCRCCHOHROIHHRRIRORIICCH; var2++) {
         var1 *= 31;
         var1 += IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.hashCode(this.OHRICHCICRIIOICCOOIICRHIHRRCRI[var2]);
      }

      return var1;
   }

   @Override
   public String toString() {
      if (this.isEmpty()) {
         return "[]";
      } else {
         StringBuilder var1 = new StringBuilder(this.length() * 5);
         var1.append('[').append(this.OHRICHCICRIIOICCOOIICRHIHRRCRI[this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH]);

         for (int var2 = this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH + 1; var2 < this.RHOHICRCRCCHOHROIHHRRIRORIICCH; var2++) {
            var1.append(", ").append(this.OHRICHCICRIIOICCOOIICRHIHRRCRI[var2]);
         }

         var1.append(']');
         return var1.toString();
      }
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH OIHICCROORRRRRCICRCCORCHIIHHCO() {
      return this.isPartialView() ? new CRROROCORRCIRRHIIORHICIRIHICIH(this.toArray()) : this;
   }

   private boolean isPartialView() {
      return this.HHHRORICCRIIOCRHOOIIHRIRIHCCCH > 0 || this.RHOHICRCRCCHOHROIHHRRIRORIICCH < this.OHRICHCICRIIOICCOOIICRHIHRRCRI.length;
   }

   Object writeReplace() {
      return this.OIHICCROORRRRRCICRCCORCHIIHHCO();
   }

   Object readResolve() {
      return this.isEmpty() ? ORHORRCCORHOHICICICRRHRHRCCRIC : this;
   }

   @CanIgnoreReturnValue
   public static final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private long[] array;
      private int count = 0;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1) {
         this.array = new long[var1];
      }

      public CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI OCOROROCOCHORIRCCHROICOORIRCRI(long var1) {
         this.ensureRoomFor(1);
         this.array[this.count] = var1;
         this.count++;
         return this;
      }

      public CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI RCOORCCHCORROOCRICIICHHOIOROOI(long[] var1) {
         this.ensureRoomFor(var1.length);
         System.arraycopy(var1, 0, this.array, this.count, var1.length);
         this.count += var1.length;
         return this;
      }

      public CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(Iterable<Long> var1) {
         if (var1 instanceof Collection) {
            return this.OORCIIICCRCICIIOORRCHCROCRHCII((Collection<Long>)var1);
         } else {
            for (Long var3 : var1) {
               this.OCOROROCOCHORIRCCHROICOORIRCRI(var3);
            }

            return this;
         }
      }

      public CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI OORCIIICCRCICIIOORRCHCROCRHCII(Collection<Long> var1) {
         this.ensureRoomFor(var1.size());

         for (Long var3 : var1) {
            this.array[this.count++] = var3;
         }

         return this;
      }

      public CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI CCCRIROROCORHRRIIOCIOHRCROIOHH(LongStream var1) {
         OfLong var2 = var1.spliterator();
         long var3 = var2.getExactSizeIfKnown();
         if (var3 > 0L) {
            this.ensureRoomFor(RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(var3));
         }

         var2.forEachRemaining(this::OCOROROCOCHORIRCCHROICOORIRCRI);
         return this;
      }

      public CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI CIHOHRHCCIIHROIICOIICCHCHRHHOH(CRROROCORRCIRRHIIORHICIRIHICIH var1) {
         this.ensureRoomFor(var1.length());
         System.arraycopy(var1.OHRICHCICRIIOICCOOIICRHIHRRCRI, var1.HHHRORICCRIIOCRHOOIIHRIRIHCCCH, this.array, this.count, var1.length());
         this.count = this.count + var1.length();
         return this;
      }

      private void ensureRoomFor(int var1) {
         int var2 = this.count + var1;
         if (var2 > this.array.length) {
            long[] var3 = new long[expandedCapacity(this.array.length, var2)];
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
      public CRROROCORRCIRRHIIORHICIRIHICIH ROCRROCCHICRIRCCIOHHICOCIIIIOO() {
         return this.count == 0 ? CRROROCORRCIRRHIIORHICIRIHICIH.ORHORRCCORHOHICICICRRHRHRCCRIC : new CRROROCORRCIRRHIIORHICIRIHICIH(this.array, 0, this.count);
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractList<Long> implements Serializable, RandomAccess {
      private final CRROROCORRCIRRHIIORHICIRIHICIH CHICCHCHOICOHIHOHCCOHRCHHHOICR;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRROROCORRCIRRHIIORHICIRIHICIH var1) {
         this.CHICCHCHOICOHIHOHCCOHRCHHHOICR = var1;
      }

      @Override
      public int size() {
         return this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.length();
      }

      public Long get(int var1) {
         return this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.get(var1);
      }

      @Override
      public boolean contains(Object var1) {
         return this.indexOf(var1) >= 0;
      }

      @Override
      public int indexOf(Object var1) {
         return var1 instanceof Long ? this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.indexOf((Long)var1) : -1;
      }

      @Override
      public int lastIndexOf(Object var1) {
         return var1 instanceof Long ? this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.lastIndexOf((Long)var1) : -1;
      }

      @Override
      public List<Long> subList(int var1, int var2) {
         return this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.OCRHIORICCRCHRIRHRRHCRCIRRHOCI(var1, var2).asList();
      }

      @Override
      public Spliterator<Long> spliterator() {
         return this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.spliterator();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.equals(var6.CHICCHCHOICOHIHOHCCOHRCHHHOICR);
         } else if (!(var1 instanceof List)) {
            return false;
         } else {
            List var2 = (List)var1;
            if (this.size() != var2.size()) {
               return false;
            } else {
               int var3 = this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.HHHRORICCRIIOCRHOOIIHRIRIHCCCH;

               for (Object var5 : var2) {
                  if (!(var5 instanceof Long) || this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.OHRICHCICRIIOICCOOIICRHIHRRCRI[var3++] != (Long)var5) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

      @Override
      public int hashCode() {
         return this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.hashCode();
      }

      @Override
      public String toString() {
         return this.CHICCHCHOICOHIHOHCCOHRCHHHOICR.toString();
      }
   }
}
