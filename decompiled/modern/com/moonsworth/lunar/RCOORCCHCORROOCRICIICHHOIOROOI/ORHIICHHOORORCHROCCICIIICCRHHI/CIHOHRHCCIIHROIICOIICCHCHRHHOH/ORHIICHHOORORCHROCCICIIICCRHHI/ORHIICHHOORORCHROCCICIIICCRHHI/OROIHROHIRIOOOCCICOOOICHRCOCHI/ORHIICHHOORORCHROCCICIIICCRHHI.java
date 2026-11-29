package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29
)
public class ORHIICHHOORORCHROCCICIIICCRHHI implements DataComponentGetter, DataComponentMap {
   private final DataComponentMap CHCRIIRCHCIOHOCCCIOIOORRCCICOH;
   @Nullable
   private final UUID HOROOHIOORCCICIIIOICCIRRIOCHCR;

   public ORHIICHHOORORCHROCCICIIICCRHHI(DataComponentMap var1, @Nullable UUID var2) {
      this.CHCRIIRCHCIOHOCCCIOIOORRCCICOH = var1;
      this.HOROOHIOORCCICIIIOICCIRRIOCHCR = var2;
   }

   @Nullable
   public UUID getOwnerId() {
      return this.HOROOHIOORCCICIIIOICCIRRIOCHCR;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 28
   )
   @Nullable
   public <T> T get$v1_20_5(DataComponentType<? extends T> var1) {
      return (T)this.CHCRIIRCHCIOHOCCCIOIOORRCCICOH.get$v1_20_5(var1);
   }

   @Nullable
   public <T> T get(DataComponentType<? extends T> var1) {
      return (T)((DataComponentGetter)this.CHCRIIRCHCIOHOCCCIOIOORRCCICOH).get(var1);
   }

   public Set<DataComponentType<?>> keySet() {
      return this.CHCRIIRCHCIOHOCCCIOIOORRCCICOH.keySet();
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof ORHIICHHOORORCHROCCICIIICCRHHI var2
         && Objects.equals(this.HOROOHIOORCCICIIIOICCIRRIOCHCR, var2.HOROOHIOORCCICIIIOICCIRRIOCHCR)
         && this.CHCRIIRCHCIOHOCCCIOIOORRCCICOH.equals(var2.CHCRIIRCHCIOHOCCCIOIOORRCCICOH)) {
         return true;
      }

      return false;
   }

   @Override
   public int hashCode() {
      return this.CHCRIIRCHCIOHOCCCIOIOORRCCICOH.hashCode() * 31 + Objects.hashCode(this.HOROOHIOORCCICIIIOICCIRRIOCHCR);
   }
}
