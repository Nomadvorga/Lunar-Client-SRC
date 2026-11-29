package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
public class HROIIHRHICIICIRIRIOIICHRIOHCOO<R, C, V> extends HIHCCOCHOIOOHRIORIHHHCIIHRHIRH<R, C, V> {
   private static final long OIROOOCHCRCHCRCHOCROCHOCHOHIII = 0L;

   public static <R, C, V> HROIIHRHICIICIRIRIOIICHRIOHCOO<R, C, V> OCICOIRCOOHRHOCOHORHRHOIHOCCHO() {
      return new HROIIHRHICIICIRIRIOIICHRIOHCOO<>(new LinkedHashMap<>(), new HROIIHRHICIICIRIRIOIICHRIOHCOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(0));
   }

   public static <R, C, V> HROIIHRHICIICIRIRIOIICHRIOHCOO<R, C, V> CHRIIOHRRICCRRCRHHRHCHHHRRCIIH(int var0, int var1) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var1, "expectedCellsPerRow");
      LinkedHashMap var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newLinkedHashMapWithExpectedSize(var0);
      return new HROIIHRHICIICIRIRIOIICHRIOHCOO<>(var2, new HROIIHRHICIICIRIRIOIICHRIOHCOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var1));
   }

   public static <R, C, V> HROIIHRHICIICIRIRIOIICHRIOHCOO<R, C, V> ORHIICHHOORORCHROCCICIIICCRHHI(
      OOCCHCHCHICHHCOORHRCOIRIOIORHR<? extends R, ? extends C, ? extends V> var0
   ) {
      HROIIHRHICIICIRIRIOIICHRIOHCOO var1 = OCICOIRCOOHRHOCOHORHRHOIHOCCHO();
      var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
      return var1;
   }

   HROIIHRHICIICIRIRIOIICHRIOHCOO(Map<R, Map<C, V>> var1, HROIIHRHICIICIRIRIOIICHRIOHCOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<C, V> var2) {
      super(var1, var2);
   }

   @Override
   public boolean contains(@Nullable Object var1, @Nullable Object var2) {
      return super.contains(var1, var2);
   }

   @Override
   public boolean containsColumn(@Nullable Object var1) {
      return super.containsColumn(var1);
   }

   @Override
   public boolean containsRow(@Nullable Object var1) {
      return super.containsRow(var1);
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return super.containsValue(var1);
   }

   @Override
   public V get(@Nullable Object var1, @Nullable Object var2) {
      return super.get(var1, var2);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return super.equals(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public V remove(@Nullable Object var1, @Nullable Object var2) {
      return super.remove(var1, var2);
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<C, V>
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<Map<C, V>>,
      Serializable {
      final int HIIRRRIRIOHHOCHRCIHHHIRHHORRRI;
      private static final long RIHCCCICOOOOROCOHOCORRCIHIHHCC = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1) {
         this.HIIRRRIRIOHHOCHRCIHHHIRHHORRRI = var1;
      }

      public Map<C, V> get() {
         return RRIOHIIROHIROCIHCICIIHRORCCRRC.newLinkedHashMapWithExpectedSize(this.HIIRRRIRIOHHOCHRCIHHHIRHHORRRI);
      }
   }
}
