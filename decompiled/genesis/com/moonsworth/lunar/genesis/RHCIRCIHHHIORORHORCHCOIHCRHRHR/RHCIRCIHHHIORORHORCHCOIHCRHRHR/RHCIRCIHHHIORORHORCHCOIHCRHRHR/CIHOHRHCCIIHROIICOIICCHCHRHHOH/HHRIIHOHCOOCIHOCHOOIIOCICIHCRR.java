package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
class HHRIIHOHCOOCIHOCHOOIIOCICIHCRR<K, V> extends OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> {
   static final HHRIIHOHCOOCIHOCHOOIIOCICIHCRR<Object, Object> OCIIIHHHOIORHHRIIHCRICORCIHIRR = new HHRIIHOHCOOCIHOCHOOIIOCICIHCRR<>(
      null, null, (Entry<Object, Object>[])IRHCOCCOCCIHRORORCRHOHHRIIOORO.IOIHCCIHOORHROHRCRIRIHCOIORCCH, 0, 0
   );
   static final double RIHIRIIOOCRROCROOCIIOIROIOHRIO = 1.2;
   private final transient CHHRCCCIRCIRIIHOIIICCCHRHCOHOR<K, V>[] HOIICHCCRHHIRHRORRCIOCIHOHCICR;
   private final transient CHHRCCCIRCIRIIHOIIICCCHRHCOHOR<K, V>[] OICICHIIROHHHHICCCCHOCCROROHIH;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   final transient Entry<K, V>[] OROOCRCORIHRCCOIOHRRIOHRORRIRH;
   private final transient int CCRIHRCRCHHIRICHHIROROCCRRRCRI;
   private final transient int IIHCCHRHCCRIIRCHCOHRCHOICOIIIO;
   @LazyInit
   @RetainedWith
   private transient OICIIHCRCRRRIRICIOOOCRIICHRIRO<V, K> ROIHROIHCOICHCIRHRRRRIIOOIOHIH;

