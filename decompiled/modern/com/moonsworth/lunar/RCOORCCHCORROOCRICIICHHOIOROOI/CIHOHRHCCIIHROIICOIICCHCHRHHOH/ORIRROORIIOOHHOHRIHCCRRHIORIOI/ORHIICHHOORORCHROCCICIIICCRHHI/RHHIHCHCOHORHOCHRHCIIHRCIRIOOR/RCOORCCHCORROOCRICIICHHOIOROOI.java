package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import net.minecraft.world.entity.player.PlayerModelPart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({PlayerModelPart.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Final
   @Shadow
   public int mask;
   @Final
   @Shadow
   public String id;

   public int bridge$getMask() {
      return this.mask;
   }

   public String bridge$getId() {
      return this.id;
   }
}
