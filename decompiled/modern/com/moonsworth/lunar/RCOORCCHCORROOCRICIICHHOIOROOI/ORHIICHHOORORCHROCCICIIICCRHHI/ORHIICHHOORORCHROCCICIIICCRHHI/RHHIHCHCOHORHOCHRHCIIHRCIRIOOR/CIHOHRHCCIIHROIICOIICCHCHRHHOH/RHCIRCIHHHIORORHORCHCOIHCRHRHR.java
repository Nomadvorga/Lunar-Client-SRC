package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({AbstractBoat.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends VehicleEntity implements CIHOHRHCCIIHROIICOIICCHCHRHHOH, Leashable {
   public boolean lunar$supportsTurbo() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.hasModule("sodium");
   }

   public int bridge$canTurbo() {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var1 = (CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getLeashHolder();
      return var1 != null && !var1.bridge$isTurbo() ? 100 : super.bridge$canTurbo();
   }
}