   static <K, V> OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(Entry<K, V>... var0) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0.length, var0);
   }

   static <K, V> OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(int var0, Entry<K, V>[] var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
         var0, var1.length
      );
      int var2 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.closedTableSize(var0, 1.2);
      int var3 = var2 - 1;
      CHHRCCCIRCIRIIHOIIICCCHRHCOHOR[] var4 = CHHRCCCIRCIRIIHOIIICCCHRHCOHOR.HRCIIOIOORHRICRIHCOIIOCOCIROOC(var2);
      CHHRCCCIRCIRIIHOIIICCCHRHCOHOR[] var5 = CHHRCCCIRCIRIIHOIIICCCHRHCOHOR.HRCIIOIOORHRICRIHCOIIOCOCIROOC(var2);
      Object var6;
      if (var0 == var1.length) {
         var6 = var1;
      } else {
         var6 = CHHRCCCIRCIRIIHOIIICCCHRHCOHOR.HRCIIOIOORHRICRIHCOIIOCOCIROOC(var0);
      }

      int var7 = 0;

      for (int var8 = 0; var8 < var0; var8++) {
         Entry var9 = var1[var8];
         Object var10 = var9.getKey();
         Object var11 = var9.getValue();
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var10, var11);
         int var12 = var10.hashCode();
         int var13 = var11.hashCode();
         int var14 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smear(var12) & var3;
         int var15 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smear(var13) & var3;
         CHHRCCCIRCIRIIHOIIICCCHRHCOHOR var16 = var4[var14];
         int var17 = OHORIROHIOCOROIHOCCRIRROCOIHHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var10, var9, var16);
         CHHRCCCIRCIRIIHOIIICCCHRHCOHOR var18 = var5[var15];
         int var19 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, var9, var18);
         if (var17 > 8 || var19 > 8) {
            return HIRROIOHCHRHCRIHOOOHRRCIICOICR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
         }

         Object var20 = var18 == null && var16 == null
            ? OHORIROHIOCOROIHOCCRIRROCOIHHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9, var10, var11)
            : new CHHRCCCIRCIRIIHOIIICCCHRHCOHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var10, var11, var16, var18);
         var4[var14] = (CHHRCCCIRCIRIIHOIIICCCHRHCOHOR)var20;
         var5[var15] = (CHHRCCCIRCIRIIHOIIICCCHRHCOHOR)var20;
         ((Object[])var6)[var8] = var20;
         var7 += var12 ^ var13;
      }

      return new HHRIIHOHCOOCIHOCHOOIIOCICIHCRR<>(var4, var5, (Entry<K, V>[])var6, var3, var7);
   }

   private HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(
      CHHRCCCIRCIRIIHOIIICCCHRHCOHOR<K, V>[] var1, CHHRCCCIRCIRIIHOIIICCCHRHCOHOR<K, V>[] var2, Entry<K, V>[] var3, int var4, int var5
   ) {
      this.HOIICHCCRHHIRHRORRCIOCIHOHCICR = var1;
      this.OICICHIIROHHHHICCCCHOCCROROHIH = var2;
      this.OROOCRCORIHRCCOIOHRRIOHRORRIRH = var3;
      this.CCRIHRCRCHHIRICHHIROROCCRRRCRI = var4;
      this.IIHCCHRHCCRIIRCHCOHRCHOICOIIIO = var5;
   }

   @CanIgnoreReturnValue
   private static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var0, Entry<?, ?> var1, @Nullable CHHRCCCIRCIRIIHOIIICCCHRHCOHOR<?, ?> var2) {
      int var3 = 0;

      while (var2 != null) {
         checkNoConflict(!var0.equals(var2.getValue()), "value", var1, var2);
         var3++;
         var2 = var2.CCIHCRRIHIOOICCHIOROHCCCIIIIOR();
      }

      return var3;
   }

   @Nullable
   @Override
   public V get(@Nullable Object var1) {
      return this.HOIICHCCRHHIRHRORRCIOCIHOHCICR == null
         ? null
         : OHORIROHIOCOROIHOCCRIRROCOIHHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.HOIICHCCRHHIRHRORRCIOCIHOHCICR, this.CCRIHRCRCHHIRICHHIROROCCRRRCRI);
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> IOICOCCIRHHOCIHRHIOCIOCICRCCOH() {
      return (RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>>)(this.isEmpty()
         ? RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI()
         : new OCHHIROIOICRRCCOIIHRRIRICRCCRO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(this, this.OROOCRCORIHRCCOIOHRRIOHRORRIRH));
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO() {
      return new IOCHOCIHHRRRRHHCCCCHIHOCRCOORH<>(this);
   }

   @Override
   public void forEach(BiConsumer<? super K, ? super V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );

      for (Entry var5 : this.OROOCRCORIHRCCOIOHRRIOHRORRIRH) {
         var1.accept(var5.getKey(), var5.getValue());
      }
   }

   @Override
   boolean isHashCodeFast() {
      return true;
   }

   @Override
   public int hashCode() {
      return this.IIHCCHRHCCRIIRCHCOHRCHOICOIIIO;
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public int size() {
      return this.OROOCRCORIHRCCOIOHRRIOHRORRIRH.length;
   }

   @Override
   public OICIIHCRCRRRIRICIOOOCRIICHRIRO<V, K> HHRIOOICIHORCOOIIRHCRHROIOCOHH() {
      if (this.isEmpty()) {
         return OICIIHCRCRRRIRICIOOOCRIICHRIRO.IOHIICRORROIORIROOHHRRROIICOOO();
      } else {
         OICIIHCRCRRRIRICIOOOCRIICHRIRO var1 = this.ROIHROIHCOICHCIRHRRRRIIOOIOHIH;
         return var1 == null ? (this.ROIHROIHCOICHCIRHRRRRIIOOIOHIH = new HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.RHCIRCIHHHIORORHORCHCOIHCRHRHR()) : var1;
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> implements Serializable {
      private final OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> ORCHRIRCHOROHCROCICHIIIIHRHIIO;
      private static final long IOIHIHOORROIOIIHRORHIHHHCRRCOR = 1L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> var1) {
         this.ORCHRIRCHOROHCROCICHIIIIHRHIIO = var1;
      }

      Object readResolve() {
         return this.ORCHRIRCHOROHCROCICHIIIIHRHIIO.HHRIOOICIHORCOOIIRHCRHROIOCOHH();
      }
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OICIIHCRCRRRIRICIOOOCRIICHRIRO<V, K> {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      public int size() {
         return this.HHRIOOICIHORCOOIIRHCRHROIOCOHH().size();
      }

      @Override
      public OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> HHRIOOICIHORCOOIIRHCRHROIOCOHH() {
         return HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this;
      }

      @Override
      public void forEach(BiConsumer<? super V, ? super K> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this.forEach((var1x, var2) -> var1.accept(var2, var1x));
      }

      @Override
      public K get(@Nullable Object var1) {
         if (var1 != null && HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this.OICICHIIROHHHHICCCCHOCCROROHIH != null) {
            int var2 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smear(var1.hashCode()) & HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this.CCRIHRCRCHHIRICHHIROROCCRRRCRI;

            for (CHHRCCCIRCIRIIHOIIICCCHRHCOHOR var3 = HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this.OICICHIIROHHHHICCCCHOCCROROHIH[var2];
               var3 != null;
               var3 = var3.CCIHCRRIHIOOICCHIOROHCCCIIIIOR()
            ) {
               if (var1.equals(var3.getValue())) {
                  return (K)var3.getKey();
               }
            }

            return null;
         } else {
            return null;
         }
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII<V> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO() {
         return new IOCHOCIHHRRRRHHCCCCHIHOCRCOORH<>(this);
      }

      @Override
      RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<V, K>> IOICOCCIRHHOCIHRHIOCIOCICRCCOH() {
         return new HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      boolean isPartialView() {
         return false;
      }

      @Override
      Object writeReplace() {
         return new HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this);
      }

      final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OCHHIROIOICRRCCOIIHRRIRICRCCRO<V, K> {
         @Override
         IRHCOCCOCCIHRORORCRHOHHRIIOORO<V, K> CCOCIHHRRHCOROCRCCRICOIOHCIHHI() {
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this;
         }

         @Override
         boolean isHashCodeFast() {
            return true;
         }

         @Override
         public int hashCode() {
            return HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this.IIHCCHRHCCRIIRCHCOHRCHOICOIIIO;
         }

         @Override
         public HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<V, K>> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
            return (HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<V, K>>)this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().COCHRCIRHHRCROOORIHRCIRHRHHCIH();
         }

         @Override
         public void forEach(Consumer<? super Entry<V, K>> var1) {
            this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().forEach(var1);
         }

         @Override
         CIIRCOCIRRROCRCICORRRIOCRRIRRC<Entry<V, K>> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
            return new CIICORCRRHCIRHHCCRRHHHCOCIOOHC<Entry<V, K>>() {
               public Entry<V, K> get(int var1) {
                  Entry var2 = HHRIIHOHCOOCIHOCHOOIIOCICIHCRR.this.OROOCRCORIHRCCOIOHRRIOHRORRIRH[var1];
                  return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((V)var2.getValue(), (K)var2.getKey());
               }

               @Override
               OCIOOCROCHIRCORROHHROCCIIOHOOI<Entry<V, K>> IRIICOHCIOHHIIRICHCOCIIIOOHOOC() {
                  return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this;
               }
            };
         }
      }
   }
}
