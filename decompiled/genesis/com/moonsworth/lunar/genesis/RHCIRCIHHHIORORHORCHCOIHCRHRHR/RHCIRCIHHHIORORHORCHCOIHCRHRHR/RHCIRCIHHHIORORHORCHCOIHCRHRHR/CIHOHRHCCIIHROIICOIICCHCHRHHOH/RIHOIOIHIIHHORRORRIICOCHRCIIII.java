package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.stream.Collector;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
public abstract class RIHOIOIHIIHHORRORRIICOCHRCIIII<E> extends OCIOOCROCHIRCORROHHROCCIIOHOOI<E> implements Set<E> {
   static final int CHHCOIHHIOHRRIOHRHIOCHOHCHIOCH = 1297;
   @LazyInit
   @RetainedWith
   @Nullable
   private transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OHRIIHHORHHCOCHRHRRCRIIRRIHOHC;
   static final int RHCOOHHOCHCICOICICRHCCRHHIIRRI = 1073741824;
   private static final double RCRRIOCCOOCRROHHOHOROHHIRCHRHH = 0.7;
   private static final int ICOIHROORHOOHHCORIOCHOHIHCIRRC = 751619276;
   static final double RHRCHHRRHCRRIRHHIROOHOORHROCOR = 0.001;
   static final int CIRHCCHOHOCCCRICRCCRCOHHRCHCHR = 13;

   public static <E> Collector<E, ?, RIHOIOIHIIHHORRORRIICOCHRCIIII<E>> toImmutableSet() {
      return RROHRHCCHOHRRRCIOHHIICIRHRICCC.toImmutableSet();
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> ORRIIHHIIHRHOORHCHROORORICRRRI() {
      return (RIHOIOIHIIHHORRORRIICOCHRCIIII<E>)OCOROROCOCHORIRCCHROICOORIRCRI.CRCCHROOHIRHOCCIOIRRIRCIOIIRHI;
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> HOORCHHCRHIOHIRRIOORICOCCHIORC(E var0) {
      return new ORCCRCHOOIOCCORIRHICIIOCHIHHHO<>((E)var0);
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> CIICOCHROOOORCCICIOIOHIOCCROHR(E var0, E var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(2, 2, var0, var1);
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(E var0, E var1, E var2) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(3, 3, var0, var1, var2);
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(E var0, E var1, E var2, E var3) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(4, 4, var0, var1, var2, var3);
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> ORHIICHHOORORCHROCCICIIICCRHHI(E var0, E var1, E var2, E var3, E var4) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(5, 5, var0, var1, var2, var3, var4);
   }

   @SafeVarargs
   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(E var0, E var1, E var2, E var3, E var4, E var5, E... var6) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var6.length <= 2147483641, "the total number of elements must fit in an int"
      );
      byte var7 = 6;
      Object[] var8 = new Object[6 + var6.length];
      var8[0] = var0;
      var8[1] = var1;
      var8[2] = var2;
      var8[3] = var3;
      var8[4] = var4;
      var8[5] = var5;
      System.arraycopy(var6, 0, var8, 6, var6.length);
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8.length, var8.length, var8);
   }

