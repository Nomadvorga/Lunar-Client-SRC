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
import java.util.Spliterator.OfInt;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import org.checkerframework.checker.nullness.qual.Nullable;

@Immutable
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class OCHHHRRCORHOOIICIROCOCIORICCOH implements Serializable {
   private static final OCHHHRRCORHOOIICIROCOCIORICCOH HOCIIIHRCOHRIICCICOIIICIRHRHOO = new OCHHHRRCORHOOIICIROCOCIORICCOH(new int[0]);
   private final int[] RHOOORIIROHOHORCHOIIRROOIIRIHC;
   private final transient int OHORHRRCRIORRRIHCHRRRCOORHOIHO;
   private final int OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI;

   public static OCHHHRRCORHOOIICIROCOCIORICCOH IHIOCHOCCRIOOHCCOCORCROIHCOIII() {
      return HOCIIIHRCOHRIICCICOIIICIRHRHOO;
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH CHHHIIIRHICHHOOHOCOHIHRCHOCRRI(int var0) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(new int[]{var0});
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH CCIROOOHIHOICOORHICRIORICOICIO(int var0, int var1) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(new int[]{var0, var1});
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH OHORHHIOCCIRHRCORCIRCIOCHICHRO(int var0, int var1, int var2) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(new int[]{var0, var1, var2});
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH COIIHHICRRRHRRCHHOIIORHHICIOOO(int var0, int var1, int var2, int var3) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(new int[]{var0, var1, var2, var3});
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int var0, int var1, int var2, int var3, int var4) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(new int[]{var0, var1, var2, var3, var4});
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var0, int var1, int var2, int var3, int var4, int var5) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(new int[]{var0, var1, var2, var3, var4, var5});
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH ORHIICHHOORORCHROCCICIIICCRHHI(int var0, int... var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1.length <= 2147483646, "the total number of elements must fit in an int");
      int[] var2 = new int[var1.length + 1];
      var2[0] = var0;
      System.arraycopy(var1, 0, var2, 1, var1.length);
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(var2);
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH IOHOIRHOROHCIHROHHIIOROHCOHCCO(int[] var0) {
      return var0.length == 0 ? HOCIIIHRCOHRIICCICOIIICIRHRHOO : new OCHHHRRCORHOOIICIROCOCIORICCOH(Arrays.copyOf(var0, var0.length));
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH HICIOHHOROCHOCRHOHCCHHOCCIHOHO(Collection<Integer> var0) {
      return var0.isEmpty() ? HOCIIIHRCOHRIICCICOIIICIRHRHOO : new OCHHHRRCORHOOIICIROCOCIORICCOH(RORCHCRHRCIRHCHROIRCOCCICRHOIR.toArray(var0));
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH ROHCICOOOIRIROCCCORIROIOOORRCH(Iterable<Integer> var0) {
      return var0 instanceof Collection
         ? HICIOHHOROCHOCRHOHCCHHOCCIHOHO((Collection<Integer>)var0)
         : RRCRHIOHCHCOCIRRCRHCCRCHHIHCCC().OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var0).HOCOHRCOOCIICOCCRICOCRRCOCCCOR();
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH CIHOHRHCCIIHROIICOIICCHCHRHHOH(IntStream var0) {
      int[] var1 = var0.toArray();
      return var1.length == 0 ? HOCIIIHRCOHRIICCICOIIICIRHRHOO : new OCHHHRRCORHOOIICIROCOCIORICCOH(var1);
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI CRCOHCIICHOORHCHHOICCOORHHCOOO(int var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0 >= 0, "Invalid initialCapacity: %s", var0);
      return new OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0);
   }

   public static OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI RRCRHIOHCHCOCIRRCRHCCRCHHIHCCC() {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(10);
   }

   private OCHHHRRCORHOOIICIROCOCIORICCOH(int[] var1) {
      this(var1, 0, var1.length);
   }

   private OCHHHRRCORHOOIICIROCOCIORICCOH(int[] var1, int var2, int var3) {
      this.RHOOORIIROHOHORCHOIIRROOIIRIHC = var1;
      this.OHORHRRCRIORRRIHCHRRRCOORHOIHO = var2;
      this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI = var3;
   }

   public int length() {
      return this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI - this.OHORHRRCRIORRRIHCHRRRCOORHOIHO;
   }

   public boolean isEmpty() {
      return this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI == this.OHORHRRCRIORRRIHCHRRRCOORHOIHO;
   }

   public int get(int var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(var1, this.length());
      return this.RHOOORIIROHOHORCHOIIRROOIIRIHC[this.OHORHRRCRIORRRIHCHRRRCOORHOIHO + var1];
   }

   public int indexOf(int var1) {
      for (int var2 = this.OHORHRRCRIORRRIHCHRRRCOORHOIHO; var2 < this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI; var2++) {
         if (this.RHOOORIIROHOHORCHOIIRROOIIRIHC[var2] == var1) {
            return var2 - this.OHORHRRCRIORRRIHCHRRRCOORHOIHO;
         }
      }

      return -1;
   }

   public int lastIndexOf(int var1) {
      for (int var2 = this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI - 1; var2 >= this.OHORHRRCRIORRRIHCHRRRCOORHOIHO; var2--) {
         if (this.RHOOORIIROHOHORCHOIIRROOIIRIHC[var2] == var1) {
            return var2 - this.OHORHRRCRIORRRIHCHRRRCOORHOIHO;
         }
      }

      return -1;
   }

   public boolean contains(int var1) {
      return this.indexOf(var1) >= 0;
   }

   public void forEach(IntConsumer var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);

      for (int var2 = this.OHORHRRCRIORRRIHCHRRRCOORHOIHO; var2 < this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI; var2++) {
         var1.accept(this.RHOOORIIROHOHORCHOIIRROOIIRIHC[var2]);
      }
   }

   public IntStream stream() {
      return Arrays.stream(this.RHOOORIIROHOHORCHOIIRROOIIRIHC, this.OHORHRRCRIORRRIHCHRRRCOORHOIHO, this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI);
   }

   public int[] toArray() {
      return Arrays.copyOfRange(this.RHOOORIIROHOHORCHOIIRROOIIRIHC, this.OHORHRRCRIORRRIHCHRRRCOORHOIHO, this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI);
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(int var1, int var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(var1, var2, this.length());
      return var1 == var2
         ? HOCIIIHRCOHRIICCICOIIICIRHRHOO
         : new OCHHHRRCORHOOIICIROCOCIORICCOH(
            this.RHOOORIIROHOHORCHOIIRROOIIRIHC, this.OHORHRRCRIORRRIHCHRRRCOORHOIHO + var1, this.OHORHRRCRIORRRIHCHRRRCOORHOIHO + var2
         );
   }

   private OfInt spliterator() {
      return Spliterators.spliterator(this.RHOOORIIROHOHORCHOIIRROOIIRIHC, this.OHORHRRCRIORRRIHCHRRRCOORHOIHO, this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI, 1040);
   }

   public List<Integer> asList() {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH)) {
         return false;
      } else {
         OCHHHRRCORHOOIICIROCOCIORICCOH var2 = (OCHHHRRCORHOOIICIROCOCIORICCOH)var1;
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

      for (int var2 = this.OHORHRRCRIORRRIHCHRRRCOORHOIHO; var2 < this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI; var2++) {
         var1 *= 31;
         var1 += RORCHCRHRCIRHCHROIRCOCCICRHOIR.hashCode(this.RHOOORIIROHOHORCHOIIRROOIIRIHC[var2]);
      }

      return var1;
   }

   @Override
   public String toString() {
      if (this.isEmpty()) {
         return "[]";
      } else {
         StringBuilder var1 = new StringBuilder(this.length() * 5);
         var1.append('[').append(this.RHOOORIIROHOHORCHOIIRROOIIRIHC[this.OHORHRRCRIORRRIHCHRRRCOORHOIHO]);

         for (int var2 = this.OHORHRRCRIORRRIHCHRRRCOORHOIHO + 1; var2 < this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI; var2++) {
            var1.append(", ").append(this.RHOOORIIROHOHORCHOIIRROOIIRIHC[var2]);
         }

         var1.append(']');
         return var1.toString();
      }
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH IIRRCCHCOIHCCRIRCCROCRICCRHOIO() {
      return this.isPartialView() ? new OCHHHRRCORHOOIICIROCOCIORICCOH(this.toArray()) : this;
   }

   private boolean isPartialView() {
      return this.OHORHRRCRIORRRIHCHRRRCOORHOIHO > 0 || this.OHHHCCOOHHCIOIOOIOOHOHOIOHOCHI < this.RHOOORIIROHOHORCHOIIRROOIIRIHC.length;
   }

   Object writeReplace() {
      return this.IIRRCCHCOIHCCRIRCCROCRICCRHOIO();
   }

   Object readResolve() {
      return this.isEmpty() ? HOCIIIHRCOHRIICCICOIIICIRHRHOO : this;
   }

   @CanIgnoreReturnValue
   public static final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private int[] array;
      private int count = 0;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1) {
         this.array = new int[var1];
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI IRICCRCHRCIROHCIOCICRCCIRRRRCI(int var1) {
         this.ensureRoomFor(1);
         this.array[this.count] = var1;
         this.count++;
         return this;
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI CIRIOCHRORICRCHOICCHCOICRCHIIR(int[] var1) {
         this.ensureRoomFor(var1.length);
         System.arraycopy(var1, 0, this.array, this.count, var1.length);
         this.count += var1.length;
         return this;
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI OIOHOIHIOIHOOIRCICHCHROCIHIHCR(Iterable<Integer> var1) {
         if (var1 instanceof Collection) {
            return this.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH((Collection<Integer>)var1);
         } else {
            for (Integer var3 : var1) {
               this.IRICCRCHRCIROHCIOCICRCCIRRRRCI(var3);
            }

            return this;
         }
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(Collection<Integer> var1) {
         this.ensureRoomFor(var1.size());

         for (Integer var3 : var1) {
            this.array[this.count++] = var3;
         }

         return this;
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI CCCRIROROCORHRRIIOCIOHRCROIOHH(IntStream var1) {
         OfInt var2 = var1.spliterator();
         long var3 = var2.getExactSizeIfKnown();
         if (var3 > 0L) {
            this.ensureRoomFor(RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(var3));
         }

         var2.forEachRemaining(this::IRICCRCHRCIROHCIOCICRCCIRRRRCI);
         return this;
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI CIHOHRHCCIIHROIICOIICCHCHRHHOH(OCHHHRRCORHOOIICIROCOCIORICCOH var1) {
         this.ensureRoomFor(var1.length());
         System.arraycopy(var1.RHOOORIIROHOHORCHOIIRROOIIRIHC, var1.OHORHRRCRIORRRIHCHRRRCOORHOIHO, this.array, this.count, var1.length());
         this.count = this.count + var1.length();
         return this;
      }

      private void ensureRoomFor(int var1) {
         int var2 = this.count + var1;
         if (var2 > this.array.length) {
            int[] var3 = new int[expandedCapacity(this.array.length, var2)];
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
      public OCHHHRRCORHOOIICIROCOCIORICCOH HOCOHRCOOCIICOCCRICOCRRCOCCCOR() {
         return this.count == 0 ? OCHHHRRCORHOOIICIROCOCIORICCOH.HOCIIIHRCOHRIICCICOIIICIRHRHOO : new OCHHHRRCORHOOIICIROCOCIORICCOH(this.array, 0, this.count);
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractList<Integer> implements Serializable, RandomAccess {
      private final OCHHHRRCORHOOIICIROCOCIORICCOH OHOHIIROROOOIOHRIRHIRCIOOHHORH;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var1) {
         this.OHOHIIROROOOIOHRIRHIRCIOOHHORH = var1;
      }

      @Override
      public int size() {
         return this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.length();
      }

      public Integer get(int var1) {
         return this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.get(var1);
      }

      @Override
      public boolean contains(Object var1) {
         return this.indexOf(var1) >= 0;
      }

      @Override
      public int indexOf(Object var1) {
         return var1 instanceof Integer ? this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.indexOf((Integer)var1) : -1;
      }

      @Override
      public int lastIndexOf(Object var1) {
         return var1 instanceof Integer ? this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.lastIndexOf((Integer)var1) : -1;
      }

      @Override
      public List<Integer> subList(int var1, int var2) {
         return this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(var1, var2).asList();
      }

      @Override
      public Spliterator<Integer> spliterator() {
         return this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.spliterator();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.equals(var6.OHOHIIROROOOIOHRIRHIRCIOOHHORH);
         } else if (!(var1 instanceof List)) {
            return false;
         } else {
            List var2 = (List)var1;
            if (this.size() != var2.size()) {
               return false;
            } else {
               int var3 = this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.OHORHRRCRIORRRIHCHRRRCOORHOIHO;

               for (Object var5 : var2) {
                  if (!(var5 instanceof Integer) || this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.RHOOORIIROHOHORCHOIIRROOIIRIHC[var3++] != (Integer)var5) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

      @Override
      public int hashCode() {
         return this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.hashCode();
      }

      @Override
      public String toString() {
         return this.OHOHIIROROOOIOHRIRHIRCIOOHHORH.toString();
      }
   }
}
