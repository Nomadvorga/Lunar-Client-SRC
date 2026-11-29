package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
final class HHRCRRIRHRIHRCIICHHIOIRCRHORHI<K, V> extends IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> {
   private final transient Map<K, V> IOHCRRCIICHIIOCRORCOICRCRORRIO;
   private final transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<Entry<K, V>> OORIOHIIOHRCORCOHORHRRICCOCOHC;

   static <K, V> IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(int var0, Entry<K, V>[] var1) {
      HashMap var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMapWithExpectedSize(var0);

      for (int var3 = 0; var3 < var0; var3++) {
         var1[var3] = OHORIROHIOCOROIHOCCRIRROCOIHHH.HCCOHCHROCCHIOOHCORCHCOORICRIO(var1[var3]);
         Object var4 = var2.putIfAbsent(var1[var3].getKey(), var1[var3].getValue());
         if (var4 != null) {
            throw conflictException("key", var1[var3], var1[var3].getKey() + "=" + var4);
         }
      }

      return new HHRCRRIRHRIHRCIICHHIOIRCRHORHI<>(var2, CIIRCOCIRRROCRCICORRRIOCRRIRRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var0));
   }

   HHRCRRIRHRIHRCIICHHIOIRCRHORHI(Map<K, V> var1, CIIRCOCIRRROCRCICORRRIOCRRIRRC<Entry<K, V>> var2) {
      this.IOHCRRCIICHIIOCRORCOICRCRORRIO = var1;
      this.OORIOHIIOHRCORCOHORHRRICCOCOHC = var2;
   }

   @Override
   public int size() {
      return this.OORIOHIIOHRCORCOHORHRRICCOCOHC.size();
   }

   @Override
   public V get(@Nullable Object var1) {
      return this.IOHCRRCIICHIIOCRORCOICRCRORRIO.get(var1);
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> IOICOCCIRHHOCIHRHIOCIOCICRCCOH() {
      return new OCHHIROIOICRRCCOIIHRRIRICRCCRO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(this, this.OORIOHIIOHRCORCOHORHRRICCOCOHC);
   }

   @Override
   public void forEach(BiConsumer<? super K, ? super V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.OORIOHIIOHRCORCOHORHRRICCOCOHC.forEach(var1x -> var1.accept(var1x.getKey(), var1x.getValue()));
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO() {
      return new IOCHOCIHHRRRRHHCCCCHIHOCRCOORH<>(this);
   }

   @Override
   OCIOOCROCHIRCORROHHROCCIIOHOOI<V> CHIHHOCIHCCCRRHRHICRIROHHIIRHC() {
      return new HROIOHHIIHORHROIOHROHHCCCCHRIO<>(this);
   }

   @Override
   boolean isPartialView() {
      return false;
   }
}
