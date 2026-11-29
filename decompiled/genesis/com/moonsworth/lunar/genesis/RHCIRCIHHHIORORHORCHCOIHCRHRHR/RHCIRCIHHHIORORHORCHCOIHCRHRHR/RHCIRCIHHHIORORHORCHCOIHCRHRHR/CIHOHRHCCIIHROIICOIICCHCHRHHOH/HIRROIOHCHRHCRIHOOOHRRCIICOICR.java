package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
final class HIRROIOHCHRHCRIHOOOHRRCIICOICR<K, V> extends OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> {
   private final transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<Entry<K, V>> CRCCIORHHCIICIHRRCRICOIOOHICHI;
   private final Map<K, V> IHIOOHHCIHHCHRRHCICHCHCOIORICH;
   private final Map<V, K> OIHICRRCCOHHCRHOROHIOCCRCHOOOI;
   @LazyInit
   @RetainedWith
   private transient HIRROIOHCHRHCRIHOOOHRRCIICOICR<V, K> ICICCRHCIRRCHCHOCROIHOIRHHCROR;

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static <K, V> OICIIHCRCRRRIRICIOOOCRIICHRIRO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var0, Entry<K, V>[] var1) {
      HashMap var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMapWithExpectedSize(var0);
      HashMap var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMapWithExpectedSize(var0);

      for (int var4 = 0; var4 < var0; var4++) {
         CHHRCCCIRCIRIIHOIIICCCHRHCOHOR var5 = OHORIROHIOCOROIHOCCRIRROCOIHHH.HCCOHCHROCCHIOOHCORCHCOORICRIO(var1[var4]);
         var1[var4] = var5;
         Object var6 = var2.putIfAbsent(var5.getKey(), var5.getValue());
         if (var6 != null) {
            throw conflictException("key", var5.getKey() + "=" + var6, var1[var4]);
         }

         Object var7 = var3.putIfAbsent(var5.getValue(), var5.getKey());
         if (var7 != null) {
            throw conflictException("value", var7 + "=" + var5.getValue(), var1[var4]);
         }
      }

      CIIRCOCIRRROCRCICORRRIOCRRIRRC var8 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var0);
      return new HIRROIOHCHRHCRIHOOOHRRCIICOICR<>(var8, var2, var3);
   }

   private HIRROIOHCHRHCRIHOOOHRRCIICOICR(CIIRCOCIRRROCRCICORRRIOCRRIRRC<Entry<K, V>> var1, Map<K, V> var2, Map<V, K> var3) {
      this.CRCCIORHHCIICIHRRCRICOIOOHICHI = var1;
      this.IHIOOHHCIHHCHRRHCICHCHCOIORICH = var2;
      this.OIHICRRCCOHHCRHOROHIOCCRCHOOOI = var3;
   }

   @Override
   public int size() {
      return this.CRCCIORHHCIICIHRRCRICOIOOHICHI.size();
   }

   @Override
   public OICIIHCRCRRRIRICIOOOCRIICHRIRO<V, K> HHRIOOICIHORCOOIIRHCRHROIOCOHH() {
      HIRROIOHCHRHCRIHOOOHRRCIICOICR var1 = this.ICICCRHCIRRCHCHOCROIHOIRHHCROR;
      if (var1 == null) {
         this.ICICCRHCIRRCHCHOCROIHOIRHHCROR = var1 = new HIRROIOHCHRHCRIHOOOHRRCIICOICR<>(
            new HIRROIOHCHRHCRIHOOOHRRCIICOICR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(), this.OIHICRRCCOHHCRHOROHIOCCRCHOOOI, this.IHIOOHHCIHHCHRRHCICHCHCOIORICH
         );
         var1.ICICCRHCIRRCHCHOCROIHOIRHHCROR = (HIRROIOHCHRHCRIHOOOHRRCIICOICR<V, K>)this;
      }

      return var1;
   }

   @Override
   public V get(@Nullable Object var1) {
      return this.IHIOOHHCIHHCHRRHCICHCHCOIORICH.get(var1);
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> IOICOCCIRHHOCIHRHIOCIOCICRCCOH() {
      return new OCHHIROIOICRRCCOIIHRRIRICRCCRO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(this, this.CRCCIORHHCIICIHRRCRICOIOOHICHI);
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO() {
      return new IOCHOCIHHRRRRHHCCCCHIHOCRCOORH<>(this);
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CIIRCOCIRRROCRCICORRRIOCRRIRRC<Entry<V, K>> {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      public Entry<V, K> get(int var1) {
         Entry var2 = HIRROIOHCHRHCRIHOOOHRRCIICOICR.this.CRCCIORHHCIICIHRRCRICOIOOHICHI.get(var1);
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((V)var2.getValue(), (K)var2.getKey());
      }

      @Override
      boolean isPartialView() {
         return false;
      }

      @Override
      public int size() {
         return HIRROIOHCHRHCRIHOOOHRRCIICOICR.this.CRCCIORHHCIICIHRRCRICOIOOHICHI.size();
      }
   }
}
