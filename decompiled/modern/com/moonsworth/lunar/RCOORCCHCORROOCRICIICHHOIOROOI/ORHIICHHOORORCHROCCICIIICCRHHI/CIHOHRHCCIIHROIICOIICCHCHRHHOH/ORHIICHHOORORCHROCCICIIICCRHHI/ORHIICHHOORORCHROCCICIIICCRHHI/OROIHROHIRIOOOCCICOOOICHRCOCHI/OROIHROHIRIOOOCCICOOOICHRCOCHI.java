package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({28})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements DataComponentMap {
   private final DataComponentMap IIOIHOOIRRCCORRORCCIIORIRRIOOO;
   @Nullable
   private final UUID CCRIHHOCCRIIIOCIHRIHHCOOICIRCI;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(DataComponentMap var1, @Nullable UUID var2) {
      this.IIOIHOOIRRCCORRORCCIIORIRRIOOO = var1;
      this.CCRIHHOCCRIIIOCIHRIHHCOOICIRCI = var2;
   }

   @Nullable
   public UUID getOwnerId() {
      return this.CCRIHHOCCRIIIOCIHRIHHCOOICIRCI;
   }

   @Nullable
   public <T> T get$v1_20_5(DataComponentType<? extends T> var1) {
      return (T)this.IIOIHOOIRRCCORRORCCIIORIRRIOOO.get$v1_20_5(var1);
   }

   public Set<DataComponentType<?>> keySet() {
      return this.IIOIHOOIRRCCORRORCCIIORIRRIOOO.keySet();
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI var2
         && Objects.equals(this.CCRIHHOCCRIIIOCIHRIHHCOOICIRCI, var2.CCRIHHOCCRIIIOCIHRIHHCOOICIRCI)
         && this.IIOIHOOIRRCCORRORCCIIORIRRIOOO.equals(var2.IIOIHOOIRRCCORRORCCIIORIRRIOOO)) {
         return true;
      }

      return false;
   }

   @Override
   public int hashCode() {
      return this.IIOIHOOIRRCCORRORCCIIORIRRIOOO.hashCode() * 31 + Objects.hashCode(this.CCRIHHOCCRIIIOCIHRIHHCOOICIRCI);
   }
}
