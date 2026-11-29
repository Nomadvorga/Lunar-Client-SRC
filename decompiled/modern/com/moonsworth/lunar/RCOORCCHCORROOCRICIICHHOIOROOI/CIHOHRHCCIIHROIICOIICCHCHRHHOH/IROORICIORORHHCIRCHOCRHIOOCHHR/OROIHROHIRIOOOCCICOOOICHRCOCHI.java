package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ListTag.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public abstract CompoundTag getCompound$v1_16_1(int var1);

   @Shadow
   public abstract CompoundTag getCompoundOrEmpty$v1_21_5(int var1);

   @Shadow
   public abstract int size();

   @Shadow
   public abstract String getString$v1_16_1(int var1);

   @Shadow
   public abstract String getStringOr$v1_21_5(int var1, String var2);

   public String bridge$getString(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getStringOr$v1_21_5(var1, null) : this.getString$v1_16_1(var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getCompoundAt(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getCompoundOrEmpty$v1_21_5(
            var1
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getCompound$v1_16_1(var1);
   }

   public int bridge$size() {
      return this.size();
   }
}
