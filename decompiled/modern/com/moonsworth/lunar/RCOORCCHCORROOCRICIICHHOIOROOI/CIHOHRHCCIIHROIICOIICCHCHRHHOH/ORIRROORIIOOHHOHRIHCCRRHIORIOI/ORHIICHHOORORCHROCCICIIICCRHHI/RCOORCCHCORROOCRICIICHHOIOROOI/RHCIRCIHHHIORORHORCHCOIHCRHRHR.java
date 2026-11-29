package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Creeper.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends Entity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public int swell;
   @Shadow
   public int maxSwell;
   @Shadow
   public int oldSwell;

   public int bridge$getMaxSwell() {
      return this.maxSwell;
   }

   public int bridge$getSwell() {
      return this.swell;
   }

   public void bridge$setSwell(int var1) {
      this.swell = var1;
   }

   public void bridge$setOldSwell(int var1) {
      this.oldSwell = var1;
   }

   public void bridge$setPowered(boolean var1) {
      this.entityData.set(Creeper.DATA_IS_POWERED, var1);
   }

   public void bridge$setIgnited(boolean var1) {
      this.entityData.set(Creeper.DATA_IS_IGNITED, var1);
   }
}
