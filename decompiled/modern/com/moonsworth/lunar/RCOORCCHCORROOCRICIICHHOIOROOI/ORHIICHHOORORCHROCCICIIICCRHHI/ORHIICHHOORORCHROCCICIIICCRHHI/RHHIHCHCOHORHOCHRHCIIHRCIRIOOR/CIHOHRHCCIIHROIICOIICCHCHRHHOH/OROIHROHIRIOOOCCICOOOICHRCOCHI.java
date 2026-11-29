package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.entity.vehicle.minecart.MinecartSpawner;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({AbstractMinecart.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract Type getMinecartType$v1_16_1();

   public boolean lunar$supportsTurbo() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? !(this instanceof MinecartSpawner) : this.getMinecartType$v1_16_1() != Type.SPAWNER;
   }
}
