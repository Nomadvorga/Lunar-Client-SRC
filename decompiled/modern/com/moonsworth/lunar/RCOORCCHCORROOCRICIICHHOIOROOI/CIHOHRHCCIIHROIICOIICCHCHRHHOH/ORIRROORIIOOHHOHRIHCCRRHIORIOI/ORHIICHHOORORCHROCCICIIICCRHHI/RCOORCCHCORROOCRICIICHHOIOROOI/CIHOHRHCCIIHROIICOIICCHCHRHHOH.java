package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.cubemob.SulfurCube;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({SulfurCube.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends Entity implements IHCOHCICCORIIRCIRIORIICICHOIRC {
   @Shadow
   public abstract int getFuse();

   public int bridge$getFuse() {
      return this.getFuse();
   }

   public int bridge$getMaximumFuse() {
      return (Integer)this.entityData.get(SulfurCube.MAX_FUSE);
   }
}