   private static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var0, Object... var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0,
         Math.max(
            4,
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.sqrt(
               var0, RoundingMode.CEILING
            )
         ),
         var1
      );
   }

   private static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var0, int var1, Object... var2) {
      switch (var0) {
         case 0:
            return ORRIIHHIIHRHOORHCHROORORICRRRI();
         case 1:
            Object var3 = var2[0];
            return HOORCHHCRHIOHIRRIOORICOCCHIORC((E)var3);
         default:
            Object var4 = new RIHOIOIHIIHHORRORRIICOCHRCIIII.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);

            for (int var5 = 0; var5 < var0; var5++) {
               Object var6 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var2[var5]
               );
               var4 = ((RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<Object>)var4).ROOCIRHOHIOCIHIHHHORIIHOCIOROH(var6);
            }

            return ((RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI)var4).ICIOORRCOHOHICHHIIRHIOOCOCHRCO().CORHICORIHHCOIHCIIIHCCICHHCIRC();
      }
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> IICORCHRCRCHRIRHCRRORIIRORCHCC(Collection<? extends E> var0) {
      if (var0 instanceof RIHOIOIHIIHHORRORRIICOCHRCIIII && !(var0 instanceof SortedSet)) {
         RIHOIOIHIIHHORRORRIICOCHRCIIII var1 = (RIHOIOIHIIHHORRORRIICOCHRCIIII)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      } else if (var0 instanceof EnumSet) {
         return OROIHROHIRIOOOCCICOOOICHRCOCHI((EnumSet)var0);
      }

      Object[] var2 = var0.toArray();
      return var0 instanceof Set ? RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.length, var2.length, var2) : RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.length, var2);
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> COIIHHICRRRHRRCHHOIIORHHICIOOO(Iterable<? extends E> var0) {
      return var0 instanceof Collection ? IICORCHRCRCHRIRHCRRORIIRORCHCC((Collection<? extends E>)var0) : OCHHHRRCORHOOIICIROCOCIORICCOH(var0.iterator());
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> OCHHHRRCORHOOIICIROCOCIORICCOH(Iterator<? extends E> var0) {
      if (!var0.hasNext()) {
         return ORRIIHHIIHRHOORHCHROORORICRRRI();
      } else {
         Object var1 = var0.next();
         return !var0.hasNext()
            ? HOORCHHCRHIOHIRRIOORICOCCHIORC((E)var1)
            : new RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>()
               .COCCCOIRCHCRIOIHRCOCCCHIIIRRIC((E)var1)
               .CRROROCORRCIRRHIIORHICIRIHICIH(var0)
               .CORHICORIHHCOIHCIIIHCCICHHCIRC();
      }
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> HORHHICRICRIRORRRICCCOOHOHHIHI(E[] var0) {
      switch (var0.length) {
         case 0:
            return ORRIIHHIIHRHOORHCHROORORICRRRI();
         case 1:
            return HOORCHHCRHIOHIRRIOORICOCCHIORC((E)var0[0]);
         default:
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.length, (Object[])var0.clone());
      }
   }

   private static RIHOIOIHIIHHORRORRIICOCHRCIIII OROIHROHIRIOOOCCICOOOICHRCOCHI(EnumSet var0) {
      return OOROCIROCCRCIRIRCIRCOHRIORHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumSet.copyOf(var0));
   }

   RIHOIOIHIIHHORRORRIICOCHRCIIII() {
   }

   boolean isHashCodeFast() {
      return false;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else {
         return var1 instanceof RIHOIOIHIIHHORRORRIICOCHRCIIII
               && this.isHashCodeFast()
               && ((RIHOIOIHIIHHORRORRIICOCHRCIIII)var1).isHashCodeFast()
               && this.hashCode() != var1.hashCode()
            ? false
            : CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.equalsImpl(this, var1);
      }
   }

   @Override
   public int hashCode() {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.hashCodeImpl(this);
   }

   @Override
   public abstract HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH();

   @Override
   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> OIHHHCRIOOIRRCHCOCOORRIROIIRIC() {
      CIIRCOCIRRROCRCICORRRIOCRRIRRC var1 = this.OHRIIHHORHHCOCHRHRRCRIIRRIHOHC;
      return var1 == null ? (this.OHRIIHHORHHCOCHRHRRCRIIRRIHOHC = this.IHOOOOOICOROHRRRRRIRRORIHCROOI()) : var1;
   }

   CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
      return new IIHRIRRICRCIHHCRCIIROIROROCHOI<>(this, this.toArray());
   }

   @Override
   Object writeReplace() {
      return new RIHOIOIHIIHHORRORRIICOCHRCIIII.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.toArray());
   }

   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CCRIHRIRCHORROHCHIIRIRRIOCRHOH() {
      return new RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> IRICRROORIIHRIRHOOOHCHRHICOIIC(int var0) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var0, "expectedSize");
      return new RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0);
   }

   static Object[] rebuildHashTable(int var0, Object[] var1, int var2) {
      Object[] var3 = new Object[var0];
      int var4 = var3.length - 1;

      for (int var5 = 0; var5 < var2; var5++) {
         Object var6 = var1[var5];
         int var7 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smear(var6.hashCode());
         int var8 = var7;

         while (true) {
            int var9 = var8 & var4;
            if (var3[var9] == null) {
               var3[var9] = var6;
               break;
            }

            var8++;
         }
      }

      return var3;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static int chooseTableSize(int var0) {
      var0 = Math.max(var0, 2);
      if (var0 >= 751619276) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var0 < 1073741824, "collection too large"
         );
         return 1073741824;
      } else {
         int var1 = Integer.highestOneBit(var0 - 1) << 1;

         while ((double)var1 * 0.7 < (double)var0) {
            var1 <<= 1;
         }

         return var1;
      }
   }

   static boolean hashFloodingDetected(Object[] var0) {
      int var1 = maxRunBeforeFallback(var0.length);
      int var2 = 0;

      while (var2 < var0.length && var0[var2] != null) {
         if (++var2 > var1) {
            return true;
         }
      }

      int var3;
      for (var3 = var0.length - 1; var3 > var2 && var0[var3] != null; var3--) {
         if (var2 + (var0.length - 1 - var3) > var1) {
            return true;
         }
      }

      int var4 = var1 / 2;

      label40:
      for (int var5 = var2 + 1; var5 + var4 <= var3; var5 += var4) {
         for (int var6 = 0; var6 < var4; var6++) {
            if (var0[var5 + var6] == null) {
               continue label40;
            }
         }

         return true;
      }

      return false;
   }

   private static int maxRunBeforeFallback(int var0) {
      return 13
         * com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.log2(
            var0, RoundingMode.UNNECESSARY
         );
   }

   private static class CCCRIROROCORHRRIIOCIOHRCROIOHH implements Serializable {
      final Object[] HHHCRRHHORICIHHHIIHRRICROORRIR;
      private static final long RRCOOHORIIHOOOHHICOROICOCRRRIO = 0L;

      CCCRIROROCORHRRIIOCIOHRCROIOHH(Object[] var1) {
         this.HHHCRRHHORICIHHHIIHRRICROORRIR = var1;
      }

      Object readResolve() {
         return RIHOIOIHIIHHORRORRIICOCHRCIIII.HORHHICRICRIRORRRICCCOOHOHHIHI(this.HHHCRRHHORICIHHHIIHRRICROORRIR);
      }
   }

   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<E> extends RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> {
      private Object[] hashTable;
      private int maxRunBeforeFallback;
      private int expandTableThreshold;
      private int hashCode;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var1) {
         super(var1);
         int var2 = RIHOIOIHIIHHORRORRIICOCHRCIIII.chooseTableSize(var1);
         this.hashTable = new Object[var2];
         this.maxRunBeforeFallback = RIHOIOIHIIHHORRORRIICOCHRCIIII.maxRunBeforeFallback(var2);
         this.expandTableThreshold = (int)(0.7 * (double)var2);
      }

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(RIHOIOIHIIHHORRORRIICOCHRCIIII.CIHOHRHCCIIHROIICOIICCHCHRHHOH<E> var1) {
         super(var1);
         this.hashTable = Arrays.copyOf(var1.hashTable, var1.hashTable.length);
         this.maxRunBeforeFallback = var1.maxRunBeforeFallback;
         this.expandTableThreshold = var1.expandTableThreshold;
         this.hashCode = var1.hashCode;
      }

      void ensureTableCapacity(int var1) {
         if (var1 > this.expandTableThreshold && this.hashTable.length < 1073741824) {
            int var2 = this.hashTable.length * 2;
            this.hashTable = RIHOIOIHIIHHORRORRIICOCHRCIIII.rebuildHashTable(var2, this.dedupedElements, this.distinct);
            this.maxRunBeforeFallback = RIHOIOIHIIHHORRORRIICOCHRCIIII.maxRunBeforeFallback(var2);
            this.expandTableThreshold = (int)(0.7 * (double)var2);
         }
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> ROOCIRHOHIOCIHIHHHORIIHOCIOROH(E var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         int var2 = var1.hashCode();
         int var3 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smear(var2);
         int var4 = this.hashTable.length - 1;

         for (int var5 = var3; var5 - var3 < this.maxRunBeforeFallback; var5++) {
            int var6 = var5 & var4;
            Object var7 = this.hashTable[var6];
            if (var7 == null) {
               this.HCHOHHHIOCHHRCRCHIROIHIIHICRRH((E)var1);
               this.hashTable[var6] = var1;
               this.hashCode += var2;
               this.ensureTableCapacity(this.distinct);
               return this;
            }

            if (var7.equals(var1)) {
               return this;
            }
         }

         return new RIHOIOIHIIHHORRORRIICOCHRCIIII.ORHIICHHOORORCHROCCICIIICCRHHI<>(this).ROOCIRHOHIOCIHIHHHORIIHOCIOROH((E)var1);
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> RHOCRHORCRHRRIOHIOCCHRRIHHCIRO() {
         return new RIHOIOIHIIHHORRORRIICOCHRCIIII.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(this);
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> ICIOORRCOHOHICHHIIRHIOOCOCHRCO() {
         int var1 = RIHOIOIHIIHHORRORRIICOCHRCIIII.chooseTableSize(this.distinct);
         if (var1 * 2 < this.hashTable.length) {
            this.hashTable = RIHOIOIHIIHHORRORRIICOCHRCIIII.rebuildHashTable(var1, this.dedupedElements, this.distinct);
            this.maxRunBeforeFallback = RIHOIOIHIIHHORRORRIICOCHRCIIII.maxRunBeforeFallback(var1);
            this.expandTableThreshold = (int)(0.7 * (double)var1);
         }

         return (RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E>)(RIHOIOIHIIHHORRORRIICOCHRCIIII.hashFloodingDetected(this.hashTable)
            ? new RIHOIOIHIIHHORRORRIICOCHRCIIII.ORHIICHHOORORCHROCCICIIICCRHHI<>(this)
            : this);
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII<E> CORHICORIHHCOIHCIIIHCCICHHCIRC() {
         switch (this.distinct) {
            case 0:
               return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
            case 1:
               return RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC(this.dedupedElements[0]);
            default:
               Object[] var1 = (Object[])(this.distinct == this.dedupedElements.length
                  ? this.dedupedElements
                  : Arrays.copyOf(this.dedupedElements, this.distinct));
               return new OCOROROCOCHORIRCCHROICOORIRCRI<>(var1, this.hashCode, this.hashTable, this.hashTable.length - 1);
         }
      }
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI<E> extends RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> {
      private final Set<Object> OOOHIRIIOOOHROOIIIHHROCICHHHRH = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.newHashSetWithExpectedSize(this.distinct);

      ORHIICHHOORORCHROCCICIIICCRHHI(RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> var1) {
         super(var1);

         for (int var2 = 0; var2 < this.distinct; var2++) {
            this.OOOHIRIIOOOHROOIIIHHROCICHHHRH.add(this.dedupedElements[var2]);
         }
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> ROOCIRHOHIOCIHIHHHORIIHOCIOROH(E var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (this.OOOHIRIIOOOHROOIIIHHROCICHHHRH.add(var1)) {
            this.HCHOHHHIOCHHRCRCHIROIHIIHICRRH((E)var1);
         }

         return this;
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> RHOCRHORCRHRRIOHIOCCHRRIHHCIRO() {
         return new RIHOIOIHIIHHORRORRIICOCHRCIIII.ORHIICHHOORORCHROCCICIIICCRHHI<>(this);
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII<E> CORHICORIHHCOIHCIIIHCCICHHCIRC() {
         switch (this.distinct) {
            case 0:
               return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
            case 1:
               return RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC(this.dedupedElements[0]);
            default:
               return new RRHROOCROHIROIORRIROHOORHRIROI<>(
                  this.OOOHIRIIOOOHROOIIIHHROCICHHHRH, CIIRCOCIRRROCRCICORRRIOCRRIRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.dedupedElements, this.distinct)
               );
         }
      }
   }

   abstract static class OROIHROHIRIOOOCCICOOOICHRCOCHI<E> extends RIHOIOIHIIHHORRORRIICOCHRCIIII<E> {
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

      @Override
      int copyIntoArray(Object[] var1, int var2) {
         return this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().copyIntoArray(var1, var2);
      }

      @Override
      CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
         return new CIICORCRRHCIRHHCCRRHHHCOCIOOHC<E>() {
            @Override
            public E get(int var1) {
               return (E)OROIHROHIRIOOOCCICOOOICHRCOCHI.this.get(var1);
            }

            RIHOIOIHIIHHORRORRIICOCHRCIIII.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> ICRCRRHRIIICROIIRRHICCCRHCICCO() {
               return OROIHROHIRIOOOCCICOOOICHRCOCHI.this;
            }
         };
      }
   }

   private abstract static class RCOORCCHCORROOCRICIICHHOIOROOI<E> {
      E[] dedupedElements;
      int distinct;

      RCOORCCHCORROOCRICIICHHOIOROOI(int var1) {
         this.dedupedElements = (E[])(new Object[var1]);
         this.distinct = 0;
      }

      RCOORCCHCORROOCRICIICHHOIOROOI(RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> var1) {
         this.dedupedElements = Arrays.copyOf(var1.dedupedElements, var1.dedupedElements.length);
         this.distinct = var1.distinct;
      }

      private void ensureCapacity(int var1) {
         if (var1 > this.dedupedElements.length) {
            int var2 = OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.expandedCapacity(this.dedupedElements.length, var1);
            this.dedupedElements = Arrays.copyOf(this.dedupedElements, var2);
         }
      }

      final void HCHOHHHIOCHHRCRCHIROIHIIHICRRH(E var1) {
         this.ensureCapacity(this.distinct + 1);
         this.dedupedElements[this.distinct++] = (E)var1;
      }

      abstract RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> ROOCIRHOHIOCIHIHHHORIIHOCIOROH(E var1);

      final RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> var1
      ) {
         RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI var2 = this;

         for (int var3 = 0; var3 < var1.distinct; var3++) {
            var2 = var2.ROOCIRHOHIOCIHIHHHORIIHOCIOROH(var1.dedupedElements[var3]);
         }

         return var2;
      }

      abstract RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> RHOCRHORCRHRRIOHIOCCHRRIHHCIRO();

      RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> ICIOORRCOHOHICHHIIRHIOOCOCHRCO() {
         return this;
      }

      abstract RIHOIOIHIIHHORRORRIICOCHRCIIII<E> CORHICORIHHCOIHCIIIHCCICHHCIRC();
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> extends OCIOOCROCHIRCORROHHROCCIIOHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> {
      private RIHOIOIHIIHHORRORRIICOCHRCIIII.RCOORCCHCORROOCRICIICHHOIOROOI<E> HHHRICRCHCCOIOOHRRCCHCCRIROCOO;
      boolean forceCopy;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         this(4);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1) {
         this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO = new RIHOIOIHIIHHORRORRIICOCHRCIIII.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var1);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean var1) {
         this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO = null;
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
      void forceJdk() {
         this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO = new RIHOIOIHIIHHORRORRIICOCHRCIIII.ORHIICHHOORORCHROCCICIIICCRHHI<>(this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO);
      }

      final void COOCIHRHHICOCRHROROIOORICCHOCH() {
         if (this.forceCopy) {
            this.copy();
            this.forceCopy = false;
         }
      }

      void copy() {
         this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO = this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO.RHOCRHORCRHRRIOHIOCCHRRIHHCIRO();
      }

      @CanIgnoreReturnValue
      public RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> COCCCOIRCHCRIOIHRCOCCCHIIIRRIC(E var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.COOCIHRHHICOCRHROROIOORICCHOCH();
         this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO = this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO.ROOCIRHOHIOCIHIHHHORIIHOCIOROH((E)var1);
         return this;
      }

      @CanIgnoreReturnValue
      public RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RROHRHCCHOHRRRCIOHHIICIRHRICCC(E... var1) {
         super.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((E[])var1);
         return this;
      }

      @CanIgnoreReturnValue
      public RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> OOCOCHORHCRCROHCICCHIIRCHCOIIR(Iterable<? extends E> var1) {
         super.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var1);
         return this;
      }

      @CanIgnoreReturnValue
      public RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CRROROCORRCIRRHIIORHICIRIHICIH(Iterator<? extends E> var1) {
         super.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
         return this;
      }

      RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> var1
      ) {
         this.COOCIHRHHICOCRHROROIOORICCHOCH();
         this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO = this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.HHHRICRCHCCOIOOHRRCCHCCRIROCOO);
         return this;
      }

      public RIHOIOIHIIHHORRORRIICOCHRCIIII<E> CORHICORIHHCOIHCIIIHCCICHHCIRC() {
         this.forceCopy = true;
         this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO = this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO.ICIOORRCOHOHICHHIIRHIOOCOCHRCO();
         return this.HHHRICRCHCCOIOOHRRCCHCCRIROCOO.CORHICORIHHCOIHCIIIHCCICHHCIRC();
      }
   }
}
